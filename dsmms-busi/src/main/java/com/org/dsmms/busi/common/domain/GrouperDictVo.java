package com.org.dsmms.busi.common.domain;

import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2022-12-25 18:30
 * @Describe
 */
@Data
public class GrouperDictVo extends GrouperDict {
    private Long SettleId;
    private String SettleCode;
    private String SettleName;
}
