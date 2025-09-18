package com.hgs.programmingtask.service;

import com.hgs.programmingtask.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import com.hgs.programmingtask.model.User;


import java.util.List;


@Service
public class UserService {

    private static final String API_URL = "https://jsonplaceholder.typicode.com/users?id=1";

   /* @Value("${jsonplaceholder.api.url}")
    private String apiUrl;  // read from application.properties*/

    @Autowired
    private UserRepository userRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    // Fetch data from API
    public List<User> fetchFromApi() {
        User[] users = restTemplate.getForObject(API_URL, User[].class);
        if (users != null) {
            for (User user : users) {
                userRepository.save(user); // Save in local repository
            }
        }
        return userRepository.findAll();
    }

    // CRUD
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(Long id, User updatedUser) {
        User existing = userRepository.findById(id).orElse(null);
        if (existing != null) {
            updatedUser.setId(id);
            return userRepository.save(updatedUser);
        }
        return null;
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // 🔍 Search by name
    public List<User> searchUsersByName(String name) {
        return userRepository.findByName(name);
    }
}

