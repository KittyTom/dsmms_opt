package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsJsonInfoMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsJsonInfo;
import com.org.dsmms.busi.settl.service.IMdedrecordsJsonInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页JSON信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsJsonInfoServiceImpl implements IMdedrecordsJsonInfoService {
    @Autowired
    private MdedrecordsJsonInfoMapper mdedrecordsJsonInfoMapper;

    /**
     * 查询病案首页JSON信息
     *
     * @param mdedrecordsJsonInfoId 病案首页JSON信息主键
     * @return 病案首页JSON信息
     */
    @Override
    public MdedrecordsJsonInfo selectMdedrecordsJsonInfoByMdedrecordsJsonInfoId(Long mdedrecordsJsonInfoId) {
        return mdedrecordsJsonInfoMapper.selectMdedrecordsJsonInfoByMdedrecordsJsonInfoId(mdedrecordsJsonInfoId);
    }

    /**
     * 查询病案首页JSON信息列表
     *
     * @param mdedrecordsJsonInfo 病案首页JSON信息
     * @return 病案首页JSON信息
     */
    @Override
    public List<MdedrecordsJsonInfo> selectMdedrecordsJsonInfoList(MdedrecordsJsonInfo mdedrecordsJsonInfo) {
        return mdedrecordsJsonInfoMapper.selectMdedrecordsJsonInfoList(mdedrecordsJsonInfo);
    }

    /**
     * 新增病案首页JSON信息
     *
     * @param mdedrecordsJsonInfo 病案首页JSON信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsJsonInfo(MdedrecordsJsonInfo mdedrecordsJsonInfo) {
        return mdedrecordsJsonInfoMapper.insertMdedrecordsJsonInfo(mdedrecordsJsonInfo);
    }

    /**
     * 修改病案首页JSON信息
     *
     * @param mdedrecordsJsonInfo 病案首页JSON信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsJsonInfo(MdedrecordsJsonInfo mdedrecordsJsonInfo) {
        return mdedrecordsJsonInfoMapper.updateMdedrecordsJsonInfo(mdedrecordsJsonInfo);
    }

    /**
     * 批量删除病案首页JSON信息
     *
     * @param mdedrecordsJsonInfoIds 需要删除的病案首页JSON信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsJsonInfoByMdedrecordsJsonInfoIds(String mdedrecordsJsonInfoIds) {
        return mdedrecordsJsonInfoMapper.deleteMdedrecordsJsonInfoByMdedrecordsJsonInfoIds(Convert.toStrArray(mdedrecordsJsonInfoIds));
    }

    /**
     * 删除病案首页JSON信息信息
     *
     * @param mdedrecordsJsonInfoId 病案首页JSON信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsJsonInfoByMdedrecordsJsonInfoId(Long mdedrecordsJsonInfoId) {
        return mdedrecordsJsonInfoMapper.deleteMdedrecordsJsonInfoByMdedrecordsJsonInfoId(mdedrecordsJsonInfoId);
    }
}
