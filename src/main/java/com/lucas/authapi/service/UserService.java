package com.lucas.authapi.service;

import com.lucas.authapi.exception.EmailAlreadyExistsException;
import com.lucas.authapi.model.User;
import com.lucas.authapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public boolean existsById(Long id) {
        return userRepository.existsById(id);
    }

    public User register(User user) {

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Email já cadastrado!");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public Optional<User> login(String email, String password) {
        Optional<User> existing =userRepository.findByEmail(email);

        if(existing.isPresent() && passwordEncoder.matches(password, existing.get().getPassword())){
            return existing;
        }

        return Optional.empty();
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> updateUser(Long id, User updatedUser) {
        Optional<User> existing = userRepository.findById(id);

        if (existing.isPresent()) {
            User user = existing.get();

            if (updatedUser.getEmail() != null) {

                Optional<User> userWithSameEmail = userRepository.findByEmail(updatedUser.getEmail());

                if (userWithSameEmail.isPresent() &&
                        !userWithSameEmail.get().getId().equals(id)) {

                    throw new EmailAlreadyExistsException("Email já cadastrado");
                }

                user.setEmail(updatedUser.getEmail());
            }


            if (updatedUser.getPassword() != null) {
                user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
            }

            return Optional.of(userRepository.save(user));
        }

        return Optional.empty();
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado!");
        }
        userRepository.deleteById(id);
    }
}
