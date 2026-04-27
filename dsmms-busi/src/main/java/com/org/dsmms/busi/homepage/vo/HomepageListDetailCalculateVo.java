package com.org.dsmms.busi.homepage.vo;

import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.dip.domain.HomePageDipLotHis;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.model.homepage.vo.ListFeeVo;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.domain.VisitInfo;
import com.org.dsmms.busi.settl.vo.PayByFoundVo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-03-17 15:55
 * @Describe
 */
@Data
public class HomepageListDetailCalculateVo {

    //dip结果
    private HomePageDipLotInfo homePageDipLotInfo;
    //dip历史结果
    private HomePageDipLotHis homePageDipLotHis;
    //质控结果
    private VerifBatch verifBatch;
    //记录标准rw和结算rw
    private SettleDict settleDict;
    //质控详细结果
    private List<VerifCodeBatchDetail> codeVerifBatchDetails;
    //医保智能审核结果
    private List<VerifAuditBatchDetail> verifAuditBatchDetails;

    private List<VerifBatchDetail> unCodeVerifBatchDetails;
    //费用比
    @ApiModelProperty(name = "费用比")
    private BigDecimal feeRatio;
    @ApiModelProperty(name = "旧费用比")
    private BigDecimal oldFeeRatio;
    //实际住院日
    @ApiModelProperty(name = "实际住院日")
    private Integer actualDay;
    @ApiModelProperty(name = "总费用与结算标准差值")
    private BigDecimal amountSubSettle;
}
