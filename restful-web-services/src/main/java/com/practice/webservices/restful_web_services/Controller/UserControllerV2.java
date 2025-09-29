package com.practice.webservices.restful_web_services.Controller;

import com.practice.webservices.restful_web_services.Entity.Post;
import com.practice.webservices.restful_web_services.Entity.User;
import com.practice.webservices.restful_web_services.Repository.PostRepository;
import com.practice.webservices.restful_web_services.Repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserControllerV2 {
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserControllerV2(UserRepository repository, PostRepository postRepository){
        this.userRepository = repository;
        this.postRepository = postRepository;
    }

    @GetMapping("/jpa/users")
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    @GetMapping("/jpa/users/{id}")
    public EntityModel<User> findUserById(@PathVariable Integer id){
        Optional<User> requiredUser = userRepository.findById(id);
        if(requiredUser.isEmpty()){
            throw  new RuntimeException("User Not Found");
        }
        EntityModel<User> entityModel = EntityModel.of(requiredUser.get());
        WebMvcLinkBuilder link = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(this.getClass()).getAllUsers());
        entityModel.add(link.withRel("all-user"));
        return entityModel;
    }
    @PostMapping("/jpa/users")
    public User createUser(@Valid @RequestBody User user){
        return userRepository.save(user);
    }
    @DeleteMapping("/jpa/users/{id}")
    public void deleteUser(@PathVariable Integer id){
        Optional<User> deletedUser = userRepository.findById(id);
        if(deletedUser.isEmpty()){
            throw new RuntimeException("User not found");
        }
        userRepository.delete(deletedUser.get());
    }

    @GetMapping("/jpa/users/{id}/posts")
    public List<Post> retrieveAllPostsForUser(@PathVariable Integer id){
        Optional<User> requiredUser = userRepository.findById(id);
        if(requiredUser.isEmpty())
            throw new RuntimeException("User not Found with Id: "+id);
        return requiredUser.get().getPosts();
    }

    @PostMapping("/jpa/users/{id}/posts")
    public ResponseEntity<String> createPostForAUser(@PathVariable Integer id, @RequestBody Post post){
        Optional<User> requiredUser = userRepository.findById(id);
        if(requiredUser.isEmpty()){
            throw new RuntimeException("User not Found with Id: "+id);
        }
        post.setUser(requiredUser.get());
        postRepository.save(post);
        return new ResponseEntity<>("Post Created", HttpStatus.CREATED);
    }
}
