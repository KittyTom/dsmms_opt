package com.org.dsmms.busi.trans.service;

import com.org.dsmms.busi.trans.domain.TransDataSource;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 导入数据预处理主Service接口
 *
 * @author Captain
 * @date 2023-01-01
 */
public interface ITransDataSourceService {
    /**
     * 查询导入数据预处理主
     *
     * @param transDataSourceId 导入数据预处理主主键
     * @return 导入数据预处理主
     */
    public TransDataSource selectTransDataSourceByTransDataSourceId(Long transDataSourceId);

    /**
     * 查询导入数据预处理主列表
     *
     * @param transDataSource 导入数据预处理主
     * @return 导入数据预处理主集合
     */
    public List<TransDataSource> selectTransDataSourceList(TransDataSource transDataSource);

    /**
     * 新增导入数据预处理主
     *
     * @param transDataSource 导入数据预处理主
     * @return 结果
     */
    public int insertTransDataSource(TransDataSource transDataSource);

    /**
     * 修改导入数据预处理主
     *
     * @param transDataSource 导入数据预处理主
     * @return 结果
     */
    public int updateTransDataSource(TransDataSource transDataSource);

    /**
     * 批量删除导入数据预处理主
     *
     * @param transDataSourceIds 需要删除的导入数据预处理主主键集合
     * @return 结果
     */
    public int deleteTransDataSourceByTransDataSourceIds(String transDataSourceIds);

    /**
     * 删除导入数据预处理主信息
     *
     * @param transDataSourceId 导入数据预处理主主键
     * @return 结果
     */
    public int deleteTransDataSourceByTransDataSourceId(Long transDataSourceId);

    /**
     * 导入综合数据
     *
     * @param dataListMap
     * @return
     */
    public int insertMulitTransDataSource(Map<String, List<Map<String, String>>> dataListMap);

    /**
     * 导入综合数据-使用单个扩展表
     *
     * @param dataListMap
     * @return
     */
    public int insertMulitTransDataSourceSingleExtend(Map<String, List<Map<String, String>>> dataListMap);

    /**
     * 将导入数据转换为MedicalHomePage数据，给异步调用的任务
     *
     * @param transDataSourceId
     * @param transType
     * @return
     */
    public Map<String, String> transDataToHomePageForTask(Long transDataSourceId, String transType);

    /**
     * 将导入数据转换为MedicalHomePage数据
     *
     * @param transDataSource
     * @return
     */
    public Map<String, String> transDataToHomePage(TransDataSource transDataSource, String transType);

    /**
     * 将导入数据转换为MedicalHomePage数据单个独立服务
     *
     * @param transDataSource
     * @return
     */
    public Map<String, String> transDataToHomePageSingle(TransDataSource transDataSource, String transType);

    /**
     * @description: 导入病案首页综合数据使用单个扩展表
     * @Param : dataListMap
     * @Date: 2023/4/21 16:11
     * @Return: int
     */
    int insertMulitTransDataSourceSingleExtendHomepageUse(Map<String, List<Map<String, String>>> dataListMap);

    /**
     * @description: 将导入数据转换为MedicalHomePage数据单个独立服务病案首页用
     * @Param : transDataSource
     * @Param : transType
     * @Date: 2023/4/23 17:07
     * @Return: Map<String, String>
     */
    public Map<String, String> transDataToHomePageSingleHomepageUse(TransDataSource transDataSource, String transType);

    /**
     * @description: 将导入数据转换为MedicalHomePage数据病案首页用
     * @Param : transDataSource
     * @Param : transType
     * @Date: 2023/4/23 17:09
     * @Return: Map<String, String>
     */
    public Map<String, String> transDataToHomePageHomepageUse(TransDataSource transDataSource, String transType);

    /**
     * @description: 批量导入列表用
     * @Param : transDataSource
     * @Param : transType
     * @Date: 2023/4/23 17:09
     * @Return: Map<String, String>
     */

    int insertMulitTransDataSourceSingleExtendHomepageListUse(Map<String, List<Map<String, String>>> dataListMap);

    /**
     * 转化kc表的数据到基础模型
     *
     * @param id
     * @return
     */
    public int addTransKCDataSingle(Long id);

    /**
     * 异步处理转换kc表数据服务
     *
     * @return
     */
    public void doTransKCDataService(int dealNum);

    /**
     * @description:异步处理转换清单部分数据
     * @Param : dealNum
     * @Date: 2023/7/17 9:21
     * @Return: void
     */
    void doTransSettleDataService(Integer dealNum, String transTaskId, String medicalType);

    /**
     * @description:将导入数据转换为MedicalHomePage数据，给异步调用的任务(首页用)
     * @Param : dataKeyLongHome
     * @Param : transType
     * @Date: 2023/7/17 14:06
     * @Return: void
     */
    void transDataToHomePageHomepageUseForTask(Long transDataSourceId, String transType);

    /**
     * @description:所有科室代码
     * @Param : deptCodes
     * @Date: 2023/8/1 16:47
     * @Return: void
     */
    void dealDeptExists(Set<String> deptCodes);

    /**
     * @description: kc数据导入transData
     * @Param : dataListMap
     * @Date: 2023/8/8 16:42
     * @Return: int
     */
    int insertMulitTransDataSourceSingleExtendKcUse(Map<String, List<Map<String, String>>> dataListMap);
    /**
    * @description:将导入数据转换为MedicalHomePage KC用
     * @Param : transDataSource
     * @Param : transType
    * @Date: 2023/8/9 14:36
    * @Return: Map<String,String>
    */
    public Map<String, String> transDataToHomePageKcUse(TransDataSource transDataSource, String transType);
    /**
     * 转化n401表的数据到基础模型
     *
     * @param id
     * @return
     */
    public int addTransN401DataSingle(Long id);

}
