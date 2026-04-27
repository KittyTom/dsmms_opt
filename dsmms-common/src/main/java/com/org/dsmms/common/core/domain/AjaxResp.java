package com.org.dsmms.common.core.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AjaxResp<T> implements Serializable {

    private int status;
    private int code;
    private String msg;
    private T data;

    private AjaxResp(int status) {
        this.status = status;
        this.code = status;
    }

    private AjaxResp(int status, String msg) {
        this.status = status;
        this.code = status;
        this.msg = msg;
    }

    private AjaxResp(int status, T data) {
        this.status = status;
        this.code = status;
        this.data = data;
    }

    private AjaxResp(int status, String msg, T data) {
        this.status = status;
        this.code = status;
        this.msg = msg;
        this.data = data;
    }

    public int getStatus() {
        return status;
    }

    public String getMsg() {
        return msg;
    }

    public T getData() {
        return data;
    }

    @JsonIgnore
    public boolean isSuccess() {
        return this.status == ResultStatusEnum.SUCCESS.getCode();
    }

    public static <T> AjaxResp<T> createSuccess() {
        return new AjaxResp<T>(ResultStatusEnum.SUCCESS.getCode(),
                ResultStatusEnum.SUCCESS.getProductDescription());
    }

    public static <T> AjaxResp<T> createSuccess(String msg) {
        return new AjaxResp<T>(ResultStatusEnum.SUCCESS.getCode(), msg);
    }

    public static <T> AjaxResp<T> createSuccess(T data) {
        return new AjaxResp<T>(ResultStatusEnum.SUCCESS.getCode(),
                ResultStatusEnum.SUCCESS.getProductDescription(), data);
    }

    public static <T> AjaxResp<T> createSuccess(String msg, T data) {
        return new AjaxResp<T>(ResultStatusEnum.SUCCESS.getCode(), msg, data);
    }

    public static <T> AjaxResp<T> createSuccess(int code, T data) {
        return new AjaxResp<T>(code, data);
    }

    public static <T> AjaxResp<T> createSuccess(int code, String msg, T data) {
        return new AjaxResp<T>(code, msg, data);
    }

    public static <T> AjaxResp<T> createError() {
        return new AjaxResp<T>(ResultStatusEnum.ERROR.getCode(),
                ResultStatusEnum.ERROR.getProductDescription());
    }

    public static <T> AjaxResp<T> createError(String msg) {
        return new AjaxResp<T>(ResultStatusEnum.ERROR.getCode(), msg);
    }

    public static <T> AjaxResp<T> createError(String msg, T data) {
        return new AjaxResp<T>(ResultStatusEnum.ERROR.getCode(), msg, data);
    }

    public static <T> AjaxResp<T> createError(int code) {
        return new AjaxResp<T>(code);
    }

    public static <T> AjaxResp<T> createError(int code, String msg) {
        return new AjaxResp<T>(code, msg);
    }


    public void setCode(int code) {
        this.code = code;
        this.status = code;
    }

    public int getCode() {
        return code;
    }
}
