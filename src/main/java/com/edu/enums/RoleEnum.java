package com.edu.enums;

public enum RoleEnum {
    ROLE_TEACHER("教师"),
    ROLE_EDUCATIONAL_STAFF("教务人员"),
    ROLE_ADMIN("管理员");

    private String desc;

    RoleEnum(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }
}