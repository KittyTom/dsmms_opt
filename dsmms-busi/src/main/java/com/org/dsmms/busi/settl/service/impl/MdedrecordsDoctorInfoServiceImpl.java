package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsDoctorInfoMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsDoctorInfo;
import com.org.dsmms.busi.settl.service.IMdedrecordsDoctorInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页医生信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsDoctorInfoServiceImpl implements IMdedrecordsDoctorInfoService {
    @Autowired
    private MdedrecordsDoctorInfoMapper mdedrecordsDoctorInfoMapper;

    /**
     * 查询病案首页医生信息
     *
     * @param mdedrecordsDoctorInfoId 病案首页医生信息主键
     * @return 病案首页医生信息
     */
    @Override
    public MdedrecordsDoctorInfo selectMdedrecordsDoctorInfoByMdedrecordsDoctorInfoId(Long mdedrecordsDoctorInfoId) {
        return mdedrecordsDoctorInfoMapper.selectMdedrecordsDoctorInfoByMdedrecordsDoctorInfoId(mdedrecordsDoctorInfoId);
    }

    /**
     * 查询病案首页医生信息列表
     *
     * @param mdedrecordsDoctorInfo 病案首页医生信息
     * @return 病案首页医生信息
     */
    @Override
    public List<MdedrecordsDoctorInfo> selectMdedrecordsDoctorInfoList(MdedrecordsDoctorInfo mdedrecordsDoctorInfo) {
        return mdedrecordsDoctorInfoMapper.selectMdedrecordsDoctorInfoList(mdedrecordsDoctorInfo);
    }

    /**
     * 新增病案首页医生信息
     *
     * @param mdedrecordsDoctorInfo 病案首页医生信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsDoctorInfo(MdedrecordsDoctorInfo mdedrecordsDoctorInfo) {
        return mdedrecordsDoctorInfoMapper.insertMdedrecordsDoctorInfo(mdedrecordsDoctorInfo);
    }

    /**
     * 修改病案首页医生信息
     *
     * @param mdedrecordsDoctorInfo 病案首页医生信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsDoctorInfo(MdedrecordsDoctorInfo mdedrecordsDoctorInfo) {
        return mdedrecordsDoctorInfoMapper.updateMdedrecordsDoctorInfo(mdedrecordsDoctorInfo);
    }

    /**
     * 批量删除病案首页医生信息
     *
     * @param mdedrecordsDoctorInfoIds 需要删除的病案首页医生信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsDoctorInfoByMdedrecordsDoctorInfoIds(String mdedrecordsDoctorInfoIds) {
        return mdedrecordsDoctorInfoMapper.deleteMdedrecordsDoctorInfoByMdedrecordsDoctorInfoIds(Convert.toStrArray(mdedrecordsDoctorInfoIds));
    }

    /**
     * 删除病案首页医生信息信息
     *
     * @param mdedrecordsDoctorInfoId 病案首页医生信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsDoctorInfoByMdedrecordsDoctorInfoId(Long mdedrecordsDoctorInfoId) {
        return mdedrecordsDoctorInfoMapper.deleteMdedrecordsDoctorInfoByMdedrecordsDoctorInfoId(mdedrecordsDoctorInfoId);
    }
}
