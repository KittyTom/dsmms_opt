package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MdedrecordsBabyInfo;
import com.org.dsmms.busi.homepage.mapper.MdedrecordsBabyInfoMapper;
import com.org.dsmms.busi.homepage.service.IMdedrecordsBabyInfoService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页新生儿信息Service业务层处理
 *
 * @author Captain
 * @date 2023-01-05
 */
@Service
public class MdedrecordsBabyInfoServiceImpl implements IMdedrecordsBabyInfoService {
    @Autowired
    private MdedrecordsBabyInfoMapper mdedrecordsBabyInfoMapper;

    /**
     * 查询病案首页新生儿信息
     *
     * @param mdedrecordsBabyInfoId 病案首页新生儿信息主键
     * @return 病案首页新生儿信息
     */
    @Override
    public MdedrecordsBabyInfo selectMdedrecordsBabyInfoByMdedrecordsBabyInfoId(Long mdedrecordsBabyInfoId) {
        return mdedrecordsBabyInfoMapper.selectMdedrecordsBabyInfoByMdedrecordsBabyInfoId(mdedrecordsBabyInfoId);
    }

    /**
     * 查询病案首页新生儿信息列表
     *
     * @param mdedrecordsBabyInfo 病案首页新生儿信息
     * @return 病案首页新生儿信息
     */
    @Override
    public List<MdedrecordsBabyInfo> selectMdedrecordsBabyInfoList(MdedrecordsBabyInfo mdedrecordsBabyInfo) {
        return mdedrecordsBabyInfoMapper.selectMdedrecordsBabyInfoList(mdedrecordsBabyInfo);
    }

    /**
     * 新增病案首页新生儿信息
     *
     * @param mdedrecordsBabyInfo 病案首页新生儿信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsBabyInfo(MdedrecordsBabyInfo mdedrecordsBabyInfo) {
        return mdedrecordsBabyInfoMapper.insertMdedrecordsBabyInfo(mdedrecordsBabyInfo);
    }

    /**
     * 修改病案首页新生儿信息
     *
     * @param mdedrecordsBabyInfo 病案首页新生儿信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsBabyInfo(MdedrecordsBabyInfo mdedrecordsBabyInfo) {
        return mdedrecordsBabyInfoMapper.updateMdedrecordsBabyInfo(mdedrecordsBabyInfo);
    }

    /**
     * 批量删除病案首页新生儿信息
     *
     * @param mdedrecordsBabyInfoIds 需要删除的病案首页新生儿信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsBabyInfoByMdedrecordsBabyInfoIds(String mdedrecordsBabyInfoIds) {
        return mdedrecordsBabyInfoMapper.deleteMdedrecordsBabyInfoByMdedrecordsBabyInfoIds(Convert.toStrArray(mdedrecordsBabyInfoIds));
    }

    /**
     * 删除病案首页新生儿信息信息
     *
     * @param mdedrecordsBabyInfoId 病案首页新生儿信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsBabyInfoByMdedrecordsBabyInfoId(Long mdedrecordsBabyInfoId) {
        return mdedrecordsBabyInfoMapper.deleteMdedrecordsBabyInfoByMdedrecordsBabyInfoId(mdedrecordsBabyInfoId);
    }

    @Override
    public void updateMdedrecordsBabyInfoByAdmission(MdedrecordsBabyInfo mdedrecordsBabyInfo) {
        mdedrecordsBabyInfoMapper.updateMdedrecordsBabyInfoByAdmission(mdedrecordsBabyInfo);
    }

    @Override
    public void deleteMdedrecordsBabyInfoByAdmissionNo(String admissionNo) {
        mdedrecordsBabyInfoMapper.deleteMdedrecordsBabyInfoByAdmissionNo(admissionNo);
    }
}
