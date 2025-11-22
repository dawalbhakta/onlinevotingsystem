package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class VotingController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private MailtrapEmailService emailService;  // <-- Updated

    @GetMapping("/")
    public String home(Model model) {
        return "home";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        userRepository.save(user);
        model.addAttribute("message", "User Registered Successfully!");
        return "home";
    }

    @GetMapping("/vote")
    public String votePage(Model model) {
        model.addAttribute("vote", new Vote());
        model.addAttribute("users", userRepository.findAll());
        return "vote";
    }

    @PostMapping("/vote")
    public String submitVote(@RequestParam Long userId,
                             @RequestParam String candidate,
                             Model model) {

        // Save vote
        Vote v = new Vote();
        v.setUserId(userId);
        v.setCandidate(candidate);
        voteRepository.save(v);

        // Send email using Mailtrap
        emailService.sendMail(
                "test@example.com",   // Send to your Mailtrap inbox
                "Vote Submitted",
                "A vote was submitted by user ID: " + userId + "\nCandidate: " + candidate
        );

        model.addAttribute("message", "Vote Cast Successfully!");
        return "home";
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }

    @GetMapping("/votes")
    public String listVotes(Model model) {
        model.addAttribute("votes", voteRepository.findAll());
        return "votes";
    }
}
