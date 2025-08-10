package com.example.apify.controller;

import com.example.apify.service.ApifyService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
public class MainController {
    private final ApifyService apifyService;

    public MainController(ApifyService apifyService) {
        this.apifyService = apifyService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/actors")
    public String getActors(@RequestParam String apiKey, HttpSession session, Model model) {
        session.setAttribute("apiKey", apiKey);
        model.addAttribute("actorsJson", apifyService.getActors(apiKey));
        return "actors";
    }

    @GetMapping("/schema/{actorId}")
    public String getSchema(@PathVariable String actorId, HttpSession session, Model model) {
        String apiKey = (String) session.getAttribute("apiKey");
        model.addAttribute("schemaJson", apifyService.getActorSchema(apiKey, actorId));
        model.addAttribute("actorId", actorId);
        return "schema";
    }

    @PostMapping("/run/{actorId}")
    public String runActor(@PathVariable String actorId, @RequestParam Map<String, Object> params,
                           HttpSession session, Model model) {
        String apiKey = (String) session.getAttribute("apiKey");
        params.remove("_csrf");
        model.addAttribute("resultJson", apifyService.runActor(apiKey, actorId, params));
        return "result";
    }
}
