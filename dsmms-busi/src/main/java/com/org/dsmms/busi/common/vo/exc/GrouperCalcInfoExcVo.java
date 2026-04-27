package com.org.dsmms.busi.common.vo.exc;

import com.org.dsmms.busi.common.domain.GrouperCalcInfo;
import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-02-11 12:28
 * @Describe
 */
@Data
public class GrouperCalcInfoExcVo {
    private String SettleCode;
    private GrouperCalcInfo grouperCalcHigh;
    private GrouperCalcInfo grouperCalcNormal;
    private GrouperCalcInfo grouperCalcLow;
}
