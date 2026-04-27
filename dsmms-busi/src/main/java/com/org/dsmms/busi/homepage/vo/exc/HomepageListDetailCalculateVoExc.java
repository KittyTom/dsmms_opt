package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.common.vo.exc.SettleDictExc;
import com.org.dsmms.busi.dip.domain.HomePageDipLotHis;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.vo.HomePageDipLotHisExc;
import com.org.dsmms.busi.homepage.domain.VerifAuditBatchDetail;
import com.org.dsmms.busi.homepage.domain.VerifBatch;
import com.org.dsmms.busi.homepage.domain.VerifBatchDetail;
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
public class HomepageListDetailCalculateVoExc {

    //dip结果
    private HomePageDipLotInfo homePageDipLotInfo;
    //dip历史结果
    private HomePageDipLotHisExc homePageDipLotHis;
    //质控结果
    private VerifBatchExc verifBatch;
    //记录标准rw和结算rw
    private SettleDictExc settleDict;
    //质控详细结果
    private List<VerifCodeBatchDetailExc> codeVerifBatchDetails;
    //医保智能审核结果
    private List<VerifAuditBatchDetail> verifAuditBatchDetails;
    @ApiModelProperty("编码质控部分（新）")
    private List<VerifBatchDetailExc> unCodeVerifBatchDetails;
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
