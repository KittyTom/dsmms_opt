package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtend;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * @author 不知名小卒
 * @create 2023-02-15 15:00
 * @Describe
 */

@ApiModel("病案首页诊断信息扩展对象")
public class HomePageDiagExtdVoExc extends HomepageDiagnosisExtendExc {

    /**
     * 扩展诊断名称对应的排序位置
     */
    @ApiModelProperty("扩展诊断名称对应的排序位置")
    private String itemName;

    /**
     * 扩展诊断编码对应的排序位置
     */
    @ApiModelProperty("扩展诊断编码对应的排序位置")
    private String itemCode;

    /**
     * 数据状态名称
     */
    @ApiModelProperty("数据状态名称")
    private String statusCdName;

    /**
     * 创建的工号/医生名称
     */
    @ApiModelProperty("创建的工号/医生名称")
    private String createStaffName;
    /**
     * 修改的工号/医生名称
     */
    @ApiModelProperty("修改的工号/医生名称")
    private String updateStaffName;


    public String getItemName() {
        setItemName();
        return itemName;
    }

    public void setItemName() {
        if (super.getDiagnosisSort() != null && super.getDiagnosisSort() > 0) {
            this.itemName = "diagnosisName" + super.getDiagnosisSort();
        } else {
            this.itemName = "diagnosisName";
        }
    }

    public String getItemCode() {
        setItemCode();
        return itemCode;
    }

    public void setItemCode() {
        if (super.getDiagnosisSort() != null && super.getDiagnosisSort() > 0) {
            this.itemCode = "diagnosisCode" + super.getDiagnosisSort();
        } else {
            this.itemCode = "diagnosisCode";
        }
    }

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
}
