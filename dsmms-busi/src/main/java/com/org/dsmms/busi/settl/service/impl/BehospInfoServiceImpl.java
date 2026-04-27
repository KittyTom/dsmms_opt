package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BehospInfoMapper;
import com.org.dsmms.busi.settl.domain.BehospInfo;
import com.org.dsmms.busi.settl.service.IBehospInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 住院患者信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BehospInfoServiceImpl implements IBehospInfoService {
    @Autowired
    private BehospInfoMapper behospInfoMapper;

    /**
     * 查询住院患者信息
     *
     * @param behospInfoId 住院患者信息主键
     * @return 住院患者信息
     */
    @Override
    public BehospInfo selectBehospInfoByBehospInfoId(Long behospInfoId) {
        return behospInfoMapper.selectBehospInfoByBehospInfoId(behospInfoId);
    }

    /**
     * 查询住院患者信息列表
     *
     * @param behospInfo 住院患者信息
     * @return 住院患者信息
     */
    @Override
    public List<BehospInfo> selectBehospInfoList(BehospInfo behospInfo) {
        return behospInfoMapper.selectBehospInfoList(behospInfo);
    }

    /**
     * 新增住院患者信息
     *
     * @param behospInfo 住院患者信息
     * @return 结果
     */
    @Override
    public int insertBehospInfo(BehospInfo behospInfo) {
        behospInfo.setCreateTime(DateUtils.getNowDate());
        return behospInfoMapper.insertBehospInfo(behospInfo);
    }

    /**
     * 修改住院患者信息
     *
     * @param behospInfo 住院患者信息
     * @return 结果
     */
    @Override
    public int updateBehospInfo(BehospInfo behospInfo) {
        behospInfo.setUpdateTime(DateUtils.getNowDate());
        return behospInfoMapper.updateBehospInfo(behospInfo);
    }

    /**
     * 批量删除住院患者信息
     *
     * @param behospInfoIds 需要删除的住院患者信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospInfoByBehospInfoIds(String behospInfoIds) {
        return behospInfoMapper.deleteBehospInfoByBehospInfoIds(Convert.toStrArray(behospInfoIds));
    }

    /**
     * 删除住院患者信息信息
     *
     * @param behospInfoId 住院患者信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospInfoByBehospInfoId(Long behospInfoId) {
        return behospInfoMapper.deleteBehospInfoByBehospInfoId(behospInfoId);
    }
}
