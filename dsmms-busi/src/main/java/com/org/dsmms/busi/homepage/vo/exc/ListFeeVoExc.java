package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.busi.homepage.domain.ListFee;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.awt.*;

/**
 * @author 不知名小卒
 * @create 2023-02-15 14:53
 * @Describe
 */
@ApiModel("费用对象")
public class ListFeeVoExc extends ListFeeExc {

    /**
     * 数据状态名称
     */
    @ApiModelProperty("数据状态对象")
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
