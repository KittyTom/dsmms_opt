package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.SettleGrouperRel;
import com.org.dsmms.busi.common.mapper.SettleGrouperRelMapper;
import com.org.dsmms.busi.common.service.ISettleGrouperRelService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 结算方式分组器关系Service业务层处理
 *
 * @author Captain
 * @date 2022-11-20
 */
@Service
public class SettleGrouperRelServiceImpl implements ISettleGrouperRelService {
    @Autowired
    private SettleGrouperRelMapper settleGrouperRelMapper;

    /**
     * 查询结算方式分组器关系
     *
     * @param settleGrouperRelId 结算方式分组器关系主键
     * @return 结算方式分组器关系
     */
    @Override
    public SettleGrouperRel selectSettleGrouperRelBySettleGrouperRelId(Long settleGrouperRelId) {
        return settleGrouperRelMapper.selectSettleGrouperRelBySettleGrouperRelId(settleGrouperRelId);
    }

    /**
     * 查询结算方式分组器关系列表
     *
     * @param settleGrouperRel 结算方式分组器关系
     * @return 结算方式分组器关系
     */
    @Override
    public List<SettleGrouperRel> selectSettleGrouperRelList(SettleGrouperRel settleGrouperRel) {
        return settleGrouperRelMapper.selectSettleGrouperRelList(settleGrouperRel);
    }

    /**
     * 新增结算方式分组器关系
     *
     * @param settleGrouperRel 结算方式分组器关系
     * @return 结果
     */
    @Override
    public int insertSettleGrouperRel(SettleGrouperRel settleGrouperRel) {
        return settleGrouperRelMapper.insertSettleGrouperRel(settleGrouperRel);
    }

    /**
     * 修改结算方式分组器关系
     *
     * @param settleGrouperRel 结算方式分组器关系
     * @return 结果
     */
    @Override
    public int updateSettleGrouperRel(SettleGrouperRel settleGrouperRel) {
        return settleGrouperRelMapper.updateSettleGrouperRel(settleGrouperRel);
    }

    /**
     * 批量删除结算方式分组器关系
     *
     * @param settleGrouperRelIds 需要删除的结算方式分组器关系主键
     * @return 结果
     */
    @Override
    public int deleteSettleGrouperRelBySettleGrouperRelIds(String settleGrouperRelIds) {
        return settleGrouperRelMapper.deleteSettleGrouperRelBySettleGrouperRelIds(Convert.toStrArray(settleGrouperRelIds));
    }

    /**
     * 删除结算方式分组器关系信息
     *
     * @param settleGrouperRelId 结算方式分组器关系主键
     * @return 结果
     */
    @Override
    public int deleteSettleGrouperRelBySettleGrouperRelId(Long settleGrouperRelId) {
        return settleGrouperRelMapper.deleteSettleGrouperRelBySettleGrouperRelId(settleGrouperRelId);
    }

    @Override
    public void deleteSettleGrouperRelByGroupeId(Long groupDictId) {
        settleGrouperRelMapper.deleteSettleGrouperRelByGroupeId(groupDictId);
    }
}
