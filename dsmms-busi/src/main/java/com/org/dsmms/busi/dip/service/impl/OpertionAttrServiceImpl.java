package com.org.dsmms.busi.dip.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.dip.mapper.OpertionAttrMapper;
import com.org.dsmms.busi.dip.domain.OpertionAttr;
import com.org.dsmms.busi.dip.service.IOpertionAttrService;
import com.org.dsmms.common.core.text.Convert;

import javax.annotation.Resource;

/**
 * DIP操作属性Service业务层处理
 *
 * @author Captain
 * @date 2022-11-11
 */
@Service
public class OpertionAttrServiceImpl implements IOpertionAttrService {
    @Resource
    private OpertionAttrMapper opertionAttrMapper;

    /**
     * 查询DIP操作属性
     *
     * @param opertionAttrId DIP操作属性主键
     * @return DIP操作属性
     */
    @Override
    public OpertionAttr selectOpertionAttrByOpertionAttrId(Long opertionAttrId) {
        return opertionAttrMapper.selectOpertionAttrByOpertionAttrId(opertionAttrId);
    }

    /**
     * 查询DIP操作属性列表
     *
     * @param opertionAttr DIP操作属性
     * @return DIP操作属性
     */
    @Override
    public List<OpertionAttr> selectOpertionAttrList(OpertionAttr opertionAttr) {
        return opertionAttrMapper.selectOpertionAttrList(opertionAttr);
    }

    /**
     * 新增DIP操作属性
     *
     * @param opertionAttr DIP操作属性
     * @return 结果
     */
    @Override
    public int insertOpertionAttr(OpertionAttr opertionAttr) {
        return opertionAttrMapper.insertOpertionAttr(opertionAttr);
    }

    /**
     * 修改DIP操作属性
     *
     * @param opertionAttr DIP操作属性
     * @return 结果
     */
    @Override
    public int updateOpertionAttr(OpertionAttr opertionAttr) {
        return opertionAttrMapper.updateOpertionAttr(opertionAttr);
    }

    /**
     * 批量删除DIP操作属性
     *
     * @param opertionAttrIds 需要删除的DIP操作属性主键
     * @return 结果
     */
    @Override
    public int deleteOpertionAttrByOpertionAttrIds(String opertionAttrIds) {
        return opertionAttrMapper.deleteOpertionAttrByOpertionAttrIds(Convert.toStrArray(opertionAttrIds));
    }

    /**
     * 删除DIP操作属性信息
     *
     * @param opertionAttrId DIP操作属性主键
     * @return 结果
     */
    @Override
    public int deleteOpertionAttrByOpertionAttrId(Long opertionAttrId) {
        return opertionAttrMapper.deleteOpertionAttrByOpertionAttrId(opertionAttrId);
    }

    @Override
    public OpertionAttr selectByOperCode(String operCode) {
       OpertionAttr opertionAttr=opertionAttrMapper.selectByOperCode(operCode);
        return opertionAttr;
    }
}
