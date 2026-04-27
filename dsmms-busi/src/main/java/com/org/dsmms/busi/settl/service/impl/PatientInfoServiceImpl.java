package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.busi.attr.domain.AttrValue;
import com.org.dsmms.busi.attr.service.IAttrValueService;
import com.org.dsmms.busi.common.domain.InsuranceTypeDict;
import com.org.dsmms.busi.common.service.IInsuranceTypeDictService;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.PatientInfoMapper;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.service.IPatientInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 患者基本信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class PatientInfoServiceImpl implements IPatientInfoService {
    @Autowired
    private PatientInfoMapper patientInfoMapper;
    @Autowired
    private IInsuranceTypeDictService insuranceTypeDictService;
    @Autowired
    private IAttrValueService attrValueService;

    /**
     * 查询患者基本信息
     *
     * @param patientInfoId 患者基本信息主键
     * @return 患者基本信息
     */
    @Override
    public PatientInfo selectPatientInfoByPatientInfoId(Long patientInfoId) {
        return patientInfoMapper.selectPatientInfoByPatientInfoId(patientInfoId);
    }

    /**
     * 查询患者基本信息列表
     *
     * @param patientInfo 患者基本信息
     * @return 患者基本信息
     */
    @Override
    public List<PatientInfo> selectPatientInfoList(PatientInfo patientInfo) {
        return patientInfoMapper.selectPatientInfoList(patientInfo);
    }

    /**
     * 新增患者基本信息
     *
     * @param patientInfo 患者基本信息
     * @return 结果
     */
    @Override
    public int insertPatientInfo(PatientInfo patientInfo) {
        patientInfo.setCreateTime(DateUtils.getNowDate());
        return patientInfoMapper.insertPatientInfo(patientInfo);
    }

    /**
     * 修改患者基本信息
     *
     * @param patientInfo 患者基本信息
     * @return 结果
     */
    @Override
    public int updatePatientInfo(PatientInfo patientInfo) {
        patientInfo.setUpdateTime(DateUtils.getNowDate());
        return patientInfoMapper.updatePatientInfo(patientInfo);
    }

    /**
     * 批量删除患者基本信息
     *
     * @param patientInfoIds 需要删除的患者基本信息主键
     * @return 结果
     */
    @Override
    public int deletePatientInfoByPatientInfoIds(String patientInfoIds) {
        return patientInfoMapper.deletePatientInfoByPatientInfoIds(Convert.toStrArray(patientInfoIds));
    }

    /**
     * 删除患者基本信息信息
     *
     * @param patientInfoId 患者基本信息主键
     * @return 结果
     */
    @Override
    public int deletePatientInfoByPatientInfoId(Long patientInfoId) {
        return patientInfoMapper.deletePatientInfoByPatientInfoId(patientInfoId);
    }

    @Override
    public void checkPathentInfo(PatientInfo patientInfo) {
        //医保类型
        InsuranceTypeDict insuranceTypeDict = new InsuranceTypeDict();
        insuranceTypeDict.setInsuranceTypeName(patientInfo.getInsuranceType());
        List<InsuranceTypeDict> insuranceTypeDicts = insuranceTypeDictService.selectInsuranceTypeDictList(insuranceTypeDict);
        patientInfo.setInsuranceType(insuranceTypeDicts.get(0).getInsuranceTypeCode());
        //添加患者证件类别
        List<AttrValue> idType = attrValueService.selectAttrValuesByAttrId(20220124l);
        patientInfo.setCertificateType(attrValueService.findAttrValue(idType, patientInfo.getCertificateType()));
        //添加关系
        List<AttrValue> relation = attrValueService.selectAttrValuesByAttrId(20220117l);
        patientInfo.setContactPersonRel1(attrValueService.findAttrValue(relation, patientInfo.getContactPersonRel1()));
        //医保结算等级
        List<AttrValue> healInsurSettleLevel = attrValueService.selectAttrValuesByAttrId(20220122l);
        patientInfo.setHiSetlLv(attrValueService.findAttrValue(healInsurSettleLevel, patientInfo.getHiSetlLv()));
        //医保支付方式
        List<AttrValue> healPayMethod = attrValueService.selectAttrValuesByAttrId(201010107l);
        patientInfo.setHiPaymtd(attrValueService.findAttrValue(healPayMethod, patientInfo.getHiPaymtd()));

//        //出生时间
//        if (StringUtils.isEmpty(String.valueOf(patientInfo.getDateOfBirth()))) {
//            throw new RuntimeException("出生日期为空或者不为日期类型");
//        }
//        if (StringUtils.isEmpty(String.valueOf(patientInfo.getAge()))) {
//            throw new RuntimeException("年龄为空或不为数字类型");
//        }
//        if (StringUtils.isEmpty(String.valueOf(patientInfo.getInsuranceType()))) {
//            throw new RuntimeException("医保类型为空");
//        }
    }

    @Override
    public void updatePatientInfoByPatientId(PatientInfo patientInfo) {
        patientInfoMapper.updatePatientInfoByPatientId(patientInfo);
    }

    @Override
    public void updatePatientInfoStatus(Long patientInfoId, int statusCd) {
        patientInfoMapper.updatePatientInfoStatus(patientInfoId,statusCd);
    }

    @Override
    public void deletePatientInfoByPatientId(String patientId) {
        patientInfoMapper.deletePatientInfoByPatientId(patientId);
    }
}
