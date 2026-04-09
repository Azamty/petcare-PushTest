package com.pet.util;

import com.pet.pojo.CurrentUserInfo;

public class CurrentHolder {

    private static final ThreadLocal<CurrentUserInfo> CURRENT_LOCAL = new ThreadLocal<>();

    public static void setCurrentId(CurrentUserInfo info) {

        CURRENT_LOCAL.set(info);
    }

    public static CurrentUserInfo getCurrent() {
        return CURRENT_LOCAL.get();
    }

    public static Integer getCurrentId() {
        CurrentUserInfo info = CURRENT_LOCAL.get();
        return info != null ? info.getId() : null;
        //return CURRENT_LOCAL.get();
    }

    public static void remove() {

        CURRENT_LOCAL.remove();
    }
}