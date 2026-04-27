package com.org.dsmms.busi.attr.service.impl;

import com.org.dsmms.busi.attr.constant.SpecConstant;
import com.org.dsmms.busi.attr.domain.AttrSpec;
import com.org.dsmms.busi.attr.domain.AttrValue;
import com.org.dsmms.busi.attr.mapper.AttrSpecMapper;
import com.org.dsmms.busi.attr.service.IAttrSpecService;
import com.org.dsmms.busi.attr.service.IAttrValueService;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 属性配置信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-07
 */
@Service
public class AttrSpecServiceImpl implements IAttrSpecService {
    @Autowired
    private AttrSpecMapper attrSpecMapper;
    @Autowired
    private IAttrValueService attrValueService;

    /**
     * 查询属性配置信息
     *
     * @param attrId 属性配置信息主键
     * @return 属性配置信息
     */
    @Override
    public AttrSpec selectAttrSpecByAttrId(Long attrId) {
        return attrSpecMapper.selectAttrSpecByAttrId(attrId);
    }

    /**
     * 查询属性配置信息列表
     *
     * @param attrSpec 属性配置信息
     * @return 属性配置信息
     */
    @Override
    public List<AttrSpec> selectAttrSpecList(AttrSpec attrSpec) {
        return attrSpecMapper.selectAttrSpecList(attrSpec);
    }

    /**
     * 新增属性配置信息
     *
     * @param attrSpec 属性配置信息
     * @return 结果
     */
    @Override
    public int insertAttrSpec(AttrSpec attrSpec) {
        return attrSpecMapper.insertAttrSpec(attrSpec);
    }

    /**
     * 修改属性配置信息
     *
     * @param attrSpec 属性配置信息
     * @return 结果
     */
    @Override
    public int updateAttrSpec(AttrSpec attrSpec) {
        return attrSpecMapper.updateAttrSpec(attrSpec);
    }

    /**
     * 批量删除属性配置信息
     *
     * @param attrIds 需要删除的属性配置信息主键
     * @return 结果
     */
    @Override
    public int deleteAttrSpecByAttrIds(String attrIds) {
        return attrSpecMapper.deleteAttrSpecByAttrIds(Convert.toStrArray(attrIds));
    }

    /**
     * 删除属性配置信息信息
     *
     * @param attrId 属性配置信息主键
     * @return 结果
     */
    @Override
    public int deleteAttrSpecByAttrId(Long attrId) {
        return attrSpecMapper.deleteAttrSpecByAttrId(attrId);
    }

    @Override
    public String qualityControl(MedicalHomePageVo medicalHomePageVo) {
//        SpecConstant.SpecEnum[] values = SpecConstant.SpecEnum.values();
//        for (SpecConstant.SpecEnum specEnum : values) {
//        }
        //性别
        String patientGender = medicalHomePageVo.getPatientGender();
        AttrSpec attrSpec = attrSpecMapper.selectAttrSpecByAttrId(Long.parseLong("2022012"));
        //判断是否可以为空
        Long isNullable = attrSpec.getIsNullable();
        List<AttrValue> attrValues = attrValueService.selectByAttrId(Long.parseLong("2022012"));

        List<String> names = attrValues.stream().map(model -> {
            return model.getAttrValueName();
        }).collect(Collectors.toList());
            return null;
    }
}
