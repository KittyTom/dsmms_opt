package com.org.dsmms.busi.common.vo.exc;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 结算方式分组器关系对象 settle_grouper_rel
 *
 * @author Captain
 * @date 2022-11-20
 */
public class SettleGrouperRelExc {
    /**
     * 记录主键
     */
    private Long settleGrouperRelId;

    /**
     * 结算方式
     */
    private Long settleDictId;

    /**
     * 分组器表主键
     */
    private Long grouperDictId;

    public SettleGrouperRelExc(Long settleDictId) {
        super();
    }
    public SettleGrouperRelExc() {
    }

    public SettleGrouperRelExc(Long settleDictId, Long grouperDictId) {
        this.settleDictId = settleDictId;
        this.grouperDictId = grouperDictId;
    }

    public void setSettleGrouperRelId(Long settleGrouperRelId) {
        this.settleGrouperRelId = settleGrouperRelId;
    }

    public Long getSettleGrouperRelId() {
        return settleGrouperRelId;
    }

    public void setSettleDictId(Long settleDictId) {
        this.settleDictId = settleDictId;
    }

    public Long getSettleDictId() {
        return settleDictId;
    }

    public void setGrouperDictId(Long grouperDictId) {
        this.grouperDictId = grouperDictId;
    }

    public Long getGrouperDictId() {
        return grouperDictId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("settleGrouperRelId" , getSettleGrouperRelId())
                .append("settleDictId" , getSettleDictId())
                .append("grouperDictId" , getGrouperDictId())
                .toString();
    }
}
