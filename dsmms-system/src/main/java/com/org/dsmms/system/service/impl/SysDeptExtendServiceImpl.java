package com.org.dsmms.system.service.impl;

import com.org.dsmms.common.core.domain.entity.SysDeptExtend;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.system.mapper.SysDeptExtendMapper;
import com.org.dsmms.system.service.ISysDeptExtendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 部门扩展信息Service业务层处理
 *
 * @author Captain
 * @date 2022-12-31
 */
@Service
public class SysDeptExtendServiceImpl implements ISysDeptExtendService {
    @Autowired
    private SysDeptExtendMapper sysDeptExtendMapper;

    /**
     * 查询部门扩展信息
     *
     * @param sysDeptExtendId 部门扩展信息主键
     * @return 部门扩展信息
     */
    @Override
    public SysDeptExtend selectSysDeptExtendBySysDeptExtendId(Long sysDeptExtendId) {
        return sysDeptExtendMapper.selectSysDeptExtendBySysDeptExtendId(sysDeptExtendId);
    }

    /**
     * 查询部门扩展信息列表
     *
     * @param sysDeptExtend 部门扩展信息
     * @return 部门扩展信息
     */
    @Override
    public List<SysDeptExtend> selectSysDeptExtendList(SysDeptExtend sysDeptExtend) {
        return sysDeptExtendMapper.selectSysDeptExtendList(sysDeptExtend);
    }

    /**
     * 新增部门扩展信息
     *
     * @param sysDeptExtend 部门扩展信息
     * @return 结果
     */
    @Override
    public int insertSysDeptExtend(SysDeptExtend sysDeptExtend) {
        return sysDeptExtendMapper.insertSysDeptExtend(sysDeptExtend);
    }

    /**
     * 修改部门扩展信息
     *
     * @param sysDeptExtend 部门扩展信息
     * @return 结果
     */
    @Override
    public int updateSysDeptExtend(SysDeptExtend sysDeptExtend) {
        return sysDeptExtendMapper.updateSysDeptExtend(sysDeptExtend);
    }

    /**
     * 批量删除部门扩展信息
     *
     * @param sysDeptExtendIds 需要删除的部门扩展信息主键
     * @return 结果
     */
    @Override
    public int deleteSysDeptExtendBySysDeptExtendIds(String sysDeptExtendIds) {
        return sysDeptExtendMapper.deleteSysDeptExtendBySysDeptExtendIds(Convert.toStrArray(sysDeptExtendIds));
    }

    /**
     * 删除部门扩展信息信息
     *
     * @param sysDeptExtendId 部门扩展信息主键
     * @return 结果
     */
    @Override
    public int deleteSysDeptExtendBySysDeptExtendId(Long sysDeptExtendId) {
        return sysDeptExtendMapper.deleteSysDeptExtendBySysDeptExtendId(sysDeptExtendId);
    }

    @Override
    public void deleteSysDeptExtendBySysDeptId(Long deptId) {
        sysDeptExtendMapper.deleteSysDeptExtendBySysDeptId(deptId);
    }
}
