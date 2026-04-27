package com.org.dsmms.busi.common.vo.exc;

import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2022-12-25 18:30
 * @Describe
 */
@Data
public class GrouperDictExcVo extends GrouperDictExc {
    private Long SettleId;
    private String SettleCode;
    private String SettleName;
}
