package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.DiagnosisDictRel;
import com.org.dsmms.busi.common.domain.OperationDict;
import com.org.dsmms.busi.common.domain.OperationDictRel;
import com.org.dsmms.busi.common.mapper.OperationDictRelMapper;
import com.org.dsmms.busi.common.service.IOperationDictRelService;
import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtend;
import com.org.dsmms.busi.homepage.domain.ListOperationDetail;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 手术编码对照关系Service业务层处理
 *
 * @author Captain
 * @date 2023-04-25
 */
@Service
public class OperationDictRelServiceImpl implements IOperationDictRelService {
    @Autowired
    private OperationDictRelMapper operationDictRelMapper;

    /**
     * 查询手术编码对照关系
     *
     * @param operationDictRelId 手术编码对照关系主键
     * @return 手术编码对照关系
     */
    @Override
    public OperationDictRel selectOperationDictRelByOperationDictRelId(Long operationDictRelId) {
        return operationDictRelMapper.selectOperationDictRelByOperationDictRelId(operationDictRelId);
    }

    /**
     * 查询手术编码对照关系列表
     *
     * @param operationDictRel 手术编码对照关系
     * @return 手术编码对照关系
     */
    @Override
    public List<OperationDictRel> selectOperationDictRelList(OperationDictRel operationDictRel) {
        return operationDictRelMapper.selectOperationDictRelList(operationDictRel);
    }

    /**
     * 新增手术编码对照关系
     *
     * @param operationDictRel 手术编码对照关系
     * @return 结果
     */
    @Override
    public int insertOperationDictRel(OperationDictRel operationDictRel) {
        return operationDictRelMapper.insertOperationDictRel(operationDictRel);
    }

    /**
     * 修改手术编码对照关系
     *
     * @param operationDictRel 手术编码对照关系
     * @return 结果
     */
    @Override
    public int updateOperationDictRel(OperationDictRel operationDictRel) {
        return operationDictRelMapper.updateOperationDictRel(operationDictRel);
    }

    /**
     * 批量删除手术编码对照关系
     *
     * @param operationDictRelIds 需要删除的手术编码对照关系主键
     * @return 结果
     */
    @Override
    public int deleteOperationDictRelByOperationDictRelIds(String operationDictRelIds) {
        return operationDictRelMapper.deleteOperationDictRelByOperationDictRelIds(Convert.toStrArray(operationDictRelIds));
    }

    /**
     * 删除手术编码对照关系信息
     *
     * @param operationDictRelId 手术编码对照关系主键
     * @return 结果
     */
    @Override
    public int deleteOperationDictRelByOperationDictRelId(Long operationDictRelId) {
        return operationDictRelMapper.deleteOperationDictRelByOperationDictRelId(operationDictRelId);
    }

    @Override
    public List<OperationDict> queryByCodeAndName(String operCodes, String type) {
        List<OperationDict> operationDicts = new ArrayList<>();
        if (!ObjectUtils.isEmpty(operCodes)) {
            String[] operCodeList = operCodes.split(",");
            List<OperationDictRel> operationDictRels = operationDictRelMapper.selectByOperCodeList(operCodeList);
            if (operationDictRels.size() > 0) {
                int num = 0;
                for (OperationDictRel operationDictRel : operationDictRels) {
                    num++;
                    if (type.equals("All") || type.equals("GL")) {
                        OperationDict operationDictGL = new OperationDict();
                        operationDictGL.setDataVersionCode("1000");
                        operationDictGL.setDataVersionName("国临版");
                        operationDictGL.setOperationCode(operationDictRel.getOperCode());
                        operationDictGL.setOperationName(operationDictRel.getDataName());
                        operationDictGL.setYyId(String.valueOf(num));
                        operationDicts.add(operationDictGL);
                    }
                    if (type.equals("All") || type.equals("YB")) {
                        OperationDict operationDictYB = new OperationDict();
                        operationDictYB.setDataVersionCode("1100");
                        operationDictYB.setDataVersionName("医保版");
                        operationDictYB.setOperationCode(operationDictRel.getCompOperCode());
                        operationDictYB.setOperationName(operationDictRel.getCompDataName());
                        operationDictYB.setYyId(String.valueOf(num));
                        operationDicts.add(operationDictYB);
                    }
                }
            }
        }
        return operationDicts;
    }

    @Override
    public List<ListOperationDetail> dealOperYBAndGL(List<ListOperationDetail> listOperDets, String type) {
        List<ListOperationDetail> resultList = new ArrayList<>();
        if (listOperDets.size() > 0) {
            List<String> operCodeList = listOperDets.stream().map(ListOperationDetail::getOperationCode).collect(Collectors.toList());
            List<OperationDictRel> operationDictRels = operationDictRelMapper.selectByOperCodeList(operCodeList.toArray(new String[0]));
            if ("YB".equals(type)) {
                for (ListOperationDetail operCodeExt : listOperDets) {
                    for (OperationDictRel operationDictRel : operationDictRels) {
                        if (operationDictRel.getOperCode().equals(operCodeExt.getOperationCode())) {
                            ListOperationDetail listOperationNew = new ListOperationDetail();
                            BeanUtils.copyProperties(operCodeExt, listOperationNew);
                            listOperationNew.setOperationCode(operationDictRel.getCompOperCode());
                            listOperationNew.setOperationName(operationDictRel.getCompOperName());
                            resultList.add(listOperationNew);
                            break;
                        }
                    }
                }
            } else if ("GL".equals(type)) {
                for (ListOperationDetail operCodeExt : listOperDets) {
                    for (OperationDictRel operationDictRel : operationDictRels) {
                        if (operationDictRel.getCompOperCode().equals(operCodeExt.getOperationCode())) {
                            ListOperationDetail listOperationNew = new ListOperationDetail();
                            BeanUtils.copyProperties(operCodeExt, listOperationNew);
                            listOperationNew.setOperationCode(operationDictRel.getOperCode());
                            listOperationNew.setOperationName(operationDictRel.getOperName());
                            resultList.add(listOperationNew);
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
