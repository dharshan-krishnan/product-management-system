// package com.examly.springapp.repository;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// import com.examly.springapp.model.User;

// @Repository
// public interface UserRepository extends JpaRepository<User, Long> {

//     User findByEmail(String email);
// }

package com.examly.springapp.repository;

import com.examly.springapp.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmail(String email);
    }
    