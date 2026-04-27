package com.org.dsmms.busi.model.homepage.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.homepage.domain.ListOperationDetail;
import com.org.dsmms.busi.homepage.domain.MdedrecordsBabyInfo;
import com.org.dsmms.busi.homepage.domain.MdedrecordsVent;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.vo.exc.ListOperationExc;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.domain.VisitInfo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 病案首页加结算主单详细信息对象
 *
 * @author Captain
 * @date 2022-11-06
 */
@ApiModel("病案首页加结算清单详细信息对象")
public class MedicalHomePageVo extends MedicalHomePage {
    /**
     * 数据状态名称
     */
    @ApiModelProperty("数据状态名称")
    private String statusCdName;

    /**
     * 创建的工号/医生名称
     */
    @ApiModelProperty("创建工号/医生名称")
    private String createStaffName;
    /**
     * 修改的工号/医生名称
     */
    @ApiModelProperty("修改的工号医生名称")
    private String updateStaffName;


    // 手术列表
    private List<ListOperationVoExc1> listOperations;
    //dip明细
    private HomePageDipLotInfo homePageDipLotInfo;

    // 病案首页诊断扩展信息
    private List<HomePageDiagExtdVo> homePageDiagExtdVos;
    //新生儿信息
    private MdedrecordsBabyInfo mdedrecordsBabyInfo;
    //记录患者基本信息
    private PatientInfo patientInfo;
    //记录就诊信息
    private VisitInfo visitInfo;
    //呼吸机
    private MdedrecordsVent mdedrecordsVent;
    //记录标准rw和结算rw
    private SettleDict settleDict;
    //费用比
    @ApiModelProperty(name = "费用比")
    private BigDecimal feeRatio;
    //实际住院日
    @ApiModelProperty(name = "实际住院日")
    private Integer actualDay;

    @ApiModelProperty("DIP统筹基金收入")
    private BigDecimal dipPoolOfIncome;

    @ApiModelProperty("DIP统筹基金收入变化")
    private BigDecimal poolOfIncomeChange;

    @ApiModelProperty("原统筹支付费用")
    private BigDecimal oldPoolOfIncome;

    public String getStatusCdName() {
        return statusCdName;
    }

    public void setStatusCdName(String statusCdName) {
        this.statusCdName = statusCdName;
    }

    public String getCreateStaffName() {
        return createStaffName;
    }

    public void setCreateStaffName(String createStaffName) {
        this.createStaffName = createStaffName;
    }

    public String getUpdateStaffName() {
        return updateStaffName;
    }

    public void setUpdateStaffName(String updateStaffName) {
        this.updateStaffName = updateStaffName;
    }

    public List<ListOperationVoExc1> getListOperations() {
        return listOperations;
    }

    public void setListOperations(List<ListOperationVoExc1> listOperations) {
        this.listOperations = listOperations;
    }

    public List<HomePageDiagExtdVo> getHomePageDiagExtdVos() {
        return homePageDiagExtdVos;
    }

    public void setHomePageDiagExtdVos(List<HomePageDiagExtdVo> homePageDiagExtdVos) {
        this.homePageDiagExtdVos = homePageDiagExtdVos;
    }

    public PatientInfo getPatientInfo() {
        return patientInfo;
    }

    public void setPatientInfo(PatientInfo patientInfo) {
        this.patientInfo = patientInfo;
    }

    public VisitInfo getVisitInfo() {
        return visitInfo;
    }

    public void setVisitInfo(VisitInfo visitInfo) {
        this.visitInfo = visitInfo;
    }

    public HomePageDipLotInfo getHomePageDipLotInfo() {
        return homePageDipLotInfo;
    }

    public void setHomePageDipLotInfo(HomePageDipLotInfo homePageDipLotInfo) {
        this.homePageDipLotInfo = homePageDipLotInfo;
    }

    public BigDecimal getFeeRatio() {
        return feeRatio;
    }

    public void setFeeRatio(BigDecimal feeRatio) {
        this.feeRatio = feeRatio;
    }

    public MdedrecordsVent getMdedrecordsVent() {
        return mdedrecordsVent;
    }

    public void setMdedrecordsVent(MdedrecordsVent mdedrecordsVent) {

        this.mdedrecordsVent = mdedrecordsVent;
    }

    public BigDecimal getDipPoolOfIncome() {
        return dipPoolOfIncome;
    }

    public void setDipPoolOfIncome(BigDecimal dipPoolOfIncome) {
        this.dipPoolOfIncome = dipPoolOfIncome;
    }

    public BigDecimal getPoolOfIncomeChange() {
        return poolOfIncomeChange;
    }

    public void setPoolOfIncomeChange(BigDecimal poolOfIncomeChange) {
        this.poolOfIncomeChange = poolOfIncomeChange;
    }

    public BigDecimal getOldPoolOfIncome() {
        return oldPoolOfIncome;
    }

    public void setOldPoolOfIncome(BigDecimal oldPoolOfIncome) {

        this.oldPoolOfIncome = oldPoolOfIncome;
    }

    public MdedrecordsBabyInfo getMdedrecordsBabyInfo() {
        return mdedrecordsBabyInfo;
    }

    public void setMdedrecordsBabyInfo(MdedrecordsBabyInfo mdedrecordsBabyInfo) {
        this.mdedrecordsBabyInfo = mdedrecordsBabyInfo;
    }

    public SettleDict getSettleDict() {
        return settleDict;
    }

    public void setSettleDict(SettleDict settleDict) {

        this.settleDict = settleDict;
    }

    public Integer getActualDay() {
        return actualDay;
    }

    public void setActualDay(Integer actualDay) {
        this.actualDay = actualDay;
    }
}
