package com.practice.webservices.restful_web_services.Service;

import com.practice.webservices.restful_web_services.Entity.User;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserDaoService {
    private static List<User> users = new ArrayList<>();
    private static Integer userCount = 3;
    static {
        users.add(new User(1,"Adam", LocalDate.now().minusYears(30)));
        users.add(new User(2,"Eve", LocalDate.now().minusYears(25)));
        users.add(new User(3,"Jim", LocalDate.now().minusYears(20)));
    }

    public List<User> findAll(){
        return users;
    }
    public User getUser(Integer id){
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .get();
    }
    public User save(User user){
        user.setId(++userCount);
        users.add(user);
        return user;
    }
    public void delete(Integer id){
        User deletedUser = users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .get();
        users.remove(deletedUser);
    }
}
