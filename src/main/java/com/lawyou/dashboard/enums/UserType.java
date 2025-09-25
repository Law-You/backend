package com.lawyou.dashboard.enums;

import lombok.Getter;

@Getter
public enum UserType {
    ADMIN(1);

    private final Integer code;

    UserType(Integer code) {
        this.code = code;
    }

}
