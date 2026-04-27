package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MdedrecordsIcu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 病案首页重症信息Mapper接口
 *
 * @author Captain
 * @date 2023-01-08
 */
public interface MdedrecordsIcuMapper {
    /**
     * 查询病案首页重症信息
     *
     * @param mdedrecordsIcuId 病案首页重症信息主键
     * @return 病案首页重症信息
     */
    public MdedrecordsIcu selectMdedrecordsIcuByMdedrecordsIcuId(Long mdedrecordsIcuId);

    /**
     * 查询病案首页重症信息列表
     *
     * @param mdedrecordsIcu 病案首页重症信息
     * @return 病案首页重症信息集合
     */
    public List<MdedrecordsIcu> selectMdedrecordsIcuList(MdedrecordsIcu mdedrecordsIcu);

    /**
     * 新增病案首页重症信息
     *
     * @param mdedrecordsIcu 病案首页重症信息
     * @return 结果
     */
    public int insertMdedrecordsIcu(MdedrecordsIcu mdedrecordsIcu);

    /**
     * 修改病案首页重症信息
     *
     * @param mdedrecordsIcu 病案首页重症信息
     * @return 结果
     */
    public int updateMdedrecordsIcu(MdedrecordsIcu mdedrecordsIcu);

    /**
     * 删除病案首页重症信息
     *
     * @param mdedrecordsIcuId 病案首页重症信息主键
     * @return 结果
     */
    public int deleteMdedrecordsIcuByMdedrecordsIcuId(Long mdedrecordsIcuId);

    /**
     * 批量删除病案首页重症信息
     *
     * @param mdedrecordsIcuIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsIcuByMdedrecordsIcuIds(String[] mdedrecordsIcuIds);

    void deleteMdedrecordsIcuByMedicalHomePageId(@Param("medicalHomePageId") Long medicalHomePageId);
/**
* @description:删除iCU重症信息通过清单流水号
* @Param : admissionNo
* @Date: 2023/10/14 23:46
* @Return: void
*/
    void deleteMdedrecordsIcuByAdmissionNo(String admissionNo);
}
