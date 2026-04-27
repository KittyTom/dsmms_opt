package com.org.dsmms.framework.web.exception;

import com.org.dsmms.common.exception.base.BaseException;

public class GroupException extends BaseException {

    public GroupException(String msg) {
        super("invokeGroup", "0001", null, null);
    }
}
