package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.MedicalInsuranceSettlementListMain;
import com.org.dsmms.busi.kc.mapper.MedicalInsuranceSettlementListMainMapper;
import com.org.dsmms.busi.kc.service.IMedicalInsuranceSettlementListMainService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * n041主Service业务层处理
 *
 * @author Captain
 * @date 2023-12-03
 */
@Service
public class MedicalInsuranceSettlementListMainServiceImpl implements IMedicalInsuranceSettlementListMainService {
    @Autowired
    private MedicalInsuranceSettlementListMainMapper medicalInsuranceSettlementListMainMapper;

    /**
     * 查询n041主
     *
     * @param mislId n041主主键
     * @return n041主
     */
    @Override
    public MedicalInsuranceSettlementListMain selectMedicalInsuranceSettlementListMainByMislId(Long mislId) {
        return medicalInsuranceSettlementListMainMapper.selectMedicalInsuranceSettlementListMainByMislId(mislId);
    }

    /**
     * 查询n041主列表
     *
     * @param medicalInsuranceSettlementListMain n041主
     * @return n041主
     */
    @Override
    public List<MedicalInsuranceSettlementListMain> selectMedicalInsuranceSettlementListMainList(MedicalInsuranceSettlementListMain medicalInsuranceSettlementListMain) {
        return medicalInsuranceSettlementListMainMapper.selectMedicalInsuranceSettlementListMainList(medicalInsuranceSettlementListMain);
    }

    /**
     * 新增n041主
     *
     * @param medicalInsuranceSettlementListMain n041主
     * @return 结果
     */
    @Override
    public int insertMedicalInsuranceSettlementListMain(MedicalInsuranceSettlementListMain medicalInsuranceSettlementListMain) {
        return medicalInsuranceSettlementListMainMapper.insertMedicalInsuranceSettlementListMain(medicalInsuranceSettlementListMain);
    }

    /**
     * 修改n041主
     *
     * @param medicalInsuranceSettlementListMain n041主
     * @return 结果
     */
    @Override
    public int updateMedicalInsuranceSettlementListMain(MedicalInsuranceSettlementListMain medicalInsuranceSettlementListMain) {
        return medicalInsuranceSettlementListMainMapper.updateMedicalInsuranceSettlementListMain(medicalInsuranceSettlementListMain);
    }

    /**
     * 批量删除n041主
     *
     * @param mislIds 需要删除的n041主主键
     * @return 结果
     */
    @Override
    public int deleteMedicalInsuranceSettlementListMainByMislIds(String mislIds) {
        return medicalInsuranceSettlementListMainMapper.deleteMedicalInsuranceSettlementListMainByMislIds(Convert.toStrArray(mislIds));
    }

    /**
     * 删除n041主信息
     *
     * @param mislId n041主主键
     * @return 结果
     */
    @Override
    public int deleteMedicalInsuranceSettlementListMainByMislId(Long mislId) {
        return medicalInsuranceSettlementListMainMapper.deleteMedicalInsuranceSettlementListMainByMislId(mislId);
    }
}
