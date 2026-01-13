package com.example.controller;

import com.example.entity.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    /**
     * 查询所有用户
     */
    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    /**
     * 根据年龄范围查询用户
     */
    @GetMapping("/age-range")
    public List<User> getUsersByAgeRange(@RequestParam(required = false) Integer minAge,
                                         @RequestParam(required = false) Integer maxAge) {
        return userService.getUsersByAgeRange(minAge, maxAge);
    }

    /**
     * 创建用户
     */
    @PostMapping("/create")
    public int createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    /**
     * 更新用户
     */
    @PostMapping("/one")
    public int updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }

    /**
     * 删除用户
     */
    @PostMapping("/{id}")
    public int deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }
}
