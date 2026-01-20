// package com.examly.springapp.service;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.stereotype.Service;

// import com.examly.springapp.model.User;
// import com.examly.springapp.repository.UserRepository;

// @Service
// public class UserService {
//     @Autowired
//     PasswordEncoder encoder;
//     @Autowired
//     UserRepository repo;

//     public void postdata(User value) {
//         value.setPassword(encoder.encode(value.getPassword()));
//         repo.save(value);
//     }

//     public String create(String e, String p) {
//         User u = repo.findByEmail(e);
//         boolean r = encoder.matches(p, u.getPassword());
//         if (r)
//             return "Logged IN";
//         return "Wrong pass";
//     }
//     public List<User> show() {
//         return repo.findAll();
//     }
// }

package com.examly.springapp.service;

import com.examly.springapp.model.AppUser;
import com.examly.springapp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public AppUser register(AppUser u) {
        return userRepo.save(u);
    }

    public Optional<AppUser> findByEmail(String email) {
        return userRepo.findByEmail(email);
    }
}
