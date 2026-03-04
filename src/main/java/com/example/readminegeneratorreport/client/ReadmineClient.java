package com.example.readminegeneratorreport.client;

import com.example.readminegeneratorreport.dto.ReportDto;
import com.example.readminegeneratorreport.enums.MonthDirection;
import com.example.readminegeneratorreport.exception.ReadmineLoadException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
@Slf4j
public class ReadmineClient {

    private final RestTemplate restTemplate;

    @Value("${readmine.url}")
    private String readmineUrl;


    public static final String CURRENT_MONTH_QUERY =
            "/time_entries.xlsx?utf8=✓&set_filter=1&f[]=spent_on&op[spent_on]=m&v[spent_on][]=&f[]=user_id&op[user_id]==&v[user_id][]=me&c[]=spent_on&c[]=project&c[]=issue&c[]=comments&c[]=hours&c[]=attachments&t[]=hours&sort=spent_on&c[]=";
    public static final String PREVIOUS_MONTH_QUERY =
            "/time_entries.xlsx?utf8=✓&set_filter=1&f[]=spent_on&op[spent_on]=lm&v[spent_on][]=&f[]=user_id&op[user_id]==&v[user_id][]=me&c[]=spent_on&c[]=project&c[]=issue&c[]=comments&c[]=hours&c[]=attachments&t[]=hours&sort=spent_on&c[]=";

    public byte[] loadXlsxStatistic(ReportDto reportDto) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(reportDto.getLogin(), reportDto.getPassword(), StandardCharsets.UTF_8);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<byte[]> response =
                    restTemplate.exchange(readmineUrl + getTimeEntriesQuery(reportDto.getMonthDirection()), HttpMethod.GET, entity, byte[].class);

            return response.getBody();
        } catch (Exception e) {
            log.error("Ошибка запроса к readmine", e);
            throw new ReadmineLoadException("Не удалось получить данные от readmine");
        }
    }


    private String getTimeEntriesQuery(MonthDirection monthDirection) {
        switch (monthDirection) {
            case CURRENT -> {
                return CURRENT_MONTH_QUERY;
            }
            case PREVIOUS -> {
                return PREVIOUS_MONTH_QUERY;
            }
            default -> throw new IllegalStateException("Unexpected value: " + monthDirection);
        }
    }

}
