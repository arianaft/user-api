package com.portfolio.userapi.service;

import com.portfolio.userapi.dto.UserRequest;
import com.portfolio.userapi.dto.UserResponse;
import com.portfolio.userapi.exception.UserAlreadyExistsException;
import com.portfolio.userapi.exception.UserNotFoundException;
import com.portfolio.userapi.model.User;
import com.portfolio.userapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public UserResponse create(UserRequest request) {
        if (repository.existsByNombre(request.getNombre())) {
            throw new UserAlreadyExistsException("Ya existe un usuario con ese nombre");
        }
        if (repository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Ya existe un usuario con ese email");
        }
        User user = new User(request.getNombre(), request.getEmail(), request.getEdad());
        return toResponse(repository.save(user));
    }

    public List<UserResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public UserResponse getByNombre(String nombre) {
        return toResponse(findOrThrow(nombre));
    }

    public List<UserResponse> getByEdad(int edad) {
        return repository.findByEdad(edad).stream().map(this::toResponse).toList();
    }

    public List<UserResponse> search(String texto) {
        return repository.findByNombreContainingIgnoreCase(texto).stream().map(this::toResponse).toList();
    }

    public UserResponse update(String nombre, UserRequest request) {
        User user = findOrThrow(nombre);
        user.setNombre(request.getNombre());
        user.setEmail(request.getEmail());
        user.setEdad(request.getEdad());
        return toResponse(repository.save(user));
    }

    public void delete(String nombre) {
        repository.delete(findOrThrow(nombre));
    }

    private User findOrThrow(String nombre) {
        return repository.findByNombre(nombre)
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado: " + nombre));
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getNombre(), user.getEmail(), user.getEdad());
    }
}
