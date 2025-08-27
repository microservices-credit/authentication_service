package co.com.authentication.api;

import co.com.authentication.api.dto.CreateUserDTO;
import co.com.authentication.api.mapper.UserDTOMapper;
import co.com.authentication.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class Handler {

    private final UserUseCase userUseCase;
    private final UserDTOMapper mapper;

    public Mono<ServerResponse> getAllUsers(ServerRequest request) {
        log.info("Fetching all users...");
        return userUseCase.getAllUsers()
                .map(mapper::toDTO)
                .collectList()
                .flatMap(users -> {
                    log.debug("Fetched {} users", users.size());
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(users);
                });
    }

    public Mono<ServerResponse> getUserById(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        log.info("Fetching user with id: {}", id);
        return userUseCase.getUserById(id)
                .map(mapper::toDTO)
                .flatMap(user -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(user))
                .switchIfEmpty(ServerResponse.notFound().build());
    }

    public Mono<ServerResponse> createUser(ServerRequest request) {
        log.info("Attempting to create new user...");

        return request.bodyToMono(CreateUserDTO.class)
                .map(mapper::toModel)
                .flatMap(user -> {
                    try {
                        user.validate(); // Applying business rules
                    } catch (RuntimeException e) {
                        log.warn("Validation failed: {}", e.getMessage());
                        return ServerResponse.badRequest()
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(new ErrorResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage()));
                    }

                    return userUseCase.existsByEmail(user.getEmail())
                            .flatMap(exists -> {
                                if (exists) {
                                    log.warn("Email already registered: {}", user.getEmail());
                                    return ServerResponse.status(HttpStatus.CONFLICT)
                                            .contentType(MediaType.APPLICATION_JSON)
                                            .bodyValue(new ErrorResponse(HttpStatus.CONFLICT.value(), "Email already registered"));
                                }
                                return userUseCase.saveUser(user)
                                        .map(mapper::toDTO)
                                        .flatMap(savedUser -> {
                                            log.info("User created successfully with id {}", savedUser.id());
                                            return ServerResponse.status(HttpStatus.CREATED)
                                                    .contentType(MediaType.APPLICATION_JSON)
                                                    .bodyValue(savedUser);
                                        });
                            });
                })
                .onErrorResume(e -> {
                    log.error("Unexpected error creating user", e);
                    return ServerResponse.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Unexpected error occurred"));
                });
    }

    public Mono<ServerResponse> deleteUser(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        log.info("Deleting user with id: {}", id);
        return userUseCase.deleteUser(id)
                .then(ServerResponse.noContent().build());
    }

    // DTO simple para errores
    private record ErrorResponse(int status, String message) {}
}
