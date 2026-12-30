package com.secondhand.user.controller;

import com.secondhand.common.result.R;
import com.secondhand.user.dto.LoginDTO;
import com.secondhand.user.dto.RegisterDTO;
import com.secondhand.user.dto.UpdatePwdDTO;
import com.secondhand.user.dto.UpdateUserDTO;
import com.secondhand.user.service.UserService;
import com.secondhand.user.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public R<String> login(@RequestBody LoginDTO loginDTO) {
        return R.ok(userService.login(loginDTO));
    }

    @PostMapping("/register")
    public R<Void> register(@RequestBody RegisterDTO registerDTO) {
        userService.register(registerDTO);
        return R.ok();
    }

    @PutMapping
    public R<Void> updateUser(@RequestBody UpdateUserDTO updateUserDTO) {
        userService.updateUser(updateUserDTO);
        return R.ok();
    }

    @PutMapping("/pwd")
    public R<Void> updatePwd(@RequestBody UpdatePwdDTO updatePwdDTO) {
        userService.updatePwd(updatePwdDTO);
        return R.ok();
    }

    @GetMapping("/{id}")
    public R<UserVO> getById(@PathVariable Long id) {
        return R.ok(userService.getById(id));
    }
}