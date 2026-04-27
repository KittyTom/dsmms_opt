package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MdedrecordsBabyInfo;

import java.util.List;

/**
 * 病案首页新生儿信息Mapper接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface MdedrecordsBabyInfoMapper {
    /**
     * 查询病案首页新生儿信息
     *
     * @param mdedrecordsBabyInfoId 病案首页新生儿信息主键
     * @return 病案首页新生儿信息
     */
    public MdedrecordsBabyInfo selectMdedrecordsBabyInfoByMdedrecordsBabyInfoId(Long mdedrecordsBabyInfoId);

    /**
     * 查询病案首页新生儿信息列表
     *
     * @param mdedrecordsBabyInfo 病案首页新生儿信息
     * @return 病案首页新生儿信息集合
     */
    public List<MdedrecordsBabyInfo> selectMdedrecordsBabyInfoList(MdedrecordsBabyInfo mdedrecordsBabyInfo);

    /**
     * 新增病案首页新生儿信息
     *
     * @param mdedrecordsBabyInfo 病案首页新生儿信息
     * @return 结果
     */
    public int insertMdedrecordsBabyInfo(MdedrecordsBabyInfo mdedrecordsBabyInfo);

    /**
     * 修改病案首页新生儿信息
     *
     * @param mdedrecordsBabyInfo 病案首页新生儿信息
     * @return 结果
     */
    public int updateMdedrecordsBabyInfo(MdedrecordsBabyInfo mdedrecordsBabyInfo);

    /**
     * 删除病案首页新生儿信息
     *
     * @param mdedrecordsBabyInfoId 病案首页新生儿信息主键
     * @return 结果
     */
    public int deleteMdedrecordsBabyInfoByMdedrecordsBabyInfoId(Long mdedrecordsBabyInfoId);

    /**
     * 批量删除病案首页新生儿信息
     *
     * @param mdedrecordsBabyInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsBabyInfoByMdedrecordsBabyInfoIds(String[] mdedrecordsBabyInfoIds);

    /**
     * @description:
     * @Param : mdedrecordsBabyInfo
     * @Date: 2023/9/10 12:08
     * @Return: void
     */
    void updateMdedrecordsBabyInfoByAdmission(MdedrecordsBabyInfo mdedrecordsBabyInfo);

    /**
     * @description:删除新生儿通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:44
     * @Return: void
     */
    void deleteMdedrecordsBabyInfoByAdmissionNo(String admissionNo);
}
