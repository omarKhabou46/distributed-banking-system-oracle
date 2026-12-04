package com.enset.backend.controller.pages;

import com.enset.backend.services.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequiredArgsConstructor
public class ClientPageController {

    private final ClientService clientService;

    @GetMapping("/clients")
    public String getClientPage(Model model) {
        model.addAttribute("clients", clientService.getAllClients());
        return "clients";
    }
}
