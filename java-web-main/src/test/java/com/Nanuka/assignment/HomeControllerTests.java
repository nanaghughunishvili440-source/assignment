package com.Nanuka.assignment;

import com.Nanuka.assignment.config.AppConfig;
import com.Nanuka.assignment.controller.HomeController;
import com.Nanuka.assignment.dto.UserDTO;
import com.Nanuka.assignment.service.MovieService;
import com.Nanuka.assignment.service.NotificationService;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class HomeControllerTests {

    @Test
    void indexReturnsIndexViewAndAddsMovieModel() {
        HomeController controller = new HomeController(new AppConfig(), mock(MovieService.class), mock(NotificationService.class));
        Model model = new ConcurrentModel();

        String view = controller.index(model);

        assertEquals("index", view);
        assertEquals("Interstellar", model.getAttribute("movieName"));
    }

    @Test
    void moviesReturnsCachedFeaturedMoviesFromService() {
        MovieService movieService = mock(MovieService.class);
        when(movieService.findFeaturedMovies()).thenReturn(List.of("Movie A", "Movie B"));
        HomeController controller = new HomeController(new AppConfig(), movieService, mock(NotificationService.class));

        assertEquals("Movie A, Movie B", controller.movies());
    }

    @Test
    void submitTriggersAsyncNotificationForValidUser() {
        NotificationService notificationService = mock(NotificationService.class);
        when(notificationService.sendSubmissionNotification("nana"))
                .thenReturn(CompletableFuture.completedFuture("sent"));
        HomeController controller = new HomeController(new AppConfig(), mock(MovieService.class), notificationService);
        UserDTO user = new UserDTO();
        user.setUsername("nana");
        user.setEmail("nana@example.com");
        Model model = new ConcurrentModel();

        String view = controller.submit(
                user,
                new BeanPropertyBindingResult(user, "user"),
                new MockMultipartFile("file", "poster.txt", "text/plain", "poster".getBytes()),
                model);

        assertEquals("index", view);
        assertEquals("Form submitted successfully!", model.getAttribute("success"));
        verify(notificationService).sendSubmissionNotification("nana");
    }
}
