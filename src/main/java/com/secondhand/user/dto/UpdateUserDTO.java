package com.secondhand.user.dto;

import lombok.Data;

@Data
public class UpdateUserDTO {

    private Long id;

    private String nickname;

    private String phone;
}