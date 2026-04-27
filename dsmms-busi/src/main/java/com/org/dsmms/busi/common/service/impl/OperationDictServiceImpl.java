package com.org.dsmms.busi.common.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.org.dsmms.busi.common.vo.exc.OperationDictExc;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.common.mapper.OperationDictMapper;
import com.org.dsmms.busi.common.domain.OperationDict;
import com.org.dsmms.busi.common.service.IOperationDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;

/**
 * 手术编码对照Service业务层处理
 *
 * @author Captain
 * @date 2022-11-19
 */
@Service
public class OperationDictServiceImpl implements IOperationDictService {
    @Resource
    private OperationDictMapper operationDictMapper;

    /**
     * 查询手术编码对照
     *
     * @param operationDictId 手术编码对照主键
     * @return 手术编码对照
     */
    @Override
    public OperationDict selectOperationDictByOperationDictId(Long operationDictId) {
        return operationDictMapper.selectOperationDictByOperationDictId(operationDictId);
    }

    /**
     * 查询手术编码对照列表
     *
     * @param operationDict 手术编码对照
     * @return 手术编码对照
     */
    @Override
    public List<OperationDict> selectOperationDictList(OperationDict operationDict) {
        return operationDictMapper.selectOperationDictList(operationDict);
    }

    /**
     * 新增手术编码对照
     *
     * @param operationDict 手术编码对照
     * @return 结果
     */
    @Override
    public int insertOperationDict(OperationDict operationDict) {
        return operationDictMapper.insertOperationDict(operationDict);
    }

    /**
     * 修改手术编码对照
     *
     * @param operationDict 手术编码对照
     * @return 结果
     */
    @Override
    public int updateOperationDict(OperationDict operationDict) {
        return operationDictMapper.updateOperationDict(operationDict);
    }

    /**
     * 批量删除手术编码对照
     *
     * @param operationDictIds 需要删除的手术编码对照主键
     * @return 结果
     */
    @Override
    public int deleteOperationDictByOperationDictIds(String operationDictIds) {
        return operationDictMapper.deleteOperationDictByOperationDictIds(Convert.toStrArray(operationDictIds));
    }

    /**
     * 删除手术编码对照信息
     *
     * @param operationDictId 手术编码对照主键
     * @return 结果
     */
    @Override
    public int deleteOperationDictByOperationDictId(Long operationDictId) {
        return operationDictMapper.deleteOperationDictByOperationDictId(operationDictId);
    }

    @Override
    public List<OperationDict> queryByCodeAndName(String operCodes) {
        List<OperationDict> operationDicts = new ArrayList<>();
        if (!ObjectUtils.isEmpty(operCodes)) {
            String[] operCodeList = operCodes.split(",");
            operationDicts = operationDictMapper.selectByOperCodeList(operCodeList);
        }
        return operationDicts;
    }

    @Override
    public void updateOperationDictByCodeAndName(OperationDict operationDict) {

        operationDictMapper.updateOperationDictByCodeAndName(operationDict.getOperationCode(), operationDict.getOperationName());
    }

    @Override
    public Map<String, Boolean> getBZMap() {
        OperationDict operationDict = new OperationDict();
        operationDict.setOperTypeCode("标准手术集");
        operationDict.setDataVersionCode("1100");
        List<OperationDict> operationDicts = operationDictMapper.selectOperationDictList(operationDict);
        Map<String, Boolean> BZSS_map = new HashMap<>();
        for (OperationDict operationDict1 : operationDicts) {
            BZSS_map.put(operationDict1.getOperationCode(), true);
        }
        return BZSS_map;
    }

    @Override
    public List<OperationDictExc> expectRemark(List<OperationDict> operationDictList) {
        List<OperationDictExc> operationDictExcs = new ArrayList<>();
        if (operationDictList.size() > 0) {
            for (OperationDict operationDict : operationDictList) {
                OperationDictExc operationDictExc = new OperationDictExc();
                BeanUtils.copyProperties(operationDict, operationDictExc);
                operationDictExcs.add(operationDictExc);
            }
        }
        return operationDictExcs;
    }
}
