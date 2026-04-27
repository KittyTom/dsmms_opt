package com.org.dsmms.busi.dip.service.impl;

import com.org.dsmms.busi.common.service.impl.OperationDictServiceImpl;
import com.org.dsmms.busi.dip.domain.DipDiseaseInfo;
import com.org.dsmms.busi.dip.domain.OpertionAttr;
import com.org.dsmms.busi.dip.mapper.DipCompreDiseaseInfoMapper;
import com.org.dsmms.busi.dip.mapper.DipCompreDiseaseInfoMapper;
import com.org.dsmms.busi.dip.service.IDipCompreDiseaseInfoService;
import com.org.dsmms.busi.dip.service.IDipDiseaseInfoService;
import com.org.dsmms.busi.dip.service.IOpertionAttrService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * DIP病种配置信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-11
 */
@Service
public class DipCompreDiseaseInfoServiceImpl implements IDipCompreDiseaseInfoService {
    @Resource
    private DipCompreDiseaseInfoMapper dipCompreDiseaseInfoMapper;
    @Resource
    private IOpertionAttrService opertionAttrService;

    /**
     * 查询DIP病种配置信息
     *
     * @param dipDiseaseInfoId DIP病种配置信息主键
     * @return DIP病种配置信息
     */
    @Override

    public DipDiseaseInfo selectDipDiseaseInfoByDipDiseaseInfoId(Long dipDiseaseInfoId) {
        return dipCompreDiseaseInfoMapper.selectDipDiseaseInfoByDipDiseaseInfoId(dipDiseaseInfoId);
    }

    /**
     * 查询DIP病种配置信息列表
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return DIP病种配置信息
     */
    @Override
    public List<DipDiseaseInfo> selectDipDiseaseInfoList(DipDiseaseInfo dipDiseaseInfo) {
        return dipCompreDiseaseInfoMapper.selectDipDiseaseInfoList(dipDiseaseInfo);
    }

    /**
     * 新增DIP病种配置信息
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return 结果
     */
    @Override
    public int insertDipDiseaseInfo(DipDiseaseInfo dipDiseaseInfo) {
        return dipCompreDiseaseInfoMapper.insertDipDiseaseInfo(dipDiseaseInfo);
    }

    /**
     * 修改DIP病种配置信息
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return 结果
     */
    @Override
    public int updateDipDiseaseInfo(DipDiseaseInfo dipDiseaseInfo) {
        return dipCompreDiseaseInfoMapper.updateDipDiseaseInfo(dipDiseaseInfo);
    }

    /**
     * 批量删除DIP病种配置信息
     *
     * @param dipDiseaseInfoIds 需要删除的DIP病种配置信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseInfoByDipDiseaseInfoIds(String dipDiseaseInfoIds) {
        return dipCompreDiseaseInfoMapper.deleteDipDiseaseInfoByDipDiseaseInfoIds(Convert.toStrArray(dipDiseaseInfoIds));
    }

    /**
     * 删除DIP病种配置信息信息
     *
     * @param dipDiseaseInfoId DIP病种配置信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseInfoByDipDiseaseInfoId(Long dipDiseaseInfoId) {
        return dipCompreDiseaseInfoMapper.deleteDipDiseaseInfoByDipDiseaseInfoId(dipDiseaseInfoId);
    }

    @Override
    public DipDiseaseInfo judegeByPatientCode(String patientInformationCode) {
        //源数据集合
        List<String> patientInfoCodes1 = Arrays.asList(patientInformationCode.split("[+]"));
        List<String> patientInfoCodes = new ArrayList<>(patientInfoCodes1);
        //无手术操作进入保守治疗组
        if (patientInfoCodes.size() == 1) {
            return dipCompreDiseaseInfoMapper.selectDipDiseaseInfoByDipDiseCode(patientInfoCodes.get(0).charAt(0)+"(保守治疗组)");
        } else {
            //取类目编码前3位
            String categoryCode = patientInfoCodes.get(0).substring(0, 3);
            //移除源数据集合中诊断编码
            patientInfoCodes.remove(0);
            List<String> codeTypes = patientInfoCodes.stream().map((operCode) -> {
                OpertionAttr opertionAttr = opertionAttrService.selectByOperCode(operCode);
                if (opertionAttr != null)
                    //源数据分类  治疗2,3,4  诊断1  手术5
                    return opertionAttr.getCodeType();
                else return null;
            }).filter(Objects::nonNull).collect(Collectors.toList());

            String codeName;
            if (codeTypes.contains("5")) {
                //相关手术组
                codeName = "(相关手术组)";
            } else if (codeTypes.contains("1")) {
                //诊断性操作组
                codeName = "(诊断性操作组)";
            } else {
                codeName = "(治疗性操作组)";
            }
            DipDiseaseInfo dipDiseaseInfo = dipCompreDiseaseInfoMapper.selectDipDiseaseInfoByDipDiseCode(categoryCode + codeName);
            return dipDiseaseInfo;

        }
    }
}
