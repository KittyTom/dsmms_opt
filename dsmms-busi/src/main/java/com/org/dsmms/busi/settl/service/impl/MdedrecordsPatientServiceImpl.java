package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsPatientMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsPatient;
import com.org.dsmms.busi.settl.service.IMdedrecordsPatientService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页病人信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsPatientServiceImpl implements IMdedrecordsPatientService {
    @Autowired
    private MdedrecordsPatientMapper mdedrecordsPatientMapper;

    /**
     * 查询病案首页病人信息
     *
     * @param mdedrecordsPatientId 病案首页病人信息主键
     * @return 病案首页病人信息
     */
    @Override
    public MdedrecordsPatient selectMdedrecordsPatientByMdedrecordsPatientId(Long mdedrecordsPatientId) {
        return mdedrecordsPatientMapper.selectMdedrecordsPatientByMdedrecordsPatientId(mdedrecordsPatientId);
    }

    /**
     * 查询病案首页病人信息列表
     *
     * @param mdedrecordsPatient 病案首页病人信息
     * @return 病案首页病人信息
     */
    @Override
    public List<MdedrecordsPatient> selectMdedrecordsPatientList(MdedrecordsPatient mdedrecordsPatient) {
        return mdedrecordsPatientMapper.selectMdedrecordsPatientList(mdedrecordsPatient);
    }

    /**
     * 新增病案首页病人信息
     *
     * @param mdedrecordsPatient 病案首页病人信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsPatient(MdedrecordsPatient mdedrecordsPatient) {
        return mdedrecordsPatientMapper.insertMdedrecordsPatient(mdedrecordsPatient);
    }

    /**
     * 修改病案首页病人信息
     *
     * @param mdedrecordsPatient 病案首页病人信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsPatient(MdedrecordsPatient mdedrecordsPatient) {
        return mdedrecordsPatientMapper.updateMdedrecordsPatient(mdedrecordsPatient);
    }

    /**
     * 批量删除病案首页病人信息
     *
     * @param mdedrecordsPatientIds 需要删除的病案首页病人信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsPatientByMdedrecordsPatientIds(String mdedrecordsPatientIds) {
        return mdedrecordsPatientMapper.deleteMdedrecordsPatientByMdedrecordsPatientIds(Convert.toStrArray(mdedrecordsPatientIds));
    }

    /**
     * 删除病案首页病人信息信息
     *
     * @param mdedrecordsPatientId 病案首页病人信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsPatientByMdedrecordsPatientId(Long mdedrecordsPatientId) {
        return mdedrecordsPatientMapper.deleteMdedrecordsPatientByMdedrecordsPatientId(mdedrecordsPatientId);
    }
}
