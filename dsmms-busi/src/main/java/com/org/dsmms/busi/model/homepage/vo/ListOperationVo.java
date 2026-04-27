package com.org.dsmms.busi.model.homepage.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.busi.homepage.domain.ListOperation;
import com.org.dsmms.busi.homepage.domain.ListOperationDetail;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 手术列对象 list_operation
 *
 * @author Captain
 * @date 2022-11-06
 */
@ApiModel("手术列对象")
public class ListOperationVo extends ListOperation {

    /**
     * 数据状态名称
     */
    @ApiModelProperty("数据状态名称")
    private String statusCdName;

    /**
     * 创建的工号/医生名称
     */
    @ApiModelProperty("数据状态名称")
    private String createStaffName;
    /**
     * 修改的工号/医生名称
     */
    @ApiModelProperty("数据状态名称")
    private String updateStaffName;

    /**
     * 手术明细信息
     */
    private ListOperationDetail listOperationDetail;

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

    public ListOperationDetail getListOperationDetail() {
        return listOperationDetail;
    }

    public void setListOperationDetail(ListOperationDetail listOperationDetail) {
        this.listOperationDetail = listOperationDetail;
    }
}
