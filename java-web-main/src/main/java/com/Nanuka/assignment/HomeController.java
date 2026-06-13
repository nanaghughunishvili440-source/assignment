package com.Nanuka.assignment.controller;

import com.Nanuka.assignment.config.AppConfig;
import com.Nanuka.assignment.dto.UserDTO;
import com.Nanuka.assignment.service.MovieService;
import com.Nanuka.assignment.service.NotificationService;
import jakarta.validation.Valid;
import java.util.StringJoiner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class HomeController {

    private static final Logger logger =
            LoggerFactory.getLogger(HomeController.class);

    private final AppConfig appConfig;
    private final MovieService movieService;
    private final NotificationService notificationService;

    public HomeController(
            AppConfig appConfig,
            MovieService movieService,
            NotificationService notificationService) {
        this.appConfig = appConfig;
        this.movieService = movieService;
        this.notificationService = notificationService;
    }

    @GetMapping("/")
    public String index(Model model) {

        logger.info("Index page opened");

        model.addAttribute("title", "Movie Page");
        model.addAttribute("movieName", "Interstellar");
        model.addAttribute("description", "A thief who steals corporate secrets...");
        model.addAttribute("rating", "8.8");
        model.addAttribute("genre", "Sci-Fi, Action");
        model.addAttribute("year", "2010");
        model.addAttribute("user", new UserDTO());

        return "index";
    }

    @PostMapping("/submit")
    public String submit(
            @Valid @ModelAttribute UserDTO user,
            BindingResult result,
            @RequestParam MultipartFile file,
            Model model) {

        logger.debug("Form submitted");

        if (result.hasErrors()) {

            logger.error("Validation error");

            model.addAttribute("usernameError", "Check username");
            model.addAttribute("emailError", "Check email");

            return "index";
        }

        logger.info("User: " + user.getUsername());
        notificationService.sendSubmissionNotification(user.getUsername());

        model.addAttribute("success", "Form submitted successfully!");
        model.addAttribute("user", new UserDTO());

        return "index";
    }

    @GetMapping("/info")
    @ResponseBody
    public String info() {
        return "App: " + appConfig.getName() +
                " | Version: " + appConfig.getVersion();
    }

    @Value("${app.mode}")
    private String mode;

    @GetMapping("/mode")
    @ResponseBody
    public String mode() {
        return "Current mode: " + mode;
    }

    @GetMapping("/api/movies")
    @ResponseBody
    public String movies() {
        StringJoiner joiner = new StringJoiner(", ");
        movieService.findFeaturedMovies().forEach(joiner::add);
        return joiner.toString();
    }

    @PostMapping("/api/movies/cache/evict")
    @ResponseBody
    public String evictMovieCache() {
        movieService.refreshFeaturedMovies();
        return "Movie cache evicted";
    }

    @GetMapping("/api/status")
    @ResponseBody
    public String status() {
        logger.info("REST API called");
        return "API is working";
    }

    @GetMapping("/admin/dashboard")
    @ResponseBody
    public String adminDashboard() {
        return "Admin dashboard";
    }
}
