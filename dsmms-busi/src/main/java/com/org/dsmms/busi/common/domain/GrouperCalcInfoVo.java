package com.org.dsmms.busi.common.domain;

import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-02-11 12:28
 * @Describe
 */
@Data
public class GrouperCalcInfoVo {
    private String SettleCode;
    //private List<GrouperCalcInfo> grouperCalcInfos;
    private GrouperCalcInfo grouperCalcHigh;
    private GrouperCalcInfo grouperCalcNormal;
    private GrouperCalcInfo grouperCalcLow;

}
