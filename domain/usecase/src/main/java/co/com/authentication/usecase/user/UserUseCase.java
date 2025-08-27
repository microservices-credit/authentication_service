package co.com.authentication.usecase.user;

import co.com.authentication.model.user.User;
import co.com.authentication.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;

    public Mono<User> saveUser(User user) {
        return userRepository.saveUser(user);
    }

    public Flux<User> getAllUsers() {
        return userRepository.getAllUsers();
    }

    public Mono<User> getUserById(Long id) {
        return userRepository.getUserById(id);
    }

    public Mono<Void> deleteUser(Long id) {
        return userRepository.deleteUser(id);
    }

    public Mono<Boolean> existsByEmail(String correo) {
        return userRepository.existsByEmail(correo);
    }


}
