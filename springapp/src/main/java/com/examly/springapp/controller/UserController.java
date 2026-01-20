// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;

// import com.examly.springapp.model.User;
// import com.examly.springapp.service.UserService;

// @RestController
// @RequestMapping("/Auth")
// public class UserController {
//     @Autowired
//     UserService ser;

//     @PostMapping("/post")
//     public String insertdata(@RequestBody User data) {
//         ser.postdata(data);
//         return "User Registered";

//     }

//     @PostMapping("/check")
//     public String checkdata(@RequestParam String e, @RequestParam String p) {
//         return ser.create(e, p);

//     }

//     @GetMapping("/show")
//     public List<User> showdata() {
//         return ser.show();

//     }
// }
