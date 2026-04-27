package com.org.dsmms.busi.homepage.vo.audit.problem;

import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditFeeDetailListVo;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-06-19 13:48
 * @Describe 审核用计算结果
 */
@Data
@ApiModel("审核用计算结果")
public class VerifAuditMedicalDetailCalculateVo {
    //审核结果
    private VerifAuditBatch verifAuditBatch;
    //审核详细结果
    private List<VerifAuditBatchDetail> verifAuditBatchDetails;
    //费用详情结果
    private List<VerifAuditFeeDetailListVo> verifAuditFeeDetailListVos;

}
