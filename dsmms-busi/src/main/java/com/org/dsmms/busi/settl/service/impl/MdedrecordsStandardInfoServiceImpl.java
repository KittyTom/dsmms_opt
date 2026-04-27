package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsStandardInfoMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsStandardInfo;
import com.org.dsmms.busi.settl.service.IMdedrecordsStandardInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页STANDARD信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsStandardInfoServiceImpl implements IMdedrecordsStandardInfoService {
    @Autowired
    private MdedrecordsStandardInfoMapper mdedrecordsStandardInfoMapper;

    /**
     * 查询病案首页STANDARD信息
     *
     * @param mdedrecordsStandardInfoId 病案首页STANDARD信息主键
     * @return 病案首页STANDARD信息
     */
    @Override
    public MdedrecordsStandardInfo selectMdedrecordsStandardInfoByMdedrecordsStandardInfoId(Long mdedrecordsStandardInfoId) {
        return mdedrecordsStandardInfoMapper.selectMdedrecordsStandardInfoByMdedrecordsStandardInfoId(mdedrecordsStandardInfoId);
    }

    /**
     * 查询病案首页STANDARD信息列表
     *
     * @param mdedrecordsStandardInfo 病案首页STANDARD信息
     * @return 病案首页STANDARD信息
     */
    @Override
    public List<MdedrecordsStandardInfo> selectMdedrecordsStandardInfoList(MdedrecordsStandardInfo mdedrecordsStandardInfo) {
        return mdedrecordsStandardInfoMapper.selectMdedrecordsStandardInfoList(mdedrecordsStandardInfo);
    }

    /**
     * 新增病案首页STANDARD信息
     *
     * @param mdedrecordsStandardInfo 病案首页STANDARD信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsStandardInfo(MdedrecordsStandardInfo mdedrecordsStandardInfo) {
        return mdedrecordsStandardInfoMapper.insertMdedrecordsStandardInfo(mdedrecordsStandardInfo);
    }

    /**
     * 修改病案首页STANDARD信息
     *
     * @param mdedrecordsStandardInfo 病案首页STANDARD信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsStandardInfo(MdedrecordsStandardInfo mdedrecordsStandardInfo) {
        return mdedrecordsStandardInfoMapper.updateMdedrecordsStandardInfo(mdedrecordsStandardInfo);
    }

    /**
     * 批量删除病案首页STANDARD信息
     *
     * @param mdedrecordsStandardInfoIds 需要删除的病案首页STANDARD信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsStandardInfoByMdedrecordsStandardInfoIds(String mdedrecordsStandardInfoIds) {
        return mdedrecordsStandardInfoMapper.deleteMdedrecordsStandardInfoByMdedrecordsStandardInfoIds(Convert.toStrArray(mdedrecordsStandardInfoIds));
    }

    /**
     * 删除病案首页STANDARD信息信息
     *
     * @param mdedrecordsStandardInfoId 病案首页STANDARD信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsStandardInfoByMdedrecordsStandardInfoId(Long mdedrecordsStandardInfoId) {
        return mdedrecordsStandardInfoMapper.deleteMdedrecordsStandardInfoByMdedrecordsStandardInfoId(mdedrecordsStandardInfoId);
    }
}
