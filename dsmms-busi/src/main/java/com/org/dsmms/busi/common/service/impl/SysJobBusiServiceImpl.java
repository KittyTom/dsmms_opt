package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.domain.SysJobBusi;
import com.org.dsmms.busi.common.domain.SysJobBusiHis;
import com.org.dsmms.busi.common.mapper.SysJobBusiHisMapper;
import com.org.dsmms.busi.common.mapper.SysJobBusiMapper;
import com.org.dsmms.busi.common.service.ISysJobBusiService;
import com.org.dsmms.busi.dip.service.IDipDiseaseInfoService;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.service.IVerifAuditRuleMultiService;
import com.org.dsmms.busi.homepage.service.IVerifRuleMultiService;
import com.org.dsmms.busi.trans.service.ITransDataSourceService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 异步调度执行业务数据Service业务层处理
 *
 * @author Captain
 * @date 2023-03-02
 */
@Service
public class SysJobBusiServiceImpl implements ISysJobBusiService {
    @Autowired
    private SysJobBusiMapper sysJobBusiMapper;
    @Autowired
    private SysJobBusiHisMapper sysJobBusiHisMapper;
    @Autowired
    private IVerifRuleMultiService verifRuleMultiService;
    @Autowired
    @Lazy
    private IDipDiseaseInfoService dipDiseaseInfoService;
    @Autowired
    private ITransDataSourceService transDataSourceService;
    @Autowired
    private IVerifAuditRuleMultiService verifAuditRuleMultiService;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    /**
     * 查询异步调度执行业务数据
     *
     * @param sysJobBusiId 异步调度执行业务数据主键
     * @return 异步调度执行业务数据
     */
    @Override
    public SysJobBusi selectSysJobBusiBySysJobBusiId(Long sysJobBusiId) {
        return sysJobBusiMapper.selectSysJobBusiBySysJobBusiId(sysJobBusiId);
    }

    /**
     * 查询异步调度执行业务数据列表
     *
     * @param sysJobBusi 异步调度执行业务数据
     * @return 异步调度执行业务数据
     */
    @Override
    public List<SysJobBusi> selectSysJobBusiList(SysJobBusi sysJobBusi) {
        return sysJobBusiMapper.selectSysJobBusiList(sysJobBusi);
    }

    /**
     * 新增异步调度执行业务数据
     *
     * @param sysJobBusi 异步调度执行业务数据
     * @return 结果
     */
    @Override
    public int insertSysJobBusi(SysJobBusi sysJobBusi) {
        return sysJobBusiMapper.insertSysJobBusi(sysJobBusi);
    }

    /**
     * 修改异步调度执行业务数据
     *
     * @param sysJobBusi 异步调度执行业务数据
     * @return 结果
     */
    @Override
    public int updateSysJobBusi(SysJobBusi sysJobBusi) {
        return sysJobBusiMapper.updateSysJobBusi(sysJobBusi);
    }

    /**
     * 批量删除异步调度执行业务数据
     *
     * @param sysJobBusiIds 需要删除的异步调度执行业务数据主键
     * @return 结果
     */
    @Override
    public int deleteSysJobBusiBySysJobBusiIds(String sysJobBusiIds) {
        return sysJobBusiMapper.deleteSysJobBusiBySysJobBusiIds(Convert.toStrArray(sysJobBusiIds));
    }

    @Override
    public int dealJobBusiForTrans(String admissionNo, Long medicalHomepageId) {
        if (medicalHomepageId == null) {
            MedicalHomePage qry = new MedicalHomePage();
            qry.setAdmissionNo(admissionNo);
            List<MedicalHomePage> medicalHomePages = medicalHomePageService.selectMedicalHomePageList(qry);
            if (!ListUtil.isListEmpty(medicalHomePages)) {
                MedicalHomePage homePage = medicalHomePages.get(0);
                medicalHomepageId = homePage.getMedicalHomePageId();
            } else {
                return 0;
            }
        }
        String dataKey = admissionNo + "_" + medicalHomepageId;
        SysJobBusi qryBusi = new SysJobBusi();
        qryBusi.setDataKey(dataKey);
        qryBusi.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
        List<SysJobBusi> sysJobBusis = sysJobBusiMapper.selectSysJobBusiList(qryBusi);
        if (ListUtil.isListEmpty(sysJobBusis)) {
            SysJobBusi busi = new SysJobBusi();
            busi.setBusiStatus(BusiConstants.BUSI_STATUS_PRE_READY);
            busi.setStatusCd(3000);
            busi.setStatusDate(new Date());
            busi.setDataKey(dataKey);
            busi.setCreateDate(new Date());
            busi.setUpdateDate(new Date());
            busi.setBusiCode(BusiConstants.BUSI_CODE_TRANS_INTER_DATA);
            sysJobBusiMapper.insertSysJobBusi(busi);
        } else {
            SysJobBusi sysJobBusi = sysJobBusis.get(0);
            Integer statusCd = sysJobBusi.getStatusCd();
            statusCd = statusCd - 1000;
            if (statusCd <= 1000) {
                sysJobBusi.setStatusCd(1000);
                sysJobBusi.setBusiStatus(BusiConstants.BUSI_STATUS_SUCC);
                sysJobBusi.setUpdateDate(new Date());
                sysJobBusi.setStatusDate(new Date());
                sysJobBusi.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
                sysJobBusiMapper.updateSysJobBusi(sysJobBusi);
                // 插入 重跑质控分组等的数据
                String dataKeyVerif = String.valueOf(medicalHomepageId);
                addSysJobBusi(dataKeyVerif, BusiConstants.BUSI_CODE_VERIF);
                String dataKeyVerifCode = String.valueOf(medicalHomepageId);
                addSysJobBusi(dataKeyVerifCode, BusiConstants.BUSI_CODE_VERIF_CODE);
                String dataKeyCodeAudit = String.valueOf(medicalHomepageId);
                addSysJobBusi(dataKeyCodeAudit, BusiConstants.BUSI_CODE_AUDIT);
                String dataKeyDip = medicalHomepageId + "," + admissionNo + "," + "2000";
                addSysJobBusi(dataKeyDip, BusiConstants.BUSI_CODE_GROUP_DIP);
            } else {
                sysJobBusi.setStatusCd(statusCd);
                sysJobBusiMapper.updateSysJobBusi(sysJobBusi);
            }
        }
        return 0;
    }

    private void addSysJobBusi(String dataKey, String busiCode) {
        Date date = new Date();
        SysJobBusi sysJobBusi = new SysJobBusi();
        sysJobBusi.setBusiStatus(BusiConstants.BUSI_STATUS_READY);
        sysJobBusi.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
        sysJobBusi.setBusiCode(busiCode);
        sysJobBusi.setDataKey(dataKey);
        sysJobBusi.setStatusDate(date);
        sysJobBusi.setCreateDate(date);
        sysJobBusi.setUpdateDate(date);
        sysJobBusi.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
        sysJobBusiMapper.insertSysJobBusi(sysJobBusi);
    }

    /**
     * 删除异步调度执行业务数据信息
     *
     * @param sysJobBusiId 异步调度执行业务数据主键
     * @return 结果
     */
    @Override
    public int deleteSysJobBusiBySysJobBusiId(Long sysJobBusiId) {
        return sysJobBusiMapper.deleteSysJobBusiBySysJobBusiId(sysJobBusiId);
    }

    @Override
    public int saveMultiTaskForDispatch() {
        SysJobBusi sysJobBusi = new SysJobBusi();
        sysJobBusi.setBusiStatus("0");
        sysJobBusi.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
        List<SysJobBusi> sysJobBusis = sysJobBusiMapper.selectSysJobBusiList(sysJobBusi);
        if (!ListUtil.isListEmpty(sysJobBusis)) {
            for (SysJobBusi busi : sysJobBusis) {
                saveMultiAsynchBusi(busi);
            }
        }
        return 0;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public int saveMultiAsynchBusi(SysJobBusi sysJobBusi) {
        String busiCode = sysJobBusi.getBusiCode();
        String dataKey = sysJobBusi.getDataKey();
        Long sysJobBusiId = sysJobBusi.getSysJobBusiId();
        if (StringUtils.isEmpty(dataKey)) {
            SysJobBusi updateRecord = new SysJobBusi();
            updateRecord.setSysJobBusiId(sysJobBusiId);
            updateRecord.setBusiStatus(BusiConstants.BUSI_STATUS_CANCEL);
            updateRecord.setStatusReason("没有写入业务数据,dataKey数据为空");
            updateRecord.setUpdateDate(new Date());
            updateRecord.setStatusDate(new Date());
            updateRecord.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
            updateSysJobBusi(updateRecord);
            return 0;
        }
        boolean updateFlag = true;
        String statusReason = "处理成功";
        try {
            switch (busiCode) {
                case BusiConstants.BUSI_CODE_TRANS:
                    // 调用数据转换服务 重新进行数据转换(清单数据转换)
                    String transType = "1000";
                    Long dataKeyLong = Long.valueOf(dataKey);
                    transDataSourceService.transDataToHomePageForTask(dataKeyLong, transType);
                    break;
                case BusiConstants.BUSI_CODE_TRANS_HOMEPAGE:
                    // 调用数据转换服务 重新进行数据转换(首页数据转换)
                    String transTypeHome = "1000";
                    Long dataKeyLongHome = Long.valueOf(dataKey);
                    transDataSourceService.transDataToHomePageHomepageUseForTask(dataKeyLongHome, transTypeHome);
                    break;
                case BusiConstants.BUSI_CODE_VERIF:
                    //调用质控服务 重新进行质控检查（非编码质控）
                    Long homePageId = Long.valueOf(dataKey);
                    verifRuleMultiService.saveVerifBatchAndDumpOld(homePageId, BusiConstants.SYSTEM_SETTLE);
                    break;
                case BusiConstants.BUSI_CODE_VERIF_CODE:
                    // 调用质控服务 重新进行质控检查（编码质控）
                    Long homePageIdCode = Long.valueOf(dataKey);
                    verifRuleMultiService.saveVerifCodeBatchMultiAndDumpOld(homePageIdCode, BusiConstants.SYSTEM_SETTLE);
                    break;
                case BusiConstants.BUSI_CODE_AUDIT:
                    // 调用质控服务 重新进行审核检查（审核）
                    Long homePageIdAudit = Long.valueOf(dataKey);
                    verifAuditRuleMultiService.saveVerifAuditBatchAndDumpOld(homePageIdAudit, BusiConstants.SYSTEM_SETTLE);
                    break;
                case BusiConstants.BUSI_CODE_GROUP_DIP:
                    // 调用DIP 分组服务 重新进行分组结果
                    dipDiseaseInfoService.intoDrgDipBymedicalHomePageIdAndAsmission(dataKey);
                    break;
                case BusiConstants.BUSI_CODE_GROUP_DRG_RW:
                    // 调用 DRG 权重分组 重新进行分组结果
                    dipDiseaseInfoService.intoDrgDipBymedicalHomePageIdAndAsmission(dataKey);
                    break;
                case BusiConstants.BUSI_CODE_GROUP_DRG_SC:
                    // 调用 DRG 点数分组 重新进行分组结果
                    dipDiseaseInfoService.intoDrgDipBymedicalHomePageIdAndAsmission(dataKey);
                    break;
                default:
            }
        } catch (Exception e) {
            e.printStackTrace();
            updateFlag = false;
            statusReason = StringUtils.getErrorMsg(e, 200);
        }
        SysJobBusi updateRecord = new SysJobBusi();
        updateRecord.setSysJobBusiId(sysJobBusiId);
        if (updateFlag) {
            updateRecord.setBusiStatus(BusiConstants.BUSI_STATUS_SUCC);
        } else {
            updateRecord.setBusiStatus(BusiConstants.BUSI_STATUS_FAIL);
        }
        updateRecord.setStatusReason(statusReason);
        updateRecord.setUpdateDate(new Date());
        updateRecord.setStatusDate(new Date());
        updateRecord.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
        updateSysJobBusi(updateRecord);
        if (updateFlag) {
            SysJobBusi sysJobBusi1 = selectSysJobBusiBySysJobBusiId(sysJobBusiId);
            SysJobBusiHis jobBusiHis = new SysJobBusiHis();
            BeanUtils.copyProperties(jobBusiHis, sysJobBusi1);
            jobBusiHis.setDumpDate(new Date());
            jobBusiHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
            int i = sysJobBusiHisMapper.insertSysJobBusiHis(jobBusiHis);
            if (i > 0) {
                deleteSysJobBusiBySysJobBusiId(sysJobBusiId);
            }
        }
        return 0;
    }

}
