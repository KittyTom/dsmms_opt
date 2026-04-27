package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BehospNurse;

/**
 * 住院护理记录Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IBehospNurseService {
    /**
     * 查询住院护理记录
     *
     * @param behospNurseId 住院护理记录主键
     * @return 住院护理记录
     */
    public BehospNurse selectBehospNurseByBehospNurseId(Long behospNurseId);

    /**
     * 查询住院护理记录列表
     *
     * @param behospNurse 住院护理记录
     * @return 住院护理记录集合
     */
    public List<BehospNurse> selectBehospNurseList(BehospNurse behospNurse);

    /**
     * 新增住院护理记录
     *
     * @param behospNurse 住院护理记录
     * @return 结果
     */
    public int insertBehospNurse(BehospNurse behospNurse);

    /**
     * 修改住院护理记录
     *
     * @param behospNurse 住院护理记录
     * @return 结果
     */
    public int updateBehospNurse(BehospNurse behospNurse);

    /**
     * 批量删除住院护理记录
     *
     * @param behospNurseIds 需要删除的住院护理记录主键集合
     * @return 结果
     */
    public int deleteBehospNurseByBehospNurseIds(String behospNurseIds);

    /**
     * 删除住院护理记录信息
     *
     * @param behospNurseId 住院护理记录主键
     * @return 结果
     */
    public int deleteBehospNurseByBehospNurseId(Long behospNurseId);
}
