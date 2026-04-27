package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BehospNurseMapper;
import com.org.dsmms.busi.settl.domain.BehospNurse;
import com.org.dsmms.busi.settl.service.IBehospNurseService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 住院护理记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BehospNurseServiceImpl implements IBehospNurseService {
    @Autowired
    private BehospNurseMapper behospNurseMapper;

    /**
     * 查询住院护理记录
     *
     * @param behospNurseId 住院护理记录主键
     * @return 住院护理记录
     */
    @Override
    public BehospNurse selectBehospNurseByBehospNurseId(Long behospNurseId) {
        return behospNurseMapper.selectBehospNurseByBehospNurseId(behospNurseId);
    }

    /**
     * 查询住院护理记录列表
     *
     * @param behospNurse 住院护理记录
     * @return 住院护理记录
     */
    @Override
    public List<BehospNurse> selectBehospNurseList(BehospNurse behospNurse) {
        return behospNurseMapper.selectBehospNurseList(behospNurse);
    }

    /**
     * 新增住院护理记录
     *
     * @param behospNurse 住院护理记录
     * @return 结果
     */
    @Override
    public int insertBehospNurse(BehospNurse behospNurse) {
        behospNurse.setCreateTime(DateUtils.getNowDate());
        return behospNurseMapper.insertBehospNurse(behospNurse);
    }

    /**
     * 修改住院护理记录
     *
     * @param behospNurse 住院护理记录
     * @return 结果
     */
    @Override
    public int updateBehospNurse(BehospNurse behospNurse) {
        behospNurse.setUpdateTime(DateUtils.getNowDate());
        return behospNurseMapper.updateBehospNurse(behospNurse);
    }

    /**
     * 批量删除住院护理记录
     *
     * @param behospNurseIds 需要删除的住院护理记录主键
     * @return 结果
     */
    @Override
    public int deleteBehospNurseByBehospNurseIds(String behospNurseIds) {
        return behospNurseMapper.deleteBehospNurseByBehospNurseIds(Convert.toStrArray(behospNurseIds));
    }

    /**
     * 删除住院护理记录信息
     *
     * @param behospNurseId 住院护理记录主键
     * @return 结果
     */
    @Override
    public int deleteBehospNurseByBehospNurseId(Long behospNurseId) {
        return behospNurseMapper.deleteBehospNurseByBehospNurseId(behospNurseId);
    }
}
