package com.example.readminegeneratorreport.controller;

import com.example.readminegeneratorreport.exception.EntityNotFoundException;
import com.example.readminegeneratorreport.exception.ReadXlsxException;
import com.example.readminegeneratorreport.exception.ReadmineLoadException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class ExceptionController {

    @ExceptionHandler({ReadXlsxException.class, EntityNotFoundException.class, ReadmineLoadException.class})
    public String handleBaseException(
            ReadXlsxException ex,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute("errorMessage",
                ex.getMessage());

        return "redirect:/";
    }

    @ExceptionHandler(Exception.class)
    public String handleException(
            Exception ex,
            RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute("errorMessage",
                "Произошла ошибка: " + ex.getMessage());

        return "redirect:/";
    }

}
