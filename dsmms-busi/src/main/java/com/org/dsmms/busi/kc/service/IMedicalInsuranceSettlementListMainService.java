package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.MedicalInsuranceSettlementListMain;

import java.util.List;

/**
 * n041主Service接口
 *
 * @author Captain
 * @date 2023-12-03
 */
public interface IMedicalInsuranceSettlementListMainService {
    /**
     * 查询n041主
     *
     * @param mislId n041主主键
     * @return n041主
     */
    public MedicalInsuranceSettlementListMain selectMedicalInsuranceSettlementListMainByMislId(Long mislId);

    /**
     * 查询n041主列表
     *
     * @param medicalInsuranceSettlementListMain n041主
     * @return n041主集合
     */
    public List<MedicalInsuranceSettlementListMain> selectMedicalInsuranceSettlementListMainList(MedicalInsuranceSettlementListMain medicalInsuranceSettlementListMain);

    /**
     * 新增n041主
     *
     * @param medicalInsuranceSettlementListMain n041主
     * @return 结果
     */
    public int insertMedicalInsuranceSettlementListMain(MedicalInsuranceSettlementListMain medicalInsuranceSettlementListMain);

    /**
     * 修改n041主
     *
     * @param medicalInsuranceSettlementListMain n041主
     * @return 结果
     */
    public int updateMedicalInsuranceSettlementListMain(MedicalInsuranceSettlementListMain medicalInsuranceSettlementListMain);

    /**
     * 批量删除n041主
     *
     * @param mislIds 需要删除的n041主主键集合
     * @return 结果
     */
    public int deleteMedicalInsuranceSettlementListMainByMislIds(String mislIds);

    /**
     * 删除n041主信息
     *
     * @param mislId n041主主键
     * @return 结果
     */
    public int deleteMedicalInsuranceSettlementListMainByMislId(Long mislId);
}
