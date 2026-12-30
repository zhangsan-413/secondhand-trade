package com.secondhand.user.service.impl;

import com.secondhand.common.utils.JwtUtil;
import com.secondhand.user.dto.LoginDTO;
import com.secondhand.user.dto.RegisterDTO;
import com.secondhand.user.dto.UpdatePwdDTO;
import com.secondhand.user.dto.UpdateUserDTO;
import com.secondhand.user.mapper.UserMapper;
import com.secondhand.user.service.UserService;
import com.secondhand.user.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public String login(LoginDTO loginDTO) {
        return jwtUtil.createToken(loginDTO.getUsername());
    }

    @Override
    public void register(RegisterDTO registerDTO) {
    }

    @Override
    public void updateUser(UpdateUserDTO updateUserDTO) {
    }

    @Override
    public void updatePwd(UpdatePwdDTO updatePwdDTO) {
    }

    @Override
    public UserVO getById(Long id) {
        return null;
    }
}