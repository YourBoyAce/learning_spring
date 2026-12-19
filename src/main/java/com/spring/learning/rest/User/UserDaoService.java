package com.spring.learning.rest.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;

@Component
public class UserDaoService {

    private static List<User> users = new ArrayList<>();
    private static int userId = 0;

    static {
        users.add(new User(++userId, "Giridhar", LocalDate.now().minusYears(26)));
        users.add(new User(++userId, "Maneesh", LocalDate.now().minusYears(24)));
        users.add(new User(++userId, "Keshav", LocalDate.now().minusYears(21)));
    }

    public List<User> retrieveAll() {
        return users;
    }

    /**
     * @param id
     * @return
     */
    public User getUser(int id) {
        Predicate<? super User> predicate = user -> user.getId() == id;
        return users.stream().filter(predicate).findFirst().orElse(null);
    }

    public User save(User user) {
        user.setId(++userId);
        users.add(user);
        return user;
    }

    public void deleteById(int id) {
        Predicate<? super User> predicate = user -> user.getId() == id;
        users.removeIf(predicate);
    }
}
