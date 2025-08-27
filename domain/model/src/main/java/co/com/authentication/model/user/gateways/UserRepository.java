package co.com.authentication.model.user.gateways;

import co.com.authentication.model.user.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepository {

    Mono<User> saveUser(User user);

    Flux<User> getAllUsers();

    Mono<User> getUserById(Long id);

    Mono<Void> deleteUser(Long id);

    Mono<Boolean> existsByEmail(String email);
}
