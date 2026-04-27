package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.busi.homepage.domain.ListOperation;
import com.org.dsmms.busi.homepage.domain.ListOperationDetail;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-02-15 14:56
 * @Describe
 */

@ApiModel("手术列对象")
public class ListOperationVoExc extends ListOperationExc {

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
    private ListOperationDetailExc listOperationDetail;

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

    public ListOperationDetailExc getListOperationDetail() {
        return listOperationDetail;
    }

    public void setListOperationDetail(ListOperationDetailExc listOperationDetail) {
        this.listOperationDetail = listOperationDetail;
    }
}
