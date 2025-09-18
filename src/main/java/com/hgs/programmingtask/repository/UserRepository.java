package com.hgs.programmingtask.repository;

import com.hgs.programmingtask.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class UserRepository {
    private final Map<Long, User> userStore = new HashMap<>();

    public List<User> findAll() {
        return new ArrayList<>(userStore.values());
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(userStore.get(id));
    }

    public User save(User user) {
        userStore.put(user.getId(), user);
        return user;
    }

    public void deleteById(Long id) {
        userStore.remove(id);
    }

    // 🔍 Search by name (case-insensitive)
    public List<User> findByName(String name) {
        return userStore.values().stream()
                .filter(user -> user.getName() != null &&
                        user.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
}

