package com.secondhand.user.service;

import com.secondhand.user.dto.LoginDTO;
import com.secondhand.user.dto.RegisterDTO;
import com.secondhand.user.dto.UpdatePwdDTO;
import com.secondhand.user.dto.UpdateUserDTO;
import com.secondhand.user.vo.UserVO;

public interface UserService {

    String login(LoginDTO loginDTO);

    void register(RegisterDTO registerDTO);

    void updateUser(UpdateUserDTO updateUserDTO);

    void updatePwd(UpdatePwdDTO updatePwdDTO);

    UserVO getById(Long id);
}