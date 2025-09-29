package com.practice.webservices.restful_web_services.Repository;

import com.practice.webservices.restful_web_services.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
