package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.SettleGrouperRel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 结算方式分组器关系Mapper接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface SettleGrouperRelMapper {
    /**
     * 查询结算方式分组器关系
     *
     * @param settleGrouperRelId 结算方式分组器关系主键
     * @return 结算方式分组器关系
     */
    public SettleGrouperRel selectSettleGrouperRelBySettleGrouperRelId(Long settleGrouperRelId);

    /**
     * 查询结算方式分组器关系列表
     *
     * @param settleGrouperRel 结算方式分组器关系
     * @return 结算方式分组器关系集合
     */
    public List<SettleGrouperRel> selectSettleGrouperRelList(SettleGrouperRel settleGrouperRel);

    /**
     * 新增结算方式分组器关系
     *
     * @param settleGrouperRel 结算方式分组器关系
     * @return 结果
     */
    public int insertSettleGrouperRel(SettleGrouperRel settleGrouperRel);

    /**
     * 修改结算方式分组器关系
     *
     * @param settleGrouperRel 结算方式分组器关系
     * @return 结果
     */
    public int updateSettleGrouperRel(SettleGrouperRel settleGrouperRel);

    /**
     * 删除结算方式分组器关系
     *
     * @param settleGrouperRelId 结算方式分组器关系主键
     * @return 结果
     */
    public int deleteSettleGrouperRelBySettleGrouperRelId(Long settleGrouperRelId);

    /**
     * 批量删除结算方式分组器关系
     *
     * @param settleGrouperRelIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSettleGrouperRelBySettleGrouperRelIds(String[] settleGrouperRelIds);

    void deleteSettleGrouperRelByGroupeId(@Param("groupDictId") Long groupDictId);
}
