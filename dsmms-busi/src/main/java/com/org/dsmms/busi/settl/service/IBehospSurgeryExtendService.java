package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BehospSurgeryExtend;

/**
 * 住院手术记录扩展信Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IBehospSurgeryExtendService {
    /**
     * 查询住院手术记录扩展信
     *
     * @param behospSurgeryExtendId 住院手术记录扩展信主键
     * @return 住院手术记录扩展信
     */
    public BehospSurgeryExtend selectBehospSurgeryExtendByBehospSurgeryExtendId(Long behospSurgeryExtendId);

    /**
     * 查询住院手术记录扩展信列表
     *
     * @param behospSurgeryExtend 住院手术记录扩展信
     * @return 住院手术记录扩展信集合
     */
    public List<BehospSurgeryExtend> selectBehospSurgeryExtendList(BehospSurgeryExtend behospSurgeryExtend);

    /**
     * 新增住院手术记录扩展信
     *
     * @param behospSurgeryExtend 住院手术记录扩展信
     * @return 结果
     */
    public int insertBehospSurgeryExtend(BehospSurgeryExtend behospSurgeryExtend);

    /**
     * 修改住院手术记录扩展信
     *
     * @param behospSurgeryExtend 住院手术记录扩展信
     * @return 结果
     */
    public int updateBehospSurgeryExtend(BehospSurgeryExtend behospSurgeryExtend);

    /**
     * 批量删除住院手术记录扩展信
     *
     * @param behospSurgeryExtendIds 需要删除的住院手术记录扩展信主键集合
     * @return 结果
     */
    public int deleteBehospSurgeryExtendByBehospSurgeryExtendIds(String behospSurgeryExtendIds);

    /**
     * 删除住院手术记录扩展信信息
     *
     * @param behospSurgeryExtendId 住院手术记录扩展信主键
     * @return 结果
     */
    public int deleteBehospSurgeryExtendByBehospSurgeryExtendId(Long behospSurgeryExtendId);
}
