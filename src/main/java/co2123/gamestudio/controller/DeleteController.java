package co2123.gamestudio.controller;

import co2123.gamestudio.model.*;
import co2123.gamestudio.repository.AwardRepository;
import co2123.gamestudio.repository.ReviewRepository;
import co2123.gamestudio.repository.ScreenshotRepository;
import co2123.gamestudio.repository.StudioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class DeleteController {
    @Autowired
    private StudioRepository studio_repo;

    @Autowired
    private ReviewRepository review_repo;

    @Autowired
    private ScreenshotRepository screenshot_repo;

    @Autowired
    private AwardRepository award_repo;

    @RequestMapping("/deleteStudio")
    public String deleteStudio(@RequestParam("id") Integer id) {
        Optional<Studio> foundStudio = studio_repo.findById(id);
        if(foundStudio.isPresent()){
            for (Screenshot screenshot : foundStudio.get().getScreenshots()) {
                screenshot.setStudio(null);
                screenshot_repo.save(screenshot);
            }
            studio_repo.delete(foundStudio.get());
        }
        return "redirect:/admin";
    }

    @RequestMapping("/deleteGame")
    public String deleteGame(@RequestParam Integer studioid, @RequestParam Integer gameid) {
        Optional<Studio> foundStudio = studio_repo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        Game foundGame = null;
        for (Game d : foundStudio.get().getGames()) {
            if (d.getId() == gameid) {
                foundGame = d;
                break;
            }
        }

        if (foundGame == null) {
            return "redirect:/admin";
        }

        foundStudio.get().getGames().remove(foundGame);
        studio_repo.save(foundStudio.get());

        return "redirect:/studio?id=" + foundStudio.get().getId();
    }

    @RequestMapping("/deleteReview")
    public String deleteReview(@RequestParam Integer studioId, @RequestParam Integer reviewId) {
        Optional<Review> foundReview = review_repo.findById(reviewId);

        if(foundReview.isPresent()){
            review_repo.delete(foundReview.get());
        }

        Optional<Studio> foundStudio = studio_repo.findById(studioId);
        if(foundStudio.isEmpty()){
            return "redirect:/admin";
        }

        for(Game d : foundStudio.get().getGames()){
            if(d.getReviews().contains(foundReview.get())){
                d.getReviews().remove(foundReview.get());
                break;
            }
        }

        return "redirect:/studio?id=" + foundStudio.get().getId();
    }

    @RequestMapping("/deleteScreenshot")
    public String deleteScreenshot(@RequestParam Integer screenshotId) {
        Optional<Screenshot> foundScreenshot = screenshot_repo.findById(screenshotId);

        if(foundScreenshot.isPresent()){
            screenshot_repo.delete(foundScreenshot.get());
        } else {
            return "redirect:/admin";
        }

        Studio foundStudio = foundScreenshot.get().getStudio();
        if(foundStudio == null){
            return "redirect:/admin";
        }
        return "redirect:/studio?id=" + foundStudio.getId();
    }

    @RequestMapping("/deleteAward")
    public String deleteAward(@RequestParam Integer awardId) {
        Optional<Award> foundAward = award_repo.findById(awardId);

        if(foundAward.isPresent()){
            award_repo.delete(foundAward.get());
        } else {
            return "redirect:/admin";
        }

        Studio foundStudio = foundAward.get().getStudio();
        if(foundStudio == null){
            return "redirect:/admin";
        }
        return "redirect:/studio?id=" + foundStudio.getId();
    }

}
