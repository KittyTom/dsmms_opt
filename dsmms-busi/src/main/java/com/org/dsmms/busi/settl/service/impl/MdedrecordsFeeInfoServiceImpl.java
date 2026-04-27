package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsFeeInfoMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsFeeInfo;
import com.org.dsmms.busi.settl.service.IMdedrecordsFeeInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页费用信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsFeeInfoServiceImpl implements IMdedrecordsFeeInfoService {
    @Autowired
    private MdedrecordsFeeInfoMapper mdedrecordsFeeInfoMapper;

    /**
     * 查询病案首页费用信息
     *
     * @param mdedrecordsFeeInfoId 病案首页费用信息主键
     * @return 病案首页费用信息
     */
    @Override
    public MdedrecordsFeeInfo selectMdedrecordsFeeInfoByMdedrecordsFeeInfoId(Long mdedrecordsFeeInfoId) {
        return mdedrecordsFeeInfoMapper.selectMdedrecordsFeeInfoByMdedrecordsFeeInfoId(mdedrecordsFeeInfoId);
    }

    /**
     * 查询病案首页费用信息列表
     *
     * @param mdedrecordsFeeInfo 病案首页费用信息
     * @return 病案首页费用信息
     */
    @Override
    public List<MdedrecordsFeeInfo> selectMdedrecordsFeeInfoList(MdedrecordsFeeInfo mdedrecordsFeeInfo) {
        return mdedrecordsFeeInfoMapper.selectMdedrecordsFeeInfoList(mdedrecordsFeeInfo);
    }

    /**
     * 新增病案首页费用信息
     *
     * @param mdedrecordsFeeInfo 病案首页费用信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsFeeInfo(MdedrecordsFeeInfo mdedrecordsFeeInfo) {
        return mdedrecordsFeeInfoMapper.insertMdedrecordsFeeInfo(mdedrecordsFeeInfo);
    }

    /**
     * 修改病案首页费用信息
     *
     * @param mdedrecordsFeeInfo 病案首页费用信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsFeeInfo(MdedrecordsFeeInfo mdedrecordsFeeInfo) {
        return mdedrecordsFeeInfoMapper.updateMdedrecordsFeeInfo(mdedrecordsFeeInfo);
    }

    /**
     * 批量删除病案首页费用信息
     *
     * @param mdedrecordsFeeInfoIds 需要删除的病案首页费用信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsFeeInfoByMdedrecordsFeeInfoIds(String mdedrecordsFeeInfoIds) {
        return mdedrecordsFeeInfoMapper.deleteMdedrecordsFeeInfoByMdedrecordsFeeInfoIds(Convert.toStrArray(mdedrecordsFeeInfoIds));
    }

    /**
     * 删除病案首页费用信息信息
     *
     * @param mdedrecordsFeeInfoId 病案首页费用信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsFeeInfoByMdedrecordsFeeInfoId(Long mdedrecordsFeeInfoId) {
        return mdedrecordsFeeInfoMapper.deleteMdedrecordsFeeInfoByMdedrecordsFeeInfoId(mdedrecordsFeeInfoId);
    }
}
