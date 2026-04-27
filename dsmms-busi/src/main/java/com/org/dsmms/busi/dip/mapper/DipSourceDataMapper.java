package com.org.dsmms.busi.dip.mapper;

import java.util.List;

import com.org.dsmms.busi.dip.domain.DipSourceData;
import org.apache.ibatis.annotations.Param;

/**
 * DIP分组案例数据Mapper接口
 *
 * @author Captain
 * @date 2022-11-11
 */
public interface DipSourceDataMapper {
    /**
     * 查询DIP分组案例数据
     *
     * @param dipSourceDataId DIP分组案例数据主键
     * @return DIP分组案例数据
     */
    public DipSourceData selectDipSourceDataByDipSourceDataId(Long dipSourceDataId);

    /**
     * 查询DIP分组案例数据列表
     *
     * @param dipSourceData DIP分组案例数据
     * @return DIP分组案例数据集合
     */
    public List<DipSourceData> selectDipSourceDataList(DipSourceData dipSourceData);

    /**
     * 新增DIP分组案例数据
     *
     * @param dipSourceData DIP分组案例数据
     * @return 结果
     */
    public int insertDipSourceData(DipSourceData dipSourceData);

    /**
     * 修改DIP分组案例数据
     *
     * @param dipSourceData DIP分组案例数据
     * @return 结果
     */
    public int updateDipSourceData(DipSourceData dipSourceData);

    /**
     * 删除DIP分组案例数据
     *
     * @param dipSourceDataId DIP分组案例数据主键
     * @return 结果
     */
    public int deleteDipSourceDataByDipSourceDataId(Long dipSourceDataId);

    /**
     * 批量删除DIP分组案例数据
     *
     * @param dipSourceDataIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDipSourceDataByDipSourceDataIds(String[] dipSourceDataIds);

    DipSourceData selectBySerialNo(@Param("serialNo") String serialNo);
}
