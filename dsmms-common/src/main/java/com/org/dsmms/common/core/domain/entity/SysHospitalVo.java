package com.org.dsmms.common.core.domain.entity;

import com.org.dsmms.common.core.domain.entity.SysDept;
import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2022-12-29 21:22
 * @Describe
 */
@Data
public class SysHospitalVo extends SysDept {
    private String hospitalLevelCode;
    private String hospitalLevelName;
    private String hospitalTypeCode;
    private String hospitalTypeName;
    private String planAsWholeCode;
    private String planASWholeName;
}
