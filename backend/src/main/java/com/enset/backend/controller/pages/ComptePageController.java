package com.enset.backend.controller.pages;

import com.enset.backend.services.AgenceService;
import com.enset.backend.services.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ComptePageController {
    private final CompteService compteService;

    @GetMapping("/comptes")
    public String getComptePage(Model model) {
        model.addAttribute("comptes", compteService.getAllAccounts());
        return "comptes";
    }
}
