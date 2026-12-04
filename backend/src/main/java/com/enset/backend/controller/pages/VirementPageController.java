
package com.enset.backend.controller.pages;

import com.enset.backend.dto.VirementDTO;
import com.enset.backend.services.OperationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class VirementPageController {

    private final OperationService operationService;

    @GetMapping("/virements")
    public String afficherFormulaire(Model model) {
        model.addAttribute("virement", new VirementDTO(null, null, null));
        return "virement";
    }

    @PostMapping("/virements")
    public String effectuerVirement(
            @ModelAttribute("virement") VirementDTO virement,
            Model model) {

        try {
            operationService.effectuerVirement(virement);

            model.addAttribute("success",
                    "Virement effectué avec succès !");

            model.addAttribute("virement",
                    new VirementDTO(null, null, null));

        } catch (Exception e) {

            model.addAttribute("error",
                    "Échec du virement : " + e.getMessage());
        }

        return "virement";
    }
}
