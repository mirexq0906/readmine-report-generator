package com.example.readminegeneratorreport.service.impl;

import com.example.readminegeneratorreport.client.ReadmineClient;
import com.example.readminegeneratorreport.dto.ReportDto;
import com.example.readminegeneratorreport.entity.TimeEntry;
import com.example.readminegeneratorreport.exception.ReadXlsxException;
import com.example.readminegeneratorreport.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.coobird.thumbnailator.Thumbnails;
import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.dhatim.fastexcel.reader.Row;
import org.dhatim.fastexcel.reader.Sheet;
import org.jxls.area.Area;
import org.jxls.command.AbstractCommand;
import org.jxls.command.Command;
import org.jxls.common.CellRef;
import org.jxls.common.Context;
import org.jxls.common.Size;
import org.jxls.transform.poi.JxlsPoiTemplateFillerBuilder;
import org.jxls.transform.poi.PoiTransformer;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final ReadmineClient readmineClient;

    @Override
    public Resource generateReport(ReportDto reportDto) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        JxlsPoiTemplateFillerBuilder.newInstance()
                .withCommand(AutoRowHeightCommand.COMMAND_NAME, AutoRowHeightCommand.class)
                .withTemplate(getClass().getResourceAsStream("/static/template.xlsx"))
                .buildAndFill(generateParamsForReport(reportDto), () -> outputStream);
        return new ByteArrayResource(outputStream.toByteArray());
    }

    private Map<String, Object> generateParamsForReport(ReportDto reportDto) {
        Map<String, Object> params = new HashMap<>();

        params.put("data", reportDto);
        params.put("timeEntries", getTimeEntries(reportDto));
        params.put("sign", scaleImage(reportDto.getSignImage()));

        return params;
    }

    private byte[] scaleImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try {
            Thumbnails.of(file.getInputStream())
                    .size(300, 100)
                    .toOutputStream(outputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return outputStream.toByteArray();
    }

    private List<TimeEntry> getTimeEntries(ReportDto reportDto) {
        List<TimeEntry> timeEntries = new ArrayList<>();

        try (
                InputStream is = new ByteArrayInputStream(readmineClient.loadXlsxStatistic(reportDto));
                ReadableWorkbook wb = new ReadableWorkbook(is)
        ) {
            Sheet sheet = wb.getFirstSheet();
            try (Stream<Row> rows = sheet.openStream()) {
                rows.skip(1).forEach(row -> {
                    TimeEntry timeEntry = new TimeEntry();
                    timeEntry.setDate(row.getCell(0).getText());
                    timeEntry.setProject(row.getCell(1).getText());
                    timeEntry.setTask(row.getCell(2).getText());
                    timeEntry.setComment(row.getCell(3).getText());
                    timeEntry.setHours(row.getCell(4).getText());
                    timeEntry.setFiles(row.getCell(5).getText());
                    timeEntries.add(timeEntry);
                });
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ReadXlsxException("Не удалось прочитать xlsx файл");
        }

        return timeEntries;
    }

    public static class AutoRowHeightCommand extends AbstractCommand {

        public static final String COMMAND_NAME = "autoRowHeight";
        private Area area;

        public Command addArea(Area area) {
            if (areaList.size() >= 1) {
                throw new IllegalArgumentException("You can only add 1 area to 'image' command!");
            }
            this.area = area;
            return super.addArea(area);
        }

        @Override
        public String getName() {
            return COMMAND_NAME;
        }

        @Override
        public Size applyAt(CellRef cellRef, Context context) {
            Size size = this.area.applyAt(cellRef, context);

            PoiTransformer transformer = (PoiTransformer) area.getTransformer();
            org.apache.poi.ss.usermodel.Row row = transformer.getWorkbook().getSheet(cellRef.getSheetName()).getRow(cellRef.getRow());
            row.setHeight((short) -1);

            return size;
        }
    }

}
