package com.org.dsmms.common.core.domain.vo.exc;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.common.core.domain.entity.SysDeptVo;
import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-02-15 14:05
 * @Describe
 */
@Data
public class SysDeptVoExc extends SysDeptExc {
    private Integer userNumber;
    @Excel(name = "床位数")
    private Integer bedNumber;
    private String backCode;
    private String backCond;
    private List<SysDeptVo> children;
}
