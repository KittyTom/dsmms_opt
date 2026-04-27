package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MdedrecordsBrainInjury;
import com.org.dsmms.busi.homepage.mapper.MdedrecordsBrainInjuryMapper;
import com.org.dsmms.busi.homepage.service.IMdedrecordsBrainInjuryService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页颅脑损伤患者昏迷时间Service业务层处理
 *
 * @author Captain
 * @date 2023-01-05
 */
@Service
public class MdedrecordsBrainInjuryServiceImpl implements IMdedrecordsBrainInjuryService {
    @Autowired
    private MdedrecordsBrainInjuryMapper mdedrecordsBrainInjuryMapper;

    /**
     * 查询病案首页颅脑损伤患者昏迷时间
     *
     * @param mdedrecordsBrainInjuryId 病案首页颅脑损伤患者昏迷时间主键
     * @return 病案首页颅脑损伤患者昏迷时间
     */
    @Override
    public MdedrecordsBrainInjury selectMdedrecordsBrainInjuryByMdedrecordsBrainInjuryId(Long mdedrecordsBrainInjuryId) {
        return mdedrecordsBrainInjuryMapper.selectMdedrecordsBrainInjuryByMdedrecordsBrainInjuryId(mdedrecordsBrainInjuryId);
    }

    /**
     * 查询病案首页颅脑损伤患者昏迷时间列表
     *
     * @param mdedrecordsBrainInjury 病案首页颅脑损伤患者昏迷时间
     * @return 病案首页颅脑损伤患者昏迷时间
     */
    @Override
    public List<MdedrecordsBrainInjury> selectMdedrecordsBrainInjuryList(MdedrecordsBrainInjury mdedrecordsBrainInjury) {
        return mdedrecordsBrainInjuryMapper.selectMdedrecordsBrainInjuryList(mdedrecordsBrainInjury);
    }

    /**
     * 新增病案首页颅脑损伤患者昏迷时间
     *
     * @param mdedrecordsBrainInjury 病案首页颅脑损伤患者昏迷时间
     * @return 结果
     */
    @Override
    public int insertMdedrecordsBrainInjury(MdedrecordsBrainInjury mdedrecordsBrainInjury) {
        return mdedrecordsBrainInjuryMapper.insertMdedrecordsBrainInjury(mdedrecordsBrainInjury);
    }

    /**
     * 修改病案首页颅脑损伤患者昏迷时间
     *
     * @param mdedrecordsBrainInjury 病案首页颅脑损伤患者昏迷时间
     * @return 结果
     */
    @Override
    public int updateMdedrecordsBrainInjury(MdedrecordsBrainInjury mdedrecordsBrainInjury) {
        return mdedrecordsBrainInjuryMapper.updateMdedrecordsBrainInjury(mdedrecordsBrainInjury);
    }

    /**
     * 批量删除病案首页颅脑损伤患者昏迷时间
     *
     * @param mdedrecordsBrainInjuryIds 需要删除的病案首页颅脑损伤患者昏迷时间主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsBrainInjuryByMdedrecordsBrainInjuryIds(String mdedrecordsBrainInjuryIds) {
        return mdedrecordsBrainInjuryMapper.deleteMdedrecordsBrainInjuryByMdedrecordsBrainInjuryIds(Convert.toStrArray(mdedrecordsBrainInjuryIds));
    }

    /**
     * 删除病案首页颅脑损伤患者昏迷时间信息
     *
     * @param mdedrecordsBrainInjuryId 病案首页颅脑损伤患者昏迷时间主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsBrainInjuryByMdedrecordsBrainInjuryId(Long mdedrecordsBrainInjuryId) {
        return mdedrecordsBrainInjuryMapper.deleteMdedrecordsBrainInjuryByMdedrecordsBrainInjuryId(mdedrecordsBrainInjuryId);
    }

    @Override
    public void deleteMdedrecordsBrainInjuryByAdmissionNo(String admissionNo) {
        mdedrecordsBrainInjuryMapper.deleteMdedrecordsBrainInjuryByAdmissionNo(admissionNo);
    }
}
