package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.FundInsuranceRel;
import com.org.dsmms.busi.common.domain.InsuranceTypeDict;
import com.org.dsmms.busi.common.mapper.InsuranceTypeDictMapper;
import com.org.dsmms.busi.common.service.IFundInsuranceRelService;
import com.org.dsmms.busi.common.service.IInsuranceTypeDictService;
import com.org.dsmms.busi.common.vo.exc.InsuranceTypeDictExc;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.busi.dip.vo.invoke.OriginPatientInfo;
import com.org.dsmms.busi.homepage.domain.MedicalHomePageAttr;
import com.org.dsmms.busi.homepage.domain.QueryMedical;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageAttrService;
import com.org.dsmms.busi.homepage.service.IQueryMedicalService;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 险种类型付费方式Service业务层处理
 *
 * @author Captain
 * @date 2022-11-20
 */
@Service
public class InsuranceTypeDictServiceImpl implements IInsuranceTypeDictService {
    @Autowired
    private InsuranceTypeDictMapper insuranceTypeDictMapper;
    @Autowired
    private IFundInsuranceRelService fundInsuranceRelService;
    @Autowired
    private IMedicalHomePageAttrService medicalHomePageAttrService;
    @Value("${dsmms.profile}")
    private String profile;
    @Value("${dsmms.profileNew}")
    private String profileNew;
    @Autowired
    private IQueryMedicalService queryMedicalService;

    /**
     * 查询险种类型付费方式
     *
     * @param insuranceTypeDictId 险种类型付费方式主键
     * @return 险种类型付费方式
     */
    @Override
    public InsuranceTypeDict selectInsuranceTypeDictByInsuranceTypeDictId(Long insuranceTypeDictId) {
        return insuranceTypeDictMapper.selectInsuranceTypeDictByInsuranceTypeDictId(insuranceTypeDictId);
    }

    /**
     * 查询险种类型付费方式列表
     *
     * @param insuranceTypeDict 险种类型付费方式
     * @return 险种类型付费方式
     */
    @Override
    public List<InsuranceTypeDict> selectInsuranceTypeDictList(InsuranceTypeDict insuranceTypeDict) {
        return insuranceTypeDictMapper.selectInsuranceTypeDictList(insuranceTypeDict);
    }

    /**
     * 新增险种类型付费方式
     *
     * @param insuranceTypeDict 险种类型付费方式
     * @return 结果
     */
    @Override
    public int insertInsuranceTypeDict(InsuranceTypeDict insuranceTypeDict) {
        this.checkInsruanceTypeDictUnique(insuranceTypeDict);
        if (StringUtils.isNotEmpty(insuranceTypeDict.getRangeStName())) {
            insuranceTypeDict.setRangeSt("1000");
        }
        if (StringUtils.isNotEmpty(insuranceTypeDict.getRangeNdName())) {
            insuranceTypeDict.setRangeNd("2000");
        }
        if (StringUtils.isNotEmpty(insuranceTypeDict.getRangeRdName())) {
            insuranceTypeDict.setRangeRd("3000");
        }
        return insuranceTypeDictMapper.insertInsuranceTypeDict(insuranceTypeDict);
    }

    //判断险种是否唯一
    private void checkInsruanceTypeDictUnique(InsuranceTypeDict insuranceTypeDict) {
        Long insuranceTypeId = StringUtils.isNull(insuranceTypeDict.getInsuranceTypeDictId()) ? -1L : insuranceTypeDict.getInsuranceTypeDictId();
        InsuranceTypeDict infoName = insuranceTypeDictMapper.checkInsruanceTypeDictUniqueName(insuranceTypeDict.getInsuranceTypeName());
        if (StringUtils.isNotNull(infoName) && infoName.getInsuranceTypeDictId().longValue() != insuranceTypeId.longValue()) {
            throw new RuntimeException(insuranceTypeDict.getInsuranceTypeName() + "重复");
        }
        InsuranceTypeDict infoCode = insuranceTypeDictMapper.checkInsruanceTypeDictUniqueCode(insuranceTypeDict.getInsuranceTypeCode());
        if (StringUtils.isNotNull(infoCode) && infoCode.getInsuranceTypeDictId().longValue() != insuranceTypeId.longValue()) {
            throw new RuntimeException(insuranceTypeDict.getInsuranceTypeCode() + "重复");
        }
    }

    /**
     * 修改险种类型付费方式
     *
     * @param insuranceTypeDict 险种类型付费方式
     * @return 结果
     */
    @Override
    public int updateInsuranceTypeDict(InsuranceTypeDict insuranceTypeDict) {
        this.checkInsruanceTypeDictUnique(insuranceTypeDict);
        if (StringUtils.isNotEmpty(insuranceTypeDict.getRangeStName())) {
            insuranceTypeDict.setRangeSt("1000");
        }
        if (StringUtils.isNotEmpty(insuranceTypeDict.getRangeNdName())) {
            insuranceTypeDict.setRangeNd("2000");
        }
        if (StringUtils.isNotEmpty(insuranceTypeDict.getRangeRdName())) {
            insuranceTypeDict.setRangeRd("3000");
        }
        return insuranceTypeDictMapper.updateInsuranceTypeDict(insuranceTypeDict);
    }

    /**
     * 批量删除险种类型付费方式
     *
     * @param insuranceTypeDictIds 需要删除的险种类型付费方式主键
     * @return 结果
     */
    @Override
    public int deleteInsuranceTypeDictByInsuranceTypeDictIds(String insuranceTypeDictIds) {
        return insuranceTypeDictMapper.deleteInsuranceTypeDictByInsuranceTypeDictIds(Convert.toStrArray(insuranceTypeDictIds));
    }

    /**
     * 删除险种类型付费方式信息
     *
     * @param insuranceTypeDictId 险种类型付费方式主键
     * @return 结果
     */
    @Override
    public int deleteInsuranceTypeDictByInsuranceTypeDictId(Long insuranceTypeDictId) {
        //基金使用时不能删除
        FundInsuranceRel queryFunInsur = new FundInsuranceRel();
        queryFunInsur.setInsuranceTypeDictId(insuranceTypeDictId);
        List<FundInsuranceRel> fundInsuranceRels = fundInsuranceRelService.selectFundInsuranceRelList(queryFunInsur);
        if (!ListUtil.isListEmpty(fundInsuranceRels)) {
            throw new RuntimeException("险种/付费方式正在被使用,请删除对应基金后重试");
        }
        return insuranceTypeDictMapper.deleteInsuranceTypeDictByInsuranceTypeDictId(insuranceTypeDictId);
    }

    @Override
    public int insertInsuranceTypeDicts(List<InsuranceTypeDict> insuranceTypeDicts) {
        insuranceTypeDictMapper.insertInsuranceTypeDicts(insuranceTypeDicts);
        return 0;
    }

    @Override
    public FuncTypeDict selectInsuranceTypeName(String insuranceTypeName) {
        List<FuncTypeDict> funcTypeDicts = insuranceTypeDictMapper.selectInsuranceTypeName(insuranceTypeName);
        if (funcTypeDicts.size() > 1) {
            throw new RuntimeException(insuranceTypeName + "存在多条基金配置,请调整");
        } else if (funcTypeDicts.size() == 0) {
            throw new RuntimeException(insuranceTypeName + "未找到可使用基金配置,请调整");
        } else {
        }
        return funcTypeDicts.get(0);
    }

    public List<InsuranceTypeDict> getInsuranceTypeDictListByType(String rangeType) {
        List<InsuranceTypeDict> dictList = new ArrayList<>();
        if (StringUtils.isEmpty(rangeType)) {
            return dictList;
        }
        InsuranceTypeDict qryDict = new InsuranceTypeDict();
        qryDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        if ("1000".equalsIgnoreCase(rangeType)) {
            qryDict.setRangeSt(rangeType);
            dictList = insuranceTypeDictMapper.selectInsuranceTypeDictList(qryDict);
        } else if ("2000".equalsIgnoreCase(rangeType)) {
            qryDict.setRangeNd(rangeType);
            dictList = insuranceTypeDictMapper.selectInsuranceTypeDictList(qryDict);
        } else if ("3000".equalsIgnoreCase(rangeType)) {
            qryDict.setRangeRd(rangeType);
            dictList = insuranceTypeDictMapper.selectInsuranceTypeDictList(qryDict);
        } else {
            return dictList;
        }
        return dictList;
    }

    @Override
    public List<InsuranceTypeDictExc> expectRemark(List<InsuranceTypeDict> insuranceTypeDicts) {
        List<InsuranceTypeDictExc> insuranceTypeDictExcs = new ArrayList<>();
        if (insuranceTypeDicts.size() > 0) {
            for (InsuranceTypeDict insuranceTypeDict : insuranceTypeDicts) {
                InsuranceTypeDictExc insuranceTypeDictExc = new InsuranceTypeDictExc();
                BeanUtils.copyProperties(insuranceTypeDict, insuranceTypeDictExc);
                insuranceTypeDictExcs.add(insuranceTypeDictExc);
            }
        }
        return insuranceTypeDictExcs;
    }

    @Override
    @Transactional
    public void uploadInsuranceTypeDict(String url) {
        if (ShiroUtils.getIp() != null) {
            profileNew = CommonUtils.getLocation();
        }
        String urlNew = url.replace(profileNew, profile);
        List<InsuranceTypeDict> insuranceTypeDicts = new ArrayList<>();
        InputStream is = null;
        try {
            is = new FileInputStream(new File(urlNew));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        ExcelUtil<InsuranceTypeDict> util = new ExcelUtil<InsuranceTypeDict>(InsuranceTypeDict.class);
        try {
            insuranceTypeDicts = util.importExcel(is);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (is != null)
                    is.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                FileUtils.deleteFile(urlNew);
            }
        }
        judgeSameCode(insuranceTypeDicts);
        //执行批量导入
        // insuranceTypeDictService.insertInsuranceTypeDict(insuranceTypeDicts);
        if (insuranceTypeDicts.size() > 0) {
            insertInsuranceTypeDicts(insuranceTypeDicts);
        }

    }

    @Override
    public InsuranceTypeDict isExists(List<InsuranceTypeDict> insuranceTypeDicts, Long aLong) {
        for (InsuranceTypeDict insuranceTypeDict : insuranceTypeDicts) {
            if (insuranceTypeDict.getInsuranceTypeCode().equals(String.valueOf(aLong))) {
                return insuranceTypeDict;
            }
        }
        return null;
    }

    @Override
    public InsuranceTypeDict selectInsuranceTypeByName(String insuranceTypeName) {
        if (StringUtils.isEmpty(insuranceTypeName)) {
            throw new RuntimeException("医保类型获取失败");
        }
        Pattern pattern = Pattern.compile("^[-\\+]?[\\d]*$");
        boolean numFlag = pattern.matcher(insuranceTypeName).matches();
        InsuranceTypeDict insuranceTypeDict = new InsuranceTypeDict();
        if (numFlag) {
            insuranceTypeDict.setInsuranceTypeCode(insuranceTypeName);
        } else {
            insuranceTypeDict.setInsuranceTypeName(insuranceTypeName);
        }
        List<InsuranceTypeDict> insuranceTypeDicts = selectInsuranceTypeDictList(insuranceTypeDict);
        if (insuranceTypeDicts.size() > 0) {
            insuranceTypeDict = insuranceTypeDicts.get(0);
            return insuranceTypeDict;
        } else {
            throw new RuntimeException("医保类型获取失败");
        }
    }

    @Override
    public FuncTypeDict selectFuncByInsurAndUns(InsuranceTypeDict insuranceTypeDict, MedicalHomePageVo medicalHomePageVo) {
        List<FuncTypeDict> funcTypeDicts = insuranceTypeDictMapper.selectFuncByInsuranceAndUns(insuranceTypeDict.getInsuranceTypeCode());
        //通过本院统筹区、病人参保地进行二次筛选
        String areaId = medicalHomePageVo.getAreaId();
        String areaName = medicalHomePageVo.getAreaName();
        if (BusiConstants.SYSTEM_SETTLE.equals(medicalHomePageVo.getStatusCd())) {
            //清单用
            if (StringUtils.isNotEmpty(areaId) || StringUtils.isNotEmpty(areaName)) {
                String lastAreaName = areaName.substring(3);
                String firstAreaName = areaName.substring(0, areaName.length() - 3);

                int size = funcTypeDicts.size();
                Iterator<FuncTypeDict> iterator = funcTypeDicts.iterator();
                while (iterator.hasNext()) {
                    FuncTypeDict func = iterator.next();
                    if ("市本级".equals(lastAreaName) && "市本级".equals(func.getInsuredCountyName())) {
                        Long insuredCityId = func.getInsuredCityId();
                        String insuredCityName = func.getInsuredCityName();
                        if ((!areaId.equals(String.valueOf(insuredCityId))) && (!firstAreaName.equals(insuredCityName))) {
                            iterator.remove();
                        }
                    } else {
                        Long insuredCountyId = func.getInsuredCountyId();
                        String insuredCountyName = func.getInsuredCountyName();
                        if ((!areaId.equals(String.valueOf(insuredCountyId))) && (!areaName.equals(insuredCountyName))) {
                            iterator.remove();
                        }
                    }
                }
                if (size != 0 && funcTypeDicts.size() == 0) {
                    throw new RuntimeException("[" + areaId + areaName + "]" + "未配置基金");
                }
            } else {
                throw new RuntimeException("病人参保地为空,分组暂停");
            }
        } else {
            //首页用
            Iterator<FuncTypeDict> iterator = funcTypeDicts.iterator();
            while (iterator.hasNext()) {
                FuncTypeDict func = iterator.next();
                String insuredCd = func.getInsuredCd();
                if (!"empty".equals(insuredCd)) {
                    iterator.remove();
                }
            }
        }
        if (funcTypeDicts.size() > 1) {
            // 暂时关闭
            // throw new RuntimeException(insuranceTypeDict.getInsuranceTypeName() + "存在多条基金配置,请调整");
        } else if (funcTypeDicts.size() == 0) {
            throw new RuntimeException(insuranceTypeDict.getInsuranceTypeName() + "未找到可使用基金配置,请调整");
        } else {
        }
        FuncTypeDict funcTypeDict = funcTypeDicts.get(0);
        MedicalHomePageAttr medicalHomePageAttr = new MedicalHomePageAttr();
        medicalHomePageAttr.setAttrValue(funcTypeDict.getInsuredCityName());
        medicalHomePageAttr.setAttrDesc(funcTypeDict.getInsuredCityName());
        //this.dealIsLocal(medicalHomePageAttr, medicalHomePageVo, funcTypeDict);
        String settleCode = funcTypeDict.getSettleCode();
        if ("empty".equals(settleCode)) {
            throw new RuntimeException("该病例使用结算方式为【空】,分组结束");
        }
        return funcTypeDicts.get(0);
    }

    @Override
    public FuncTypeDict selectFuncByInsurAndUnsInvokeUse(InsuranceTypeDict insuranceTypeDict, OriginGroupData originGroupData) {
        List<FuncTypeDict> funcTypeDicts = insuranceTypeDictMapper.selectFuncByInsuranceAndUns(insuranceTypeDict.getInsuranceTypeCode());
        OriginPatientInfo patientInfo = originGroupData.getPatientInfo();
        //通过本院统筹区、病人参保地进行二次筛选
        String areaId = patientInfo.getInsuredCountyCode();
        String areaName = patientInfo.getInsuredCountyName();
        if (BusiConstants.SYSTEM_SETTLE.equals(originGroupData.getMedicalType())) {
            //清单用
            if (StringUtils.isNotEmpty(areaId) || StringUtils.isNotEmpty(areaName)) {
                String lastAreaName = "";
                String firstAreaName = "";
                if (areaName.length() > 3) {
                    lastAreaName = areaName.substring(3);
                    firstAreaName = areaName.substring(0, areaName.length() - 3);
                }
                int size = funcTypeDicts.size();
                Iterator<FuncTypeDict> iterator = funcTypeDicts.iterator();
                while (iterator.hasNext()) {
                    FuncTypeDict func = iterator.next();
                    if ("市本级".equals(lastAreaName) && "市本级".equals(func.getInsuredCountyName())) {
                        Long insuredCityId = func.getInsuredCityId();
                        String insuredCityName = func.getInsuredCityName();
                        if ((!areaId.equals(String.valueOf(insuredCityId))) && (!firstAreaName.equals(insuredCityName))) {
                            iterator.remove();
                        }
                    } else {
                        String insuredCountyCode = func.getInsuredCountyCode();
                        String insuredCountyName = func.getInsuredCountyName();
                        if ((!areaId.equals(String.valueOf(insuredCountyCode))) && (!areaName.equals(insuredCountyName))) {
                            iterator.remove();
                        }
                    }
                }
                if (size != 0 && funcTypeDicts.size() == 0) {
                    throw new RuntimeException("[" + areaId + areaName + "]" + "未配置基金");
                }
            } else {
                throw new RuntimeException("病人参保地为空,分组暂停");
            }
        } else {
            //首页用
            Iterator<FuncTypeDict> iterator = funcTypeDicts.iterator();
            while (iterator.hasNext()) {
                FuncTypeDict func = iterator.next();
                String insuredCd = func.getInsuredCd();
                if (!"empty".equals(insuredCd)) {
                    iterator.remove();
                }
            }
        }
        if (funcTypeDicts.size() > 1) {
            // 暂时关闭
            throw new RuntimeException(insuranceTypeDict.getInsuranceTypeName() + "存在多条基金配置,请调整");
        } else if (funcTypeDicts.size() == 0) {
            throw new RuntimeException(insuranceTypeDict.getInsuranceTypeName() + "未找到可使用基金配置,请调整");
        } else {
        }
        FuncTypeDict funcTypeDict = funcTypeDicts.get(0);
//        MedicalHomePageAttr medicalHomePageAttr = new MedicalHomePageAttr();
//        medicalHomePageAttr.setAttrValue(funcTypeDict.getInsuredCityName());
//        medicalHomePageAttr.setAttrDesc(funcTypeDict.getInsuredCityName());
        //未启用本地外地医保
        //this.dealIsLocal(medicalHomePageAttr, medicalHomePageVo, funcTypeDict);
        String settleCode = funcTypeDict.getSettleCode();
        if ("empty".equals(settleCode)) {
            throw new RuntimeException("该病例使用结算方式为【空】,分组结束");
        }
        return funcTypeDicts.get(0);
    }

    @Override
    public void uploadInsuranceTypeDict2(MultipartFile file) {
        InputStream is = null;
        try {
            is = file.getInputStream();
        } catch (Exception e) {
            e.printStackTrace();
        }
        List<InsuranceTypeDict> insuranceTypeDicts = new ArrayList<>();
        ExcelUtil<InsuranceTypeDict> util = new ExcelUtil<InsuranceTypeDict>(InsuranceTypeDict.class);
        try {
            insuranceTypeDicts = util.importExcel(is);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (is != null)
                    is.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
            }
        }
        judgeSameCode(insuranceTypeDicts);
        //执行批量导入
        // insuranceTypeDictService.insertInsuranceTypeDict(insuranceTypeDicts);
        if (insuranceTypeDicts.size() > 0) {
            insertInsuranceTypeDicts(insuranceTypeDicts);
        }

    }

    /*处理本地异地医保问题*/
    private void dealIsLocal(MedicalHomePageAttr medicalHomePageAttr, MedicalHomePageVo medicalHomePageVo, FuncTypeDict funcTypeDict) {
        MedicalHomePageAttr queryHomeAttr = new MedicalHomePageAttr();
        //通过本院统筹区、病人参保地进行二次筛选
        String areaId = medicalHomePageVo.getAreaId();
        String areaName = medicalHomePageVo.getAreaName();
        queryHomeAttr.setMedicalHomePageId(medicalHomePageVo.getMedicalHomePageId());
        queryHomeAttr.setAttrId(20230822855l);
        List<MedicalHomePageAttr> medicalHomePageAttrs = medicalHomePageAttrService.selectMedicalHomePageAttrList(queryHomeAttr);
        if (!ListUtil.isListEmpty(medicalHomePageAttrs)) {
            MedicalHomePageAttr medicalHomePageAttrDb = medicalHomePageAttrs.get(0);
            if (StringUtils.isNotEmpty(areaId) || StringUtils.isNotEmpty(areaName)) {
                Long insuredCountyIId = funcTypeDict.getInsuredCountyId();
                String insuredCountyName = funcTypeDict.getInsuredCountyName();
                if (StringUtils.isNotEmpty(insuredCountyName)) {
                    if (insuredCountyName.equals(areaName)) {
                        medicalHomePageAttrDb.setAttrValue("1000");
                    }
                } else if (insuredCountyIId != null) {
                    if (String.valueOf(insuredCountyIId).equals(areaId)) {
                        medicalHomePageAttrDb.setAttrValue("1000");
                    }
                } else {
                    medicalHomePageAttrDb.setAttrValue("2000");
                }
            }
            medicalHomePageAttrService.updateMedicalHomePageAttr(medicalHomePageAttrDb);
        } else {
            MedicalHomePageAttr homeAttr = new MedicalHomePageAttr();
            if (StringUtils.isNotEmpty(areaId) || StringUtils.isNotEmpty(areaName)) {
                Long insuredCountyIId = funcTypeDict.getInsuredCountyId();
                String insuredCountyName = funcTypeDict.getInsuredCountyName();
                if (StringUtils.isNotEmpty(insuredCountyName)) {
                    if (insuredCountyName.equals(areaName)) {
                        homeAttr.setAttrValue("1000");
                    }
                } else if (insuredCountyIId != null) {
                    if (String.valueOf(insuredCountyIId).equals(areaId)) {
                        homeAttr.setAttrValue("1000");
                    }
                } else {
                    homeAttr.setAttrValue("2000");
                }
            }
            CommonUtils.copyEntity(homeAttr);
            QueryMedical queryMedical = new QueryMedical();
            queryMedical.setAdmissionNo(homeAttr.getAdmissionNo());
            queryMedical.setUnusualFlag(homeAttr.getAttrValue());
            queryMedicalService.updateQueryMedicalByAdmissionNo(queryMedical);
            medicalHomePageAttrService.insertMedicalHomePageAttr(homeAttr);
        }
    }


    private void judgeSameCode(List<InsuranceTypeDict> insuranceTypeDicts) {
        for (InsuranceTypeDict insuranceTypeDict : insuranceTypeDicts) {
            if (StringUtils.isEmpty(insuranceTypeDict.getInsuranceTypeCode()))
                throw new RuntimeException("险种/付款类型代码为空");
            if (StringUtils.isEmpty(insuranceTypeDict.getInsuranceTypeName())) {
                throw new RuntimeException("险种/付款类型名称为空");
            }
            if (insuranceTypeDict.getInsuranceTypeName().equals("60个字符，中文")) {
                throw new RuntimeException("请删除模板后使用");
            }
            if (StringUtils.isEmpty(insuranceTypeDict.getRangeStName())) {
                throw new RuntimeException("归属于1为空");
            }
            insuranceTypeDict.setRangeSt("1000");
            if (StringUtils.isEmpty(insuranceTypeDict.getRangeNdName())) {
                throw new RuntimeException("归属于2为空");
            }
            insuranceTypeDict.setRangeNd("2000");
            if (StringUtils.isEmpty(insuranceTypeDict.getRangeRdName())) {
                throw new RuntimeException("归属于3为空");
            }

            insuranceTypeDict.setRangeRd("3000");
        }
        List<InsuranceTypeDict> dbInsuranceTypeDicts = insuranceTypeDictMapper.selectInsuranceTypeDictList(new InsuranceTypeDict());
//        for (InsuranceTypeDict insuranceTypeDict : insuranceTypeDicts) {
//            for (InsuranceTypeDict insuranceTypeDict1 : insuranceTypeDicts1) {
//                if (insuranceTypeDict.getInsuranceTypeCode().equals(insuranceTypeDict1.getInsuranceTypeCode())) {
//                    throw new RuntimeException(insuranceTypeDict.getInsuranceTypeCode() + "重复,请检查");
//                }
//                if (insuranceTypeDict.getInsuranceTypeName().equals(insuranceTypeDict1.getInsuranceTypeName())) {
//                    throw new RuntimeException(insuranceTypeDict.getInsuranceTypeName() + "重复,请检查");
//                }
//            }
//        }
        List<String> insuranceCodes = dbInsuranceTypeDicts.stream().map(InsuranceTypeDict::getInsuranceTypeCode).collect(Collectors.toList());
        List<String> insuranceNames = dbInsuranceTypeDicts.stream().map(InsuranceTypeDict::getInsuranceTypeName).collect(Collectors.toList());
        for (InsuranceTypeDict insuranceTypeDict : insuranceTypeDicts) {
            if (insuranceCodes.contains(insuranceTypeDict.getInsuranceTypeCode())) {
                throw new RuntimeException("【" + insuranceTypeDict.getInsuranceTypeCode() + "】重复，请检查");
            }
            insuranceCodes.add(insuranceTypeDict.getInsuranceTypeCode());
            if (insuranceNames.contains(insuranceTypeDict.getInsuranceTypeName())) {
                throw new RuntimeException("【" + insuranceTypeDict.getInsuranceTypeName() + "】重复，请检查");
            }
            insuranceNames.add(insuranceTypeDict.getInsuranceTypeName());
        }
    }
}
