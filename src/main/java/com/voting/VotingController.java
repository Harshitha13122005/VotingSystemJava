package com.voting;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Controller
public class VotingController {
    private final Map<String, VoteModel> candidatesRepository = new ConcurrentHashMap<>();

    public VotingController() {
        candidatesRepository.put("Java", new VoteModel("Java", 0));
        candidatesRepository.put("Python", new VoteModel("Python", 0));
        candidatesRepository.put("JavaScript", new VoteModel("JavaScript", 0));
        candidatesRepository.put("C++", new VoteModel("C++", 0));
    }

    @GetMapping("/")
    public String viewDashboard(Model model) {
        model.addAttribute("candidates", candidatesRepository.values());
        return "index";
    }

    @PostMapping("/submitVote")
    public String processVote(@RequestParam("candidate") String candidate) {
        if (candidatesRepository.containsKey(candidate)) {
            candidatesRepository.get(candidate).incrementVote();
        }
        return "redirect:/";
    }
}