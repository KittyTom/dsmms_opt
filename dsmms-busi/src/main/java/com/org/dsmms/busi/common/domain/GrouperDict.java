package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Size;

/**
 * 分组器对象 grouper_dict
 *
 * @author Captain
 * @date 2022-11-20
 */
@ApiModel("分组器编码")
public class GrouperDict extends BaseEntity {

    /**
     * 记录主键
     */
    @ApiModelProperty("分组器主键")
    private Long grouperDictId;

    /**
     * 分组器编码
     */

    @ApiModelProperty("分组器编码")
    private String grouperDictCode;

    /**
     * 分组器名称
     */

    @ApiModelProperty("分组器名称")
    private String grouperDictName;

    /**
     * 分组类型
     */
    @ApiModelProperty("分组类型")
    private String grouperTypeCode;

    /**
     * 分组类型名称
     */
    @ApiModelProperty("分组类型名称")
    private String grouperTypeName;

    /**
     * 分组类链接
     */
    @ApiModelProperty("分组器链接")
    @Length(min = 0, max = 50)
    private String grouperLink;

    /**
     * 分组类状态
     */

    @ApiModelProperty("分组器状态")
    private Integer grouperStatus;

    /**
     * 排序
     */

    @ApiModelProperty("排序")
    private Long grouperSort;

    public void setGrouperDictId(Long grouperDictId) {
        this.grouperDictId = grouperDictId;
    }

    public Long getGrouperDictId() {
        return grouperDictId;
    }

    public void setGrouperDictCode(String grouperDictCode) {
        this.grouperDictCode = grouperDictCode;
    }

    public String getGrouperDictCode() {
        return grouperDictCode;
    }

    public void setGrouperDictName(String grouperDictName) {
        this.grouperDictName = grouperDictName;
    }

    public String getGrouperDictName() {
        return grouperDictName;
    }

    public void setGrouperTypeCode(String grouperTypeCode) {
        this.grouperTypeCode = grouperTypeCode;
    }

    public String getGrouperTypeCode() {
        return grouperTypeCode;
    }

    public void setGrouperTypeName(String grouperTypeName) {
        this.grouperTypeName = grouperTypeName;
    }

    public String getGrouperTypeName() {
        return grouperTypeName;
    }

    public void setGrouperLink(String grouperLink) {
        this.grouperLink = grouperLink;
    }

    public String getGrouperLink() {
        return grouperLink;
    }


    public Integer getGrouperStatus() {
        return grouperStatus;
    }

    public void setGrouperStatus(Integer grouperStatus) {
        this.grouperStatus = grouperStatus;
    }

    public void setGrouperSort(Long grouperSort) {
        this.grouperSort = grouperSort;
    }

    public Long getGrouperSort() {
        return grouperSort;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("grouperDictId", getGrouperDictId())
                .append("grouperDictCode", getGrouperDictCode())
                .append("grouperDictName", getGrouperDictName())
                .append("grouperTypeCode", getGrouperTypeCode())
                .append("grouperTypeName", getGrouperTypeName())
                .append("grouperLink", getGrouperLink())
                .append("grouperStatus", getGrouperStatus())
                .append("grouperSort", getGrouperSort())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}
