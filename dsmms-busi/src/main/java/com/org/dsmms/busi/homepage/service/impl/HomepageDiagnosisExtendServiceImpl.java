package com.org.dsmms.busi.homepage.service.impl;

import java.util.List;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.vo.SettlementListDetailVo;
import com.org.dsmms.busi.homepage.vo.audit.problem.VerifAuditMedicalDetailBasicsVo;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.homepage.mapper.HomepageDiagnosisExtendMapper;
import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtend;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisExtendService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页诊断信息扩展Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class HomepageDiagnosisExtendServiceImpl implements IHomepageDiagnosisExtendService {
    @Autowired
    private HomepageDiagnosisExtendMapper homepageDiagnosisExtendMapper;

    /**
     * 查询病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtendId 病案首页诊断信息扩展主键
     * @return 病案首页诊断信息扩展
     */
    @Override
    public HomepageDiagnosisExtend selectHomepageDiagnosisExtendByHomepageDiagnosisExtendId(Long homepageDiagnosisExtendId) {
        return homepageDiagnosisExtendMapper.selectHomepageDiagnosisExtendByHomepageDiagnosisExtendId(homepageDiagnosisExtendId);
    }

    /**
     * 查询病案首页诊断信息扩展列表
     *
     * @param homepageDiagnosisExtend 病案首页诊断信息扩展
     * @return 病案首页诊断信息扩展
     */
    @Override
    public List<HomepageDiagnosisExtend> selectHomepageDiagnosisExtendList(HomepageDiagnosisExtend homepageDiagnosisExtend) {
        return homepageDiagnosisExtendMapper.selectHomepageDiagnosisExtendList(homepageDiagnosisExtend);
    }

    /**
     * 新增病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtend 病案首页诊断信息扩展
     * @return 结果
     */
    @Override
    public int insertHomepageDiagnosisExtend(HomepageDiagnosisExtend homepageDiagnosisExtend) {
        return homepageDiagnosisExtendMapper.insertHomepageDiagnosisExtend(homepageDiagnosisExtend);
    }

    /**
     * 修改病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtend 病案首页诊断信息扩展
     * @return 结果
     */
    @Override
    public int updateHomepageDiagnosisExtend(HomepageDiagnosisExtend homepageDiagnosisExtend) {
        return homepageDiagnosisExtendMapper.updateHomepageDiagnosisExtend(homepageDiagnosisExtend);
    }

    /**
     * 批量删除病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtendIds 需要删除的病案首页诊断信息扩展主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisExtendByHomepageDiagnosisExtendIds(String homepageDiagnosisExtendIds) {
        return homepageDiagnosisExtendMapper.deleteHomepageDiagnosisExtendByHomepageDiagnosisExtendIds(Convert.toStrArray(homepageDiagnosisExtendIds));
    }

    /**
     * 删除病案首页诊断信息扩展信息
     *
     * @param homepageDiagnosisExtendId 病案首页诊断信息扩展主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisExtendByHomepageDiagnosisExtendId(Long homepageDiagnosisExtendId) {
        return homepageDiagnosisExtendMapper.deleteHomepageDiagnosisExtendByHomepageDiagnosisExtendId(homepageDiagnosisExtendId);
    }

    @Override
    public List<HomepageDiagnosisExtend> selectHomepageDiagnosisExtendListByHomePageIdANDAdmissionNo(String admissionNo) {
        List<HomepageDiagnosisExtend> homepageDiagnosisExtends = homepageDiagnosisExtendMapper.selectHomepageDiagnosisExtendByHomePageIdANDAdmissionNo(admissionNo);
        return homepageDiagnosisExtends;
    }

    @Override
    public void deleteHomepageDiagnosisExtendByAdmission(String admissionNo) {
        homepageDiagnosisExtendMapper.deleteHomepageDiagnosisExtendByAdmission(admissionNo);
    }

    @Override
    public void checkHomepageDiagnosisExtend(HomepageDiagnosisExtend homepageDiagnosisExtend) {
        //诊断类别
        String maindiagFlag = homepageDiagnosisExtend.getMaindiagFlag();
        if (!("1".equals(maindiagFlag) || "0".equals(maindiagFlag))) {
            throw new RuntimeException("诊断类别设置错误");
        }
//        String diagnosisType = homepageDiagnosisExtend.getDiagnosisType();
//        if (StringUtils.isEmpty(diagnosisType)) {
//            throw new RuntimeException("诊断类型为空");
//        }
        //诊断名称
        if (StringUtils.isEmpty(homepageDiagnosisExtend.getDiagnosisName())) {
            throw new RuntimeException("诊断名称为空");
        }
        //编码
        if (StringUtils.isEmpty(homepageDiagnosisExtend.getDiagnosisCode())) {
            throw new RuntimeException("诊断编码为空");
        }
        //入院病情
        if (StringUtils.isEmpty(homepageDiagnosisExtend.getAdmCondType())&&StringUtils.isEmpty(homepageDiagnosisExtend.getAdmCondName())) {
            throw new RuntimeException("入院病情为空");
        }
    }

    @Override
    public List<HomePageDiagExtdVo> dealOutPatient(List<HomePageDiagExtdVo> homePageDiagExtdVos, SettlementListDetailVo settlementListDetailVo) {
        for (HomePageDiagExtdVo homePageDiagExtdVo : homePageDiagExtdVos) {
            if (BusiConstants.DIAGNOSIS_TYPE_A10000.equals(homePageDiagExtdVo.getDiagnosisType())) {
                settlementListDetailVo.setDiagnosisCodeXY(homePageDiagExtdVo.getDiagnosisCode());
                settlementListDetailVo.setDiagnosisNameXY(homePageDiagExtdVo.getDiagnosisName());
            } else if (BusiConstants.DIAGNOSIS_TYPE_A11000.equals(homePageDiagExtdVo.getDiagnosisType())) {
                settlementListDetailVo.setDiagnosisCodeZY(homePageDiagExtdVo.getDiagnosisCode());
                settlementListDetailVo.setDiagnosisNameZY(homePageDiagExtdVo.getDiagnosisName());
            }
        }
        homePageDiagExtdVos.removeIf(next -> BusiConstants.DIAGNOSIS_TYPE_A10000.equals(next.getDiagnosisType()) || BusiConstants.DIAGNOSIS_TYPE_A11000.equals(next.getDiagnosisType()));
        return homePageDiagExtdVos;
    }

    @Override
    public List<HomePageDiagExtdVo> dealOutPatientAuditUse(List<HomePageDiagExtdVo> homePageDiagExtdVos, VerifAuditMedicalDetailBasicsVo verifAuditMedicalDetailBasicsVo) {
        for (HomePageDiagExtdVo homePageDiagExtdVo : homePageDiagExtdVos) {
            if (BusiConstants.DIAGNOSIS_TYPE_A10000.equals(homePageDiagExtdVo.getDiagnosisType())) {
                verifAuditMedicalDetailBasicsVo.setDiagnosisCodeXY(homePageDiagExtdVo.getDiagnosisCode());
                verifAuditMedicalDetailBasicsVo.setDiagnosisNameXY(homePageDiagExtdVo.getDiagnosisName());
            } else if (BusiConstants.DIAGNOSIS_TYPE_A11000.equals(homePageDiagExtdVo.getDiagnosisType())) {
                verifAuditMedicalDetailBasicsVo.setDiagnosisCodeZY(homePageDiagExtdVo.getDiagnosisCode());
                verifAuditMedicalDetailBasicsVo.setDiagnosisNameZY(homePageDiagExtdVo.getDiagnosisName());
            }
        }
        homePageDiagExtdVos.removeIf(next -> BusiConstants.DIAGNOSIS_TYPE_A10000.equals(next.getDiagnosisType()) || BusiConstants.DIAGNOSIS_TYPE_A11000.equals(next.getDiagnosisType()));
        return homePageDiagExtdVos;
    }

    @Override
    public void dealMainDiagCount(List<HomePageDiagExtdVo> diags, MedicalHomePage medicalHomePage) {
        if (StringUtils.isNotEmpty(diags)) {
            int mainDiagCount = 0;
            for (HomePageDiagExtdVo diag : diags) {
                if ("1".equals(diag.getMaindiagFlag())) {
                    medicalHomePage.setDischargeDiseaseId(diag.getDiagnosisCode());
                    medicalHomePage.setDischargeDiseaseName(diag.getDiagnosisName());
                    mainDiagCount++;
                }
            }
            if (mainDiagCount > 1) {
                throw new RuntimeException("主要诊断不可存在多个，请检查");
            }
        }
    }
}
