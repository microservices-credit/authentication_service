package co.com.authentication.r2dbc;

import co.com.authentication.model.user.User;
import co.com.authentication.model.user.gateways.UserRepository;
import co.com.authentication.r2dbc.entity.UserEntity;
import co.com.authentication.r2dbc.exception.UserNotFoundException;
import co.com.authentication.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class MyReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        User,
        UserEntity,
        Long,
        MyReactiveRepository
        > implements UserRepository {

    public MyReactiveRepositoryAdapter(MyReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, User.class));
    }

    @Override
    public Mono<User> saveUser(User user) {
        return super.save(user);
    }

    @Override
    public Flux<User> getAllUsers() {
        return super.findAll();
    }

    @Override
    public Mono<User> getUserById(Long id) {
        return super.findById(id).switchIfEmpty(Mono.error(new UserNotFoundException("User with id not found: " + id)));
    }

    @Override
    public Mono<Void> deleteUser(Long id) {
        return getUserById(id) // valida existencia
                .flatMap(user -> repository.delete(toData(user)));
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}
