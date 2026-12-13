package org.cuatrovientos;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ejercicio2")
public class CalculatorController {

    @GetMapping("/add/{left}/{right}")
    public String add(@PathVariable int left, @PathVariable int right, Model model) {
        return showResult("%d + %d = %d".formatted(left, right, left + right), model);
    }

    @GetMapping("/sub/{left}/{right}")
    public String sub(@PathVariable int left, @PathVariable int right, Model model) {
        return showResult("%d - %d = %d".formatted(left, right, left - right), model);
    }

    @GetMapping("/mul/{left}/{right}")
    public String mul(@PathVariable int left, @PathVariable int right, Model model) {
        return showResult("%d * %d = %d".formatted(left, right, left * right), model);
    }

    @GetMapping("/div/{left}/{right}")
    public String div(@PathVariable int left, @PathVariable int right, Model model) {
        if (right == 0) {
            return showResult("Error: no se puede dividir entre 0", model);
        }

        return showResult("%d / %d = %d".formatted(left, right, left / right), model);
    }

    private String showResult(String result, Model model) {
        model.addAttribute("result", result);
        return "calculator";
    }

}
