package com.org.dsmms.busi.attr.service.impl;

import com.org.dsmms.busi.attr.domain.AttrRestrictValue;
import com.org.dsmms.busi.attr.mapper.AttrRestrictValueMapper;
import com.org.dsmms.busi.attr.service.IAttrRestrictValueService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 描述一个属性的属性值的范围Service业务层处理
 *
 * @author Captain
 * @date 2022-11-07
 */
@Service
public class AttrRestrictValueServiceImpl implements IAttrRestrictValueService {
    @Autowired
    private AttrRestrictValueMapper attrRestrictValueMapper;

    /**
     * 查询描述一个属性的属性值的范围
     *
     * @param restrictValueId 描述一个属性的属性值的范围主键
     * @return 描述一个属性的属性值的范围
     */
    @Override
    public AttrRestrictValue selectAttrRestrictValueByRestrictValueId(Long restrictValueId) {
        return attrRestrictValueMapper.selectAttrRestrictValueByRestrictValueId(restrictValueId);
    }

    /**
     * 查询描述一个属性的属性值的范围列表
     *
     * @param attrRestrictValue 描述一个属性的属性值的范围
     * @return 描述一个属性的属性值的范围
     */
    @Override
    public List<AttrRestrictValue> selectAttrRestrictValueList(AttrRestrictValue attrRestrictValue) {
        return attrRestrictValueMapper.selectAttrRestrictValueList(attrRestrictValue);
    }

    /**
     * 新增描述一个属性的属性值的范围
     *
     * @param attrRestrictValue 描述一个属性的属性值的范围
     * @return 结果
     */
    @Override
    public int insertAttrRestrictValue(AttrRestrictValue attrRestrictValue) {
        return attrRestrictValueMapper.insertAttrRestrictValue(attrRestrictValue);
    }

    /**
     * 修改描述一个属性的属性值的范围
     *
     * @param attrRestrictValue 描述一个属性的属性值的范围
     * @return 结果
     */
    @Override
    public int updateAttrRestrictValue(AttrRestrictValue attrRestrictValue) {
        return attrRestrictValueMapper.updateAttrRestrictValue(attrRestrictValue);
    }

    /**
     * 批量删除描述一个属性的属性值的范围
     *
     * @param restrictValueIds 需要删除的描述一个属性的属性值的范围主键
     * @return 结果
     */
    @Override
    public int deleteAttrRestrictValueByRestrictValueIds(String restrictValueIds) {
        return attrRestrictValueMapper.deleteAttrRestrictValueByRestrictValueIds(Convert.toStrArray(restrictValueIds));
    }

    /**
     * 删除描述一个属性的属性值的范围信息
     *
     * @param restrictValueId 描述一个属性的属性值的范围主键
     * @return 结果
     */
    @Override
    public int deleteAttrRestrictValueByRestrictValueId(Long restrictValueId) {
        return attrRestrictValueMapper.deleteAttrRestrictValueByRestrictValueId(restrictValueId);
    }
}
