package com.protech.datamodel.coin_model;


public class ApiResponse {
    private String status;
    private String data;

    public ApiResponse(String status, String data) {
        this.status = status;
        this.data = data;
    }

    public ApiResponse() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getData() {
        return data;
    }

    @Override
    public String toString() {
        return "CoinResponse{" +
                "status='" + status + '\'' +
                ", data='" + data + '\'' +
                '}';
    }

    public void setData(String data) {
        this.data = data;
    }

}
