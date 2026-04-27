package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.DiagnosisDict;
import com.org.dsmms.busi.common.domain.DiagnosisDictRel;
import com.org.dsmms.busi.common.mapper.DiagnosisDictRelMapper;
import com.org.dsmms.busi.common.service.IDiagnosisDictRelService;
import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtend;
import com.org.dsmms.common.core.text.Convert;
import org.apache.commons.collections.ListUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 诊断编码对照关系Service业务层处理
 *
 * @author Captain
 * @date 2023-04-25
 */
@Service
public class DiagnosisDictRelServiceImpl implements IDiagnosisDictRelService {
    @Autowired
    private DiagnosisDictRelMapper diagnosisDictRelMapper;

    /**
     * 查询诊断编码对照关系
     *
     * @param diagnosisDictRelId 诊断编码对照关系主键
     * @return 诊断编码对照关系
     */
    @Override
    public DiagnosisDictRel selectDiagnosisDictRelByDiagnosisDictRelId(Long diagnosisDictRelId) {
        return diagnosisDictRelMapper.selectDiagnosisDictRelByDiagnosisDictRelId(diagnosisDictRelId);
    }

    /**
     * 查询诊断编码对照关系列表
     *
     * @param diagnosisDictRel 诊断编码对照关系
     * @return 诊断编码对照关系
     */
    @Override
    public List<DiagnosisDictRel> selectDiagnosisDictRelList(DiagnosisDictRel diagnosisDictRel) {
        return diagnosisDictRelMapper.selectDiagnosisDictRelList(diagnosisDictRel);
    }

    /**
     * 新增诊断编码对照关系
     *
     * @param diagnosisDictRel 诊断编码对照关系
     * @return 结果
     */
    @Override
    public int insertDiagnosisDictRel(DiagnosisDictRel diagnosisDictRel) {
        return diagnosisDictRelMapper.insertDiagnosisDictRel(diagnosisDictRel);
    }

    /**
     * 修改诊断编码对照关系
     *
     * @param diagnosisDictRel 诊断编码对照关系
     * @return 结果
     */
    @Override
    public int updateDiagnosisDictRel(DiagnosisDictRel diagnosisDictRel) {
        return diagnosisDictRelMapper.updateDiagnosisDictRel(diagnosisDictRel);
    }

    /**
     * 批量删除诊断编码对照关系
     *
     * @param diagnosisDictRelIds 需要删除的诊断编码对照关系主键
     * @return 结果
     */
    @Override
    public int deleteDiagnosisDictRelByDiagnosisDictRelIds(String diagnosisDictRelIds) {
        return diagnosisDictRelMapper.deleteDiagnosisDictRelByDiagnosisDictRelIds(Convert.toStrArray(diagnosisDictRelIds));
    }

    /**
     * 删除诊断编码对照关系信息
     *
     * @param diagnosisDictRelId 诊断编码对照关系主键
     * @return 结果
     */
    @Override
    public int deleteDiagnosisDictRelByDiagnosisDictRelId(Long diagnosisDictRelId) {
        return diagnosisDictRelMapper.deleteDiagnosisDictRelByDiagnosisDictRelId(diagnosisDictRelId);
    }

    @Override
    public List<DiagnosisDict> queryByCodeAndName(String diagCodes, String type) {
        List<DiagnosisDict> diagnosisDicts = new ArrayList<>();
        if (!ObjectUtils.isEmpty(diagCodes)) {
            String[] diagCodeList = diagCodes.split(",");
            List<DiagnosisDictRel> diagnosisDictRels = diagnosisDictRelMapper.selectByDiagCodeList(diagCodeList);
            if (diagnosisDictRels.size() > 0) {
                int num = 0;
                for (DiagnosisDictRel diagnosisDictRel : diagnosisDictRels) {
                    num++;
                    if (type.equals("All") || type.equals("GL")) {
                        DiagnosisDict diagnosisDictGL = new DiagnosisDict();
                        diagnosisDictGL.setDataVersionCode("1000");
                        diagnosisDictGL.setDataVersionName("国临版");
                        diagnosisDictGL.setDiagCode(diagnosisDictRel.getDiagCode());
                        diagnosisDictGL.setDiagName(diagnosisDictRel.getDiagName());
                        diagnosisDictGL.setYyId(String.valueOf(num));
                        diagnosisDicts.add(diagnosisDictGL);
                    }
                    if (type.equals("All") || type.equals("YB")) {
                        DiagnosisDict diagnosisDictYB = new DiagnosisDict();
                        diagnosisDictYB.setDataVersionCode("1100");
                        diagnosisDictYB.setDataVersionName("医保版");
                        diagnosisDictYB.setDiagCode(diagnosisDictRel.getCompDiagCode());
                        diagnosisDictYB.setDiagName(diagnosisDictRel.getCompDiagName());
                        diagnosisDictYB.setYyId(String.valueOf(num));
                        diagnosisDicts.add(diagnosisDictYB);
                    }
                }
            }
        }
        return diagnosisDicts;
    }

    @Override
    public List<HomepageDiagnosisExtend> dealDiagYBAndGL(List<HomepageDiagnosisExtend> diagExts, String type) {
        List<HomepageDiagnosisExtend> resultList = new ArrayList<>();
        if (diagExts.size() > 0) {
            List<String> diagCodeList = diagExts.stream().map(HomepageDiagnosisExtend::getDiagnosisCode).collect(Collectors.toList());
            List<DiagnosisDictRel> diagnosisDictRels = diagnosisDictRelMapper.selectByDiagCodeList(diagCodeList.toArray(new String[0]));
            if ("YB".equals(type)) {
                for (HomepageDiagnosisExtend diagCodeExt : diagExts) {
                    for (DiagnosisDictRel diagnosisDictRel : diagnosisDictRels) {
                        if (diagnosisDictRel.getDiagCode().equals(diagCodeExt.getDiagnosisCode())) {
                            HomepageDiagnosisExtend diagCodeExtNew = new HomepageDiagnosisExtend();
                            BeanUtils.copyProperties(diagCodeExt, diagCodeExtNew);
                            diagCodeExtNew.setDiagnosisCode(diagnosisDictRel.getCompDiagCode());
                            diagCodeExtNew.setDiagnosisName(diagnosisDictRel.getCompDiagName());
                            resultList.add(diagCodeExtNew);
                            break;
                        }
                    }
                }
            } else if ("GL".equals(type)) {
                for (HomepageDiagnosisExtend diagCodeExt : diagExts) {
                    for (DiagnosisDictRel diagnosisDictRel : diagnosisDictRels) {
                        if (diagnosisDictRel.getCompDiagCode().equals(diagCodeExt.getDiagnosisCode())) {
                            HomepageDiagnosisExtend diagCodeExtNew = new HomepageDiagnosisExtend();
                            BeanUtils.copyProperties(diagCodeExt, diagCodeExtNew);
                            diagCodeExtNew.setDiagnosisCode(diagnosisDictRel.getDiagCode());
                            diagCodeExtNew.setDiagnosisName(diagnosisDictRel.getDiagName());
                            resultList.add(diagCodeExtNew);
                            break;
                        }
                    }
                }
            }
            return resultList;
        }
        return null;
    }
}
