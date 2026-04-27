package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsInfoMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsInfo;
import com.org.dsmms.busi.settl.service.IMdedrecordsInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页基本信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsInfoServiceImpl implements IMdedrecordsInfoService {
    @Autowired
    private MdedrecordsInfoMapper mdedrecordsInfoMapper;

    /**
     * 查询病案首页基本信息
     *
     * @param mdedrecordsInfoId 病案首页基本信息主键
     * @return 病案首页基本信息
     */
    @Override
    public MdedrecordsInfo selectMdedrecordsInfoByMdedrecordsInfoId(Long mdedrecordsInfoId) {
        return mdedrecordsInfoMapper.selectMdedrecordsInfoByMdedrecordsInfoId(mdedrecordsInfoId);
    }

    /**
     * 查询病案首页基本信息列表
     *
     * @param mdedrecordsInfo 病案首页基本信息
     * @return 病案首页基本信息
     */
    @Override
    public List<MdedrecordsInfo> selectMdedrecordsInfoList(MdedrecordsInfo mdedrecordsInfo) {
        return mdedrecordsInfoMapper.selectMdedrecordsInfoList(mdedrecordsInfo);
    }

    /**
     * 新增病案首页基本信息
     *
     * @param mdedrecordsInfo 病案首页基本信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsInfo(MdedrecordsInfo mdedrecordsInfo) {
        return mdedrecordsInfoMapper.insertMdedrecordsInfo(mdedrecordsInfo);
    }

    /**
     * 修改病案首页基本信息
     *
     * @param mdedrecordsInfo 病案首页基本信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsInfo(MdedrecordsInfo mdedrecordsInfo) {
        return mdedrecordsInfoMapper.updateMdedrecordsInfo(mdedrecordsInfo);
    }

    /**
     * 批量删除病案首页基本信息
     *
     * @param mdedrecordsInfoIds 需要删除的病案首页基本信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsInfoByMdedrecordsInfoIds(String mdedrecordsInfoIds) {
        return mdedrecordsInfoMapper.deleteMdedrecordsInfoByMdedrecordsInfoIds(Convert.toStrArray(mdedrecordsInfoIds));
    }

    /**
     * 删除病案首页基本信息信息
     *
     * @param mdedrecordsInfoId 病案首页基本信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsInfoByMdedrecordsInfoId(Long mdedrecordsInfoId) {
        return mdedrecordsInfoMapper.deleteMdedrecordsInfoByMdedrecordsInfoId(mdedrecordsInfoId);
    }
}
