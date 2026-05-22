package com.portfolio.userapi.controller;

import com.portfolio.userapi.dto.UserRequest;
import com.portfolio.userapi.dto.UserResponse;
import com.portfolio.userapi.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public List<UserResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{nombre}")
    public UserResponse getByNombre(@PathVariable String nombre) {
        return service.getByNombre(nombre);
    }

    @GetMapping("/search")
    public List<UserResponse> search(@RequestParam String q) {
        return service.search(q);
    }

    @GetMapping("/age/{edad}")
    public List<UserResponse> getByEdad(@PathVariable int edad) {
        return service.getByEdad(edad);
    }

    @PutMapping("/{nombre}")
    public UserResponse update(@PathVariable String nombre, @Valid @RequestBody UserRequest request) {
        return service.update(nombre, request);
    }

    @DeleteMapping("/{nombre}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String nombre) {
        service.delete(nombre);
    }
}
