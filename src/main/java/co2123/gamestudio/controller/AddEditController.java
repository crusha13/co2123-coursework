package co2123.gamestudio.controller;

import co2123.gamestudio.GameStudioApplication;
import co2123.gamestudio.model.*;
import co2123.gamestudio.repository.AwardRepository;
import co2123.gamestudio.repository.GenreRepository;
import co2123.gamestudio.repository.ScreenshotRepository;
import co2123.gamestudio.repository.StudioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.swing.text.html.Option;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class AddEditController {
    @Autowired
    private StudioRepository studio_repo;

    @Autowired
    private AwardRepository award_repo;

    @Autowired
    private ScreenshotRepository screenshot_repo;

    @Autowired
    private GenreRepository genre_repo;

    @RequestMapping("editStudio")
    public String editStudioForm(@RequestParam Integer id, Model model) {
        Optional<Studio> foundStudio =  studio_repo.findById(id);

        if(foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
        model.addAttribute("studio", foundStudio.get());
        return "forms/editStudio";
    }


    @RequestMapping("editedStudio")
    public String submittedEditForm(@RequestParam Integer id, @ModelAttribute Studio studio, Model model) {
        Optional<Studio> foundStudio = studio_repo.findById(id);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        foundStudio.get().setName(studio.getName());
        foundStudio.get().setHeadquarters(studio.getHeadquarters());
        foundStudio.get().setSpecialism(studio.getSpecialism());

        studio_repo.save(foundStudio.get());

        model.addAttribute("studio", foundStudio.get());
        return "redirect:/studio?id=" + foundStudio.get().getId();
    }



    @RequestMapping("editStudioProfile")
    public String editStudioProfileForm(@RequestParam Integer id, Model model) {
        Optional<Studio> foundStudio = studio_repo.findById(id);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        StudioProfile profile = foundStudio.get().getProfile();
        if(profile == null){
            model.addAttribute("profile",new StudioProfile());
        } else {
            model.addAttribute("profile", profile);
        }
        model.addAttribute("studio", foundStudio.get().getId());
        return "forms/editStudioProfile";
    }

    @RequestMapping("editedStudioProfile")
    public String submittedProfileEditForm(@RequestParam Integer id, @ModelAttribute StudioProfile profile, Model model) {
        Optional<Studio> foundStudio = studio_repo.findById(id);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        if(foundStudio.get().getProfile() == null){
            foundStudio.get().setProfile(profile);
//            GameStudioApplication.studioprofileList.add(profile);
            studio_repo.save(foundStudio.get());
        } else {
            foundStudio.get().getProfile().setBio(profile.getBio());
            foundStudio.get().getProfile().setSocialMediaHandle(profile.getSocialMediaHandle());
            foundStudio.get().getProfile().setWebsite(profile.getWebsite());
            studio_repo.save(foundStudio.get());
        }

        model.addAttribute("studio", foundStudio.get());
        return "redirect:/studio?id=" + foundStudio.get().getId();
    }


//    @RequestMapping("newGame")
//    public String newGameForm(@RequestParam Integer id, Model model) {
//        Studio foundStudio = findStudio(id);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }
//
//        model.addAttribute("studio", foundStudio);
//        model.addAttribute("game", new Game());
//        model.addAttribute("genres", GameStudioApplication.genreList);
//        return "forms/newGame";
//    }

//    @RequestMapping("addGame")
//    public String addGame(@RequestParam Integer studioid, @RequestParam List<Integer> genreIds, @ModelAttribute Game game, Model model) {
//        Studio foundStudio = findStudio(studioid);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }
//
//        if(foundStudio.getGames() == null || foundStudio.getGames().isEmpty()){
//            foundStudio.setGames(new ArrayList<>());
//        }
//
//        game.setGenres(new ArrayList<>());
//        for(Integer genreId : genreIds){
//            game.getGenres().add(GameStudioApplication.genreList.get(genreId-1));
//        }
//
//        game.setReviews(new ArrayList<>());
//        game.setStudio(foundStudio);
//        game.setId(GameStudioApplication.gameList.size()+1);
//        GameStudioApplication.gameList.add(game);
//
//        foundStudio.getGames().add(game);
//
//        model.addAttribute("studio", foundStudio);
//        return "redirect:/studio?id=" + studioid;
//    }



//    @RequestMapping("newReview")
//    public String newReview(@RequestParam Integer studioid, @RequestParam Integer gameid, Model model) {
//        Studio foundStudio = findStudio(studioid);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }
//
//        model.addAttribute("studio", foundStudio);
//        model.addAttribute("gameid",gameid);
//        model.addAttribute("review", new Review());
//        return "forms/newReview";
//    }

//    @RequestMapping("addReview")
//    public String addReview(@RequestParam Integer studioid, @RequestParam Integer gameid, @ModelAttribute Review review, Model model) {
//        Studio foundStudio = findStudio(studioid);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }
//
//        Game foundGame = null;
//        for (Game game : foundStudio.getGames()) {
//            if (game.getId() == gameid) {
//                foundGame = game;
//                break;
//            }
//        }
//
//        if (foundGame == null) {
//            return "redirect:/admin";
//        }
//
//        review.setReviewDate(LocalDateTime.now());
//        review.setGame(foundGame);
//        review.setId(GameStudioApplication.reviewList.size()+1);
//        GameStudioApplication.reviewList.add(review);
//
//        if(foundGame.getReviews().isEmpty()){
//            foundGame.setReviews(new ArrayList<>());
//        }
//        foundGame.getReviews().add(review);
//
//        model.addAttribute("studio", foundStudio);
//        return "redirect:/studio?id=" + studioid;
//    }

    @RequestMapping("newScreenshot")
    public String newScreenshot(@RequestParam Integer studioid, Model model) {
        Optional<Studio> foundStudio = studio_repo.findById(studioid);
       if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        model.addAttribute("studio", foundStudio.get());
        model.addAttribute("screenshot", new Screenshot());
        return "forms/newScreenshot";
    }

    @RequestMapping("addScreenshot")
    public String addScreenshot(@RequestParam Integer studioid, @ModelAttribute Screenshot screenshot, Model model) {
        Optional<Studio> foundStudio = studio_repo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        screenshot.setStudio(foundStudio.get());
        screenshot_repo.save(screenshot);

        model.addAttribute("studio", foundStudio.get());
        return "redirect:/studio?id=" + studioid;
    }

    @RequestMapping("newAward")
    public String newAward(@RequestParam Integer studioid, Model model) {
        Optional<Studio> foundStudio = studio_repo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        model.addAttribute("studio", foundStudio.get());
        model.addAttribute("award", new Award());
        return "forms/newAward";
    }

    @RequestMapping("addAward")
    public String addAward(@RequestParam Integer studioid, @ModelAttribute Award award, Model model) {
        Optional<Studio> foundStudio = studio_repo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        award.setStudio(foundStudio.get());
        award_repo.save(award);

        model.addAttribute("studio", foundStudio.get());
        return "redirect:/studio?id=" + studioid;
    }



//    @RequestMapping("editGame")
//    public String editGameForm(@RequestParam Integer studioid, @RequestParam Integer gameid, Model model) {
//        Studio foundStudio = findStudio(studioid);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }
//
//        Game foundGame = null;
//        for (Game game : foundStudio.getGames()) {
//            if (game.getId() == gameid) {
//                foundGame = game;
//                break;
//            }
//        }
//
//        if (foundGame == null) {
//            return "redirect:/admin";
//        }
//
//        model.addAttribute("studio", foundStudio);
//        model.addAttribute("game", foundGame);
//        model.addAttribute("genres", GameStudioApplication.genreList);
//        return "forms/editGame";
//    }

//    @RequestMapping("editedGame")
//    public String submittedEditGameForm(@RequestParam Integer studioid, @RequestParam Integer gameid, @RequestParam(required = false) List<Integer> genreIds, @ModelAttribute Game game, Model model) {
//        Studio foundStudio = findStudio(studioid);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }
//
//        Game foundGame = null;
//        for (Game d : foundStudio.getGames()) {
//            if (d.getId() == gameid) {
//                foundGame = d;
//                break;
//            }
//        }
//
//        if (foundGame == null) {
//            return "redirect:/admin";
//        }
//
//        foundGame.setTitle(game.getTitle());
//        foundGame.setPrice(game.getPrice());
//        foundGame.setGenres(game.getGenres());
//        foundGame.setDescription(game.getDescription());
//        foundGame.setDifficultyLevel(game.getDifficultyLevel());
//
//        if(foundGame.getGenres() == null){
//            foundGame.setGenres(new ArrayList<>());
//        } else {
//            foundGame.getGenres().clear();
//        }
//
//        for(Integer genreId : genreIds){
//            foundGame.getGenres().add(GameStudioApplication.genreList.get(genreId-1));
//        }
//
//        model.addAttribute("studio", foundStudio);
//        return "redirect:/studio?id=" + studioid;
//    }

//    @RequestMapping("editReview")
//    public String editReview(@RequestParam Integer studioId, @RequestParam Integer reviewId, Model model) {
//        Studio foundStudio = findStudio(studioId);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }
//
//        Review foundReview = null;
//        for(Review r : GameStudioApplication.reviewList){
//            if(r.getId() == reviewId){
//                foundReview = r;
//            }
//        }
//
//        if (foundReview == null) {
//            return "redirect:/admin";
//        }
//
//        model.addAttribute("studio", foundStudio);
//        model.addAttribute("review", foundReview);
//        return "forms/editReview";
//    }

//    @RequestMapping("editedReview")
//    public String editedReview(@RequestParam Integer studioId, @RequestParam Integer reviewId, @ModelAttribute Review review, Model model) {
//        Review foundReview = null;
//        for(Review r : GameStudioApplication.reviewList){
//            if(r.getId() == reviewId){
//                foundReview = r;
//            }
//        }
//
//        if (foundReview == null) {
//            return "redirect:/admin";
//        }
//
//        foundReview.setReviewerName(review.getReviewerName());
//        foundReview.setComment(review.getComment());
//        foundReview.setRating(review.getRating());
//
//        Studio foundStudio = findStudio(studioId);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }
//
//        model.addAttribute("studio", foundStudio);
//        return "redirect:/studio?id=" + studioId;
//    }

    @RequestMapping("editScreenshot")
    public String editScreenshot(@RequestParam Integer screenshotId, Model model) {
        Optional<Screenshot> foundScreenshot = screenshot_repo.findById(screenshotId);

        if (foundScreenshot.isEmpty()) {
            return "redirect:/admin";
        }

        model.addAttribute("screenshot", foundScreenshot.get());
        return "forms/editScreenshot";
    }
//
    @RequestMapping("editedScreenshot")
    public String editedScreenshot(@RequestParam Integer screenshotId, @ModelAttribute Screenshot screenshot, Model model) {
        Optional<Screenshot> foundScreenshot = screenshot_repo.findById(screenshotId);

        if (foundScreenshot.isEmpty()) {
            return "redirect:/admin";
        }

        foundScreenshot.get().setDescription(screenshot.getDescription());
        foundScreenshot.get().setImageUrl(screenshot.getImageUrl());

        screenshot_repo.save(foundScreenshot.get());
//        Optional<Studio> foundStudio = studio_repo.findById(foundScreenshot.get().getStudio().getId());
//        if (foundStudio.isEmpty()) {
//            return "redirect:/admin";
//        }

        model.addAttribute("studio", foundScreenshot.get().getStudio());
        return "redirect:/studio?id=" + foundScreenshot.get().getStudio().getId();
    }

    @RequestMapping("editAward")
    public String editAward(@RequestParam Integer awardId, Model model) {
        Optional<Award> foundAward = award_repo.findById(awardId);

        if (foundAward.isEmpty()) {
            return "redirect:/admin";
        }

        model.addAttribute("award", foundAward.get());
        return "forms/editAward";
    }
//
    @RequestMapping("editedAward")
    public String editedAward(@RequestParam Integer awardId, @ModelAttribute Award award, Model model) {
        Optional<Award> foundAward = award_repo.findById(awardId);

        if (foundAward.isEmpty()) {
            return "redirect:/admin";
        }

        foundAward.get().setTitle(award.getTitle());
        foundAward.get().setYear(award.getYear());

        award_repo.save(foundAward.get());

        model.addAttribute("studio", foundAward.get().getStudio());
        return "redirect:/studio?id=" + foundAward.get().getStudio().getId();
    }

}
