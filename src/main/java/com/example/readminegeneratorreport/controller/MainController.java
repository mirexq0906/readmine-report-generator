package com.example.readminegeneratorreport.controller;

import com.example.readminegeneratorreport.dto.ReportDto;
import com.example.readminegeneratorreport.service.PatternService;
import com.example.readminegeneratorreport.service.ReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final PatternService patternService;
    private final ReportService reportService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("reportDto", new ReportDto());
        model.addAttribute("patterns", patternService.getAllPatterns());
        return "index";
    }

    @PostMapping("/create-report")
    public Object createReport(@Valid @ModelAttribute ReportDto reportDto,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("patterns", patternService.getAllPatterns());
            return "index";
        }

        Resource report = reportService.generateReport(reportDto);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=report.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(report);
    }

    @PostMapping("/save-pattern")
    public String savePattern(@Valid @ModelAttribute ReportDto reportDto,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("patterns", patternService.getAllPatterns());
            return "index";
        }

        patternService.savePattern(reportDto);
        redirectAttributes.addFlashAttribute("successMessage", "Шаблон успешно сохранён");

        return "redirect:/";
    }

    @GetMapping("/pattern")
    public String selectPattern(@RequestParam Long patternId, Model model) {
        model.addAttribute("reportDto", patternService.selectPattern(patternId));
        model.addAttribute("patterns", patternService.getAllPatterns());
        model.addAttribute("selectedPatternId", patternId);
        model.addAttribute("successMessage", "Шаблон успешно выбран");
        return "index";
    }

}
