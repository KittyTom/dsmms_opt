package com.org.dsmms.busi.attr.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.attr.domain.AttrValue;
import com.org.dsmms.busi.attr.mapper.AttrValueMapper;
import com.org.dsmms.busi.attr.service.IAttrValueService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 属性取值范围Service业务层处理
 *
 * @author Captain
 * @date 2022-11-07
 */
@Service
public class AttrValueServiceImpl implements IAttrValueService {
    @Autowired
    private AttrValueMapper attrValueMapper;

    /**
     * 查询属性取值范围
     *
     * @param attrValueId 属性取值范围主键
     * @return 属性取值范围
     */
    @Override
    public AttrValue selectAttrValueByAttrValueId(Long attrValueId) {
        return attrValueMapper.selectAttrValueByAttrValueId(attrValueId);
    }

    /**
     * 查询属性取值范围列表
     *
     * @param attrValue 属性取值范围
     * @return 属性取值范围
     */
    @Override
    public List<AttrValue> selectAttrValueList(AttrValue attrValue) {
        return attrValueMapper.selectAttrValueList(attrValue);
    }

    /**
     * 新增属性取值范围
     *
     * @param attrValue 属性取值范围
     * @return 结果
     */
    @Override
    public int insertAttrValue(AttrValue attrValue) {
        return attrValueMapper.insertAttrValue(attrValue);
    }

    /**
     * 修改属性取值范围
     *
     * @param attrValue 属性取值范围
     * @return 结果
     */
    @Override
    public int updateAttrValue(AttrValue attrValue) {
        return attrValueMapper.updateAttrValue(attrValue);
    }

    /**
     * 批量删除属性取值范围
     *
     * @param attrValueIds 需要删除的属性取值范围主键
     * @return 结果
     */
    @Override
    public int deleteAttrValueByAttrValueIds(String attrValueIds) {
        return attrValueMapper.deleteAttrValueByAttrValueIds(Convert.toStrArray(attrValueIds));
    }

    /**
     * 删除属性取值范围信息
     *
     * @param attrValueId 属性取值范围主键
     * @return 结果
     */
    @Override
    public int deleteAttrValueByAttrValueId(Long attrValueId) {
        return attrValueMapper.deleteAttrValueByAttrValueId(attrValueId);
    }

    @Override
    public List<AttrValue> selectByAttrId(Long attrId) {
        List<AttrValue> attrValues = attrValueMapper.selectAttrValueByAttrId(attrId);
        return attrValues;
    }

    @Override
    public List<AttrValue> selectBykeshi() {

        return attrValueMapper.selectBykeshi();
    }

    @Override
    public List<AttrValue> selectAttrValuesByAttrId(Long attrId) {
        AttrValue attrValue = new AttrValue();
        attrValue.setAttrId(attrId);
        attrValue.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        return attrValueMapper.selectAttrValueList(attrValue);
    }

    @Override
    public String findAttrValueName(List<AttrValue> attrValues, String hiSetlLv) {
        if (hiSetlLv != null) {
            for (AttrValue attrValue : attrValues) {
                if (attrValue.getAttrValue().equals(hiSetlLv)) {
                    return attrValue.getAttrValueName();
                }
            }
        }
        return hiSetlLv;
    }

    @Override
    public String findAttrValue(List<AttrValue> attrValues, String valueName) {
        for (AttrValue attrValue : attrValues) {
            if (attrValue.getAttrValueName().equals(valueName)) {
                return attrValue.getAttrValue();
            }
        }
        return valueName;
    }

    @Override
    public String selectInsurAndOprCode(String name) {
        return attrValueMapper.selectInsurAndOprCode(name);
    }
}
