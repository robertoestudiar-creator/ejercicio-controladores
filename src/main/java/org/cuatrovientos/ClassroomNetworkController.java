package org.cuatrovientos;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/network")
public class ClassroomNetworkController {

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @PostMapping("/signin")
    public String signin(@RequestParam String name, HttpSession session) {
        if (isValidName(name)) {
            session.setAttribute("name", name);
        }

        return "redirect:/network/profile";
    }

    @PostMapping("/language")
    public String language(@RequestParam String language, HttpSession session) {
        if (isValidLanguage(language)) {
            session.setAttribute("language", language);
        }

        return "redirect:/network/profile";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        String name = (String) session.getAttribute("name");
        String language = (String) session.getAttribute("language");
        model.addAttribute("message", buildMessage(name, language));

        if (name == null) {
            return "home";
        }

        return "profile";
    }

    @GetMapping("/info")
    public String info() {
        return "redirect:https://cuatrovientos.org";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/network/home";
    }

    private boolean isValidName(String name) {
        if (name.isEmpty()) {
            return false;
        }

        for (int i = 0; i < name.length(); i++) {
            if (!Character.isLetter(name.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    private boolean isValidLanguage(String language) {
        return language.equals("es") || language.equals("en") || language.equals("fr");
    }

    private String buildMessage(String name, String language) {
        if (language == null) {
            language = "es";
        }

        if (name == null) {
            return buildNotSignedIn(language);
        }

        return buildGreeting(language) + ", " + name;
    }

    private String buildNotSignedIn(String language) {
        return switch (language) {
            case "en" -> "You have not signed in";
            case "fr" -> "Vous n'êtes pas connecté";
            default -> "No has iniciado sesión";
        };
    }

    private String buildGreeting(String language) {
        return switch (language) {
            case "en" -> "Hello";
            case "fr" -> "Bonjour";
            default -> "Hola";
        };
    }

}
