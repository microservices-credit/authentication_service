package co.com.authentication.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    public RouterFunction<?> userRoutes(Handler handler) {
        return route(GET("/api/v1/users"), handler::getAllUsers)
                .andRoute(GET("/api/v1/users/{id}"), handler::getUserById)
                .andRoute(POST("/api/v1/users"), handler::createUser)
                .andRoute(DELETE("/api/v1/users/{id}"), handler::deleteUser);
    }
}
