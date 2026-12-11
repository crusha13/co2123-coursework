package co2123.gamestudio.controller;

import co2123.gamestudio.model.Studio;
import co2123.gamestudio.repository.StudioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class FilterController {
    @Autowired
    private StudioRepository studio_repo;
    @GetMapping("/search1")
    public String search1(@RequestParam String studio, Model model) {
        List<Studio> list = studio_repo.findByNameContaining(studio);
        if(list.isEmpty()){
            model.addAttribute("studios", studio_repo.findAll());
        } else {
            model.addAttribute("studios", list);
        }
        return "studios";
    }

    @GetMapping("/search2")
    public String search2(@RequestParam String game, Model model) {
        List<Studio> list = studio_repo.findByGamesTitleContaining(game);
        if(list.isEmpty()){
            model.addAttribute("studios", studio_repo.findAll());
        } else {
            model.addAttribute("studios", list);
        }
        return "studios";
    }

}
