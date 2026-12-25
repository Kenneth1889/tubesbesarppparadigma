package id.ac.kampus.inventaris.service;

import id.ac.kampus.inventaris.model.*;
import id.ac.kampus.inventaris.repository.InMemoryDatabase;

import java.util.List;
import java.util.Optional;

public class AuthService {
    private final InMemoryDatabase db = InMemoryDatabase.getInstance();
    private User currentUser;

    public Optional<User> login(String username, String password) {
        if (username == null || password == null) {
            return Optional.empty();
        }
        Optional<User> found = db.getUsers().stream()
                .filter(u -> u.isStatusAktif()
                        && u.getUsername().equalsIgnoreCase(username.trim())
                        && u.getPassword().equals(password))
                .findFirst();
        found.ifPresent(user -> currentUser = user);
        return found;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public List<User> getAllUsers() {
        return db.getUsers();
    }

    public void addUser(User user) {
        db.getUsers().add(user);
    }

    public void toggleStatusAktif(String idUser) {
        db.getUsers().stream()
                .filter(u -> u.getIdUser().equals(idUser))
                .findFirst()
                .ifPresent(u -> u.setStatusAktif(!u.isStatusAktif()));
    }

    public void deleteUser(String idUser) {
        db.getUsers().removeIf(u -> u.getIdUser().equals(idUser));
    }

    public String generateUserId() {
        return String.format("U-%03d", db.getUsers().size() + 1);
    }
}
