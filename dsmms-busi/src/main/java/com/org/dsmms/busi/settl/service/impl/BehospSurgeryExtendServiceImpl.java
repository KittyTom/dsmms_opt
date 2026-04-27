package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BehospSurgeryExtendMapper;
import com.org.dsmms.busi.settl.domain.BehospSurgeryExtend;
import com.org.dsmms.busi.settl.service.IBehospSurgeryExtendService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 住院手术记录扩展信Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BehospSurgeryExtendServiceImpl implements IBehospSurgeryExtendService {
    @Autowired
    private BehospSurgeryExtendMapper behospSurgeryExtendMapper;

    /**
     * 查询住院手术记录扩展信
     *
     * @param behospSurgeryExtendId 住院手术记录扩展信主键
     * @return 住院手术记录扩展信
     */
    @Override
    public BehospSurgeryExtend selectBehospSurgeryExtendByBehospSurgeryExtendId(Long behospSurgeryExtendId) {
        return behospSurgeryExtendMapper.selectBehospSurgeryExtendByBehospSurgeryExtendId(behospSurgeryExtendId);
    }

    /**
     * 查询住院手术记录扩展信列表
     *
     * @param behospSurgeryExtend 住院手术记录扩展信
     * @return 住院手术记录扩展信
     */
    @Override
    public List<BehospSurgeryExtend> selectBehospSurgeryExtendList(BehospSurgeryExtend behospSurgeryExtend) {
        return behospSurgeryExtendMapper.selectBehospSurgeryExtendList(behospSurgeryExtend);
    }

    /**
     * 新增住院手术记录扩展信
     *
     * @param behospSurgeryExtend 住院手术记录扩展信
     * @return 结果
     */
    @Override
    public int insertBehospSurgeryExtend(BehospSurgeryExtend behospSurgeryExtend) {
        behospSurgeryExtend.setCreateTime(DateUtils.getNowDate());
        return behospSurgeryExtendMapper.insertBehospSurgeryExtend(behospSurgeryExtend);
    }

    /**
     * 修改住院手术记录扩展信
     *
     * @param behospSurgeryExtend 住院手术记录扩展信
     * @return 结果
     */
    @Override
    public int updateBehospSurgeryExtend(BehospSurgeryExtend behospSurgeryExtend) {
        behospSurgeryExtend.setUpdateTime(DateUtils.getNowDate());
        return behospSurgeryExtendMapper.updateBehospSurgeryExtend(behospSurgeryExtend);
    }

    /**
     * 批量删除住院手术记录扩展信
     *
     * @param behospSurgeryExtendIds 需要删除的住院手术记录扩展信主键
     * @return 结果
     */
    @Override
    public int deleteBehospSurgeryExtendByBehospSurgeryExtendIds(String behospSurgeryExtendIds) {
        return behospSurgeryExtendMapper.deleteBehospSurgeryExtendByBehospSurgeryExtendIds(Convert.toStrArray(behospSurgeryExtendIds));
    }

    /**
     * 删除住院手术记录扩展信信息
     *
     * @param behospSurgeryExtendId 住院手术记录扩展信主键
     * @return 结果
     */
    @Override
    public int deleteBehospSurgeryExtendByBehospSurgeryExtendId(Long behospSurgeryExtendId) {
        return behospSurgeryExtendMapper.deleteBehospSurgeryExtendByBehospSurgeryExtendId(behospSurgeryExtendId);
    }
}
