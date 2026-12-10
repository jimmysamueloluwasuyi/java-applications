package com.lastma.dtos.response;

public class ApiResponse {
    private boolean status;

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    private Object data;

    public ApiResponse(boolean status, Object data) {
        this.status = status;
        this.data = data;
    }

}
