package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.common.vo.exc.SettleDictExc;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.vo.HomePageDipLotInfoExc;
import com.org.dsmms.busi.homepage.domain.MdedrecordsBabyInfo;
import com.org.dsmms.busi.homepage.domain.MdedrecordsVent;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.model.homepage.vo.ListOperationVo;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.domain.VisitInfo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import com.org.dsmms.busi.settl.vo.exc.PatientInfoExc;
import com.org.dsmms.busi.settl.vo.exc.VisitInfoExc;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-02-15 16:21
 * @Describe
 */
public class MedicalHomePageVoExc extends MedicalHomePageExc {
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
    //实际住院日
    @ApiModelProperty(name = "实际住院日")
    private Integer actualDay;

    //手术列表
    private List<ListOperationVoExc1> listOperations;
    //dip明细
    private HomePageDipLotInfoExc homePageDipLotInfo;
    //新生儿信息
    private MdedrecordsBabyInfoExc mdedrecordsBabyInfo;
    // 病案首页诊断扩展信息
    private List<HomePageDiagExtdVoExc> homePageDiagExtdVos;
    //记录患者基本信息
    private PatientInfoExc patientInfo;
    //记录就诊信息
    private VisitInfoExc visitInfo;
    //结算方式信息
    private SettleDictExc settleDict;
    //呼吸机
    private MdedrecordsVentExc mdedrecordsVent;
    //费用比
    @ApiModelProperty(name = "费用比")
    private BigDecimal feeRatio;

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

    public HomePageDipLotInfoExc getHomePageDipLotInfo() {
        return homePageDipLotInfo;
    }

    public void setHomePageDipLotInfo(HomePageDipLotInfoExc homePageDipLotInfo) {
        this.homePageDipLotInfo = homePageDipLotInfo;
    }

    public List<HomePageDiagExtdVoExc> getHomePageDiagExtdVos() {
        return homePageDiagExtdVos;
    }

    public void setHomePageDiagExtdVos(List<HomePageDiagExtdVoExc> homePageDiagExtdVos) {
        this.homePageDiagExtdVos = homePageDiagExtdVos;
    }

    public MdedrecordsBabyInfoExc getMdedrecordsBabyInfo() {
        return mdedrecordsBabyInfo;
    }

    public void setMdedrecordsBabyInfo(MdedrecordsBabyInfoExc mdedrecordsBabyInfo) {
        this.mdedrecordsBabyInfo = mdedrecordsBabyInfo;
    }

    public PatientInfoExc getPatientInfo() {
        return patientInfo;
    }

    public void setPatientInfo(PatientInfoExc patientInfo) {
        this.patientInfo = patientInfo;
    }

    public VisitInfoExc getVisitInfo() {
        return visitInfo;
    }

    public void setVisitInfo(VisitInfoExc visitInfo) {
        this.visitInfo = visitInfo;
    }

    public MdedrecordsVentExc getMdedrecordsVent() {
        return mdedrecordsVent;
    }

    public void setMdedrecordsVent(MdedrecordsVentExc mdedrecordsVent) {
        this.mdedrecordsVent = mdedrecordsVent;
    }

    public BigDecimal getFeeRatio() {
        return feeRatio;
    }

    public void setFeeRatio(BigDecimal feeRatio) {
        this.feeRatio = feeRatio;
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


    public SettleDictExc getSettleDict() {
        return settleDict;
    }

    public void setSettleDict(SettleDictExc settleDict) {
        this.settleDict = settleDict;
    }

    public Integer getActualDay() {
        return actualDay;
    }

    public void setActualDay(Integer actualDay) {
        this.actualDay = actualDay;
    }
}

