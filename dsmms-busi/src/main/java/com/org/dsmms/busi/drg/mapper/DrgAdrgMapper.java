package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.DrgAdrg;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * ADRGMapper接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface DrgAdrgMapper {
    /**
     * 查询ADRG
     *
     * @param drgAdrgId ADRG主键
     * @return ADRG
     */
    public DrgAdrg selectDrgAdrgByDrgAdrgId(Long drgAdrgId);

    /**
     * 查询ADRG列表
     *
     * @param drgAdrg ADRG
     * @return ADRG集合
     */
    public List<DrgAdrg> selectDrgAdrgList(DrgAdrg drgAdrg);

    /**
     * 新增ADRG
     *
     * @param drgAdrg ADRG
     * @return 结果
     */
    public int insertDrgAdrg(DrgAdrg drgAdrg);

    /**
     * 修改ADRG
     *
     * @param drgAdrg ADRG
     * @return 结果
     */
    public int updateDrgAdrg(DrgAdrg drgAdrg);

    /**
     * 删除ADRG
     *
     * @param drgAdrgId ADRG主键
     * @return 结果
     */
    public int deleteDrgAdrgByDrgAdrgId(Long drgAdrgId);

    /**
     * 批量删除ADRG
     *
     * @param drgAdrgIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrgAdrgByDrgAdrgIds(String[] drgAdrgIds);

    /**
     * @description: 获取一级类别编码
     * @Param :
     * @Date: 2023/11/9 22:36
     * @Return: List<String>
     */
    List<String> selectFirstLevelDirectory();

    /**
     * @description: 获取二级编码
     * @Param : firstLevelCode
     * @Date: 2023/11/9 22:41
     * @Return: List<String>
     */
    List<String> selectSecondLevelDirectory(@Param("firstLevelCode") String firstLevelCode);
/**
* @description:获取三级编码
 * @Param : secondLevelCode
* @Date: 2023/11/9 22:42
* @Return: List<String>
*/
    List<String> selectThirdLevelDirectory(@Param("secondLevelCode") String secondLevelCode);
}
