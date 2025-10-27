package com.savexp.app.common;

import lombok.Setter;

@Setter
public class ApiResponse {

    String messsage;
    boolean success;
    Object data;

    public ApiResponse(String messsage, boolean success, Object data) {
        this.messsage = messsage;
        this.success = success;
        this.data = data;
    }

    public ApiResponse() {}
}
