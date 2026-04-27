package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.MislBloodInfo;
import com.org.dsmms.busi.kc.mapper.MislBloodInfoMapper;
import com.org.dsmms.busi.kc.service.IMislBloodInfoService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 血液信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-08
 */
@Service
public class MislBloodInfoServiceImpl implements IMislBloodInfoService {
    @Autowired
    private MislBloodInfoMapper mislBloodInfoMapper;

    /**
     * 查询血液信息
     *
     * @param mislBloodId 血液信息主键
     * @return 血液信息
     */
    @Override
    public MislBloodInfo selectMislBloodInfoByMislBloodId(Long mislBloodId) {
        return mislBloodInfoMapper.selectMislBloodInfoByMislBloodId(mislBloodId);
    }

    /**
     * 查询血液信息列表
     *
     * @param mislBloodInfo 血液信息
     * @return 血液信息
     */
    @Override
    public List<MislBloodInfo> selectMislBloodInfoList(MislBloodInfo mislBloodInfo) {
        return mislBloodInfoMapper.selectMislBloodInfoList(mislBloodInfo);
    }

    /**
     * 新增血液信息
     *
     * @param mislBloodInfo 血液信息
     * @return 结果
     */
    @Override
    public int insertMislBloodInfo(MislBloodInfo mislBloodInfo) {
        return mislBloodInfoMapper.insertMislBloodInfo(mislBloodInfo);
    }

    /**
     * 修改血液信息
     *
     * @param mislBloodInfo 血液信息
     * @return 结果
     */
    @Override
    public int updateMislBloodInfo(MislBloodInfo mislBloodInfo) {
        return mislBloodInfoMapper.updateMislBloodInfo(mislBloodInfo);
    }

    /**
     * 批量删除血液信息
     *
     * @param mislBloodIds 需要删除的血液信息主键
     * @return 结果
     */
    @Override
    public int deleteMislBloodInfoByMislBloodIds(String mislBloodIds) {
        return mislBloodInfoMapper.deleteMislBloodInfoByMislBloodIds(Convert.toStrArray(mislBloodIds));
    }

    /**
     * 删除血液信息信息
     *
     * @param mislBloodId 血液信息主键
     * @return 结果
     */
    @Override
    public int deleteMislBloodInfoByMislBloodId(Long mislBloodId) {
        return mislBloodInfoMapper.deleteMislBloodInfoByMislBloodId(mislBloodId);
    }
}
