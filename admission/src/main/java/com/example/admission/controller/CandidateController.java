package com.example.admission.controller;

import com.example.admission.model.Candidate;
import com.example.admission.repository.CandidateRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CandidateController {

    private final CandidateRepository repo;

    public CandidateController(CandidateRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String viewCandidates(Model model) {
        model.addAttribute("candidates", repo.findAll());
        return "candidate_list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("candidate", new Candidate());
        return "add_candidate";
    }

    @PostMapping("/save")
    public String saveCandidate(@ModelAttribute Candidate candidate, Model model) {
        if (repo.existsByEmail(candidate.getEmail())) {
            model.addAttribute("error", "Email already exists!");
            return "add_candidate";
        }
        repo.save(candidate);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        model.addAttribute("candidate", repo.findById(id).orElse(null));
        return "edit_candidate";
    }

    @PostMapping("/update")
    public String updateCandidate(@ModelAttribute Candidate candidate) {
        repo.save(candidate);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteCandidate(@PathVariable int id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}
