package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BehospSurgeryMapper;
import com.org.dsmms.busi.settl.domain.BehospSurgery;
import com.org.dsmms.busi.settl.service.IBehospSurgeryService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 住院手术记录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BehospSurgeryServiceImpl implements IBehospSurgeryService {
    @Autowired
    private BehospSurgeryMapper behospSurgeryMapper;

    /**
     * 查询住院手术记录信息
     *
     * @param behospSurgeryId 住院手术记录信息主键
     * @return 住院手术记录信息
     */
    @Override
    public BehospSurgery selectBehospSurgeryByBehospSurgeryId(Long behospSurgeryId) {
        return behospSurgeryMapper.selectBehospSurgeryByBehospSurgeryId(behospSurgeryId);
    }

    /**
     * 查询住院手术记录信息列表
     *
     * @param behospSurgery 住院手术记录信息
     * @return 住院手术记录信息
     */
    @Override
    public List<BehospSurgery> selectBehospSurgeryList(BehospSurgery behospSurgery) {
        return behospSurgeryMapper.selectBehospSurgeryList(behospSurgery);
    }

    /**
     * 新增住院手术记录信息
     *
     * @param behospSurgery 住院手术记录信息
     * @return 结果
     */
    @Override
    public int insertBehospSurgery(BehospSurgery behospSurgery) {
        behospSurgery.setCreateTime(DateUtils.getNowDate());
        return behospSurgeryMapper.insertBehospSurgery(behospSurgery);
    }

    /**
     * 修改住院手术记录信息
     *
     * @param behospSurgery 住院手术记录信息
     * @return 结果
     */
    @Override
    public int updateBehospSurgery(BehospSurgery behospSurgery) {
        behospSurgery.setUpdateTime(DateUtils.getNowDate());
        return behospSurgeryMapper.updateBehospSurgery(behospSurgery);
    }

    /**
     * 批量删除住院手术记录信息
     *
     * @param behospSurgeryIds 需要删除的住院手术记录信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospSurgeryByBehospSurgeryIds(String behospSurgeryIds) {
        return behospSurgeryMapper.deleteBehospSurgeryByBehospSurgeryIds(Convert.toStrArray(behospSurgeryIds));
    }

    /**
     * 删除住院手术记录信息信息
     *
     * @param behospSurgeryId 住院手术记录信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospSurgeryByBehospSurgeryId(Long behospSurgeryId) {
        return behospSurgeryMapper.deleteBehospSurgeryByBehospSurgeryId(behospSurgeryId);
    }
}
