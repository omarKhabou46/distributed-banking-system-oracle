package com.enset.backend.controller.pages;

import com.enset.backend.services.AgenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class AgencePageController {
    private final AgenceService agenceService;

    @GetMapping("/agences")
    public String getAgencePage(Model model) {
        model.addAttribute("agences", agenceService.findAllAgence());
        return "agence";
    }
}
