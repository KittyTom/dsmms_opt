package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MdedrecordsDischarge;
import com.org.dsmms.busi.homepage.mapper.MdedrecordsDischargeMapper;
import com.org.dsmms.busi.homepage.service.IMdedrecordsDischargeService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页离院信息Service业务层处理
 *
 * @author Captain
 * @date 2023-01-05
 */
@Service
public class MdedrecordsDischargeServiceImpl implements IMdedrecordsDischargeService {
    @Autowired
    private MdedrecordsDischargeMapper mdedrecordsDischargeMapper;

    /**
     * 查询病案首页离院信息
     *
     * @param mdedrecordsDischargeId 病案首页离院信息主键
     * @return 病案首页离院信息
     */
    @Override
    public MdedrecordsDischarge selectMdedrecordsDischargeByMdedrecordsDischargeId(Long mdedrecordsDischargeId) {
        return mdedrecordsDischargeMapper.selectMdedrecordsDischargeByMdedrecordsDischargeId(mdedrecordsDischargeId);
    }

    /**
     * 查询病案首页离院信息列表
     *
     * @param mdedrecordsDischarge 病案首页离院信息
     * @return 病案首页离院信息
     */
    @Override
    public List<MdedrecordsDischarge> selectMdedrecordsDischargeList(MdedrecordsDischarge mdedrecordsDischarge) {
        return mdedrecordsDischargeMapper.selectMdedrecordsDischargeList(mdedrecordsDischarge);
    }

    /**
     * 新增病案首页离院信息
     *
     * @param mdedrecordsDischarge 病案首页离院信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsDischarge(MdedrecordsDischarge mdedrecordsDischarge) {
        return mdedrecordsDischargeMapper.insertMdedrecordsDischarge(mdedrecordsDischarge);
    }

    /**
     * 修改病案首页离院信息
     *
     * @param mdedrecordsDischarge 病案首页离院信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsDischarge(MdedrecordsDischarge mdedrecordsDischarge) {
        return mdedrecordsDischargeMapper.updateMdedrecordsDischarge(mdedrecordsDischarge);
    }

    /**
     * 批量删除病案首页离院信息
     *
     * @param mdedrecordsDischargeIds 需要删除的病案首页离院信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsDischargeByMdedrecordsDischargeIds(String mdedrecordsDischargeIds) {
        return mdedrecordsDischargeMapper.deleteMdedrecordsDischargeByMdedrecordsDischargeIds(Convert.toStrArray(mdedrecordsDischargeIds));
    }

    /**
     * 删除病案首页离院信息信息
     *
     * @param mdedrecordsDischargeId 病案首页离院信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsDischargeByMdedrecordsDischargeId(Long mdedrecordsDischargeId) {
        return mdedrecordsDischargeMapper.deleteMdedrecordsDischargeByMdedrecordsDischargeId(mdedrecordsDischargeId);
    }

    @Override
    public void deleteMdedrecordsDischargeByAdmissionNo(String admissionNo) {
        mdedrecordsDischargeMapper.deleteMdedrecordsDischargeByAdmissionNo(admissionNo);
    }
}
