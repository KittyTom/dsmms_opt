package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.GrouperCalcInfo;
import com.org.dsmms.busi.common.domain.GrouperCalcInfoVo;
import com.org.dsmms.busi.common.vo.exc.GrouperCalcInfoExcVo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 分组类型计算配置Service接口
 *
 * @author Captain
 * @date 2022-11-23
 */
public interface IGrouperCalcInfoService {
    /**
     * 查询分组类型计算配置
     *
     * @param grouperCalcInfoId 分组类型计算配置主键
     * @return 分组类型计算配置
     */
    public GrouperCalcInfo selectGrouperCalcInfoByGrouperCalcInfoId(Long grouperCalcInfoId);

    /**
     * 查询分组类型计算配置列表
     *
     * @param grouperCalcInfo 分组类型计算配置
     * @return 分组类型计算配置集合
     */
    public List<GrouperCalcInfo> selectGrouperCalcInfoList(GrouperCalcInfo grouperCalcInfo);

    /**
     * 新增分组类型计算配置
     *
     * @param grouperCalcInfo 分组类型计算配置
     * @return 结果
     */
    public int insertGrouperCalcInfo(GrouperCalcInfo grouperCalcInfo);

    /**
     * 修改分组类型计算配置
     *
     * @param grouperCalcInfo 分组类型计算配置
     * @return 结果
     */
    public int updateGrouperCalcInfo(GrouperCalcInfo grouperCalcInfo);

    /**
     * 批量删除分组类型计算配置
     *
     * @param grouperCalcInfoIds 需要删除的分组类型计算配置主键集合
     * @return 结果
     */
    public int deleteGrouperCalcInfoByGrouperCalcInfoIds(String grouperCalcInfoIds);

    /**
     * 删除分组类型计算配置信息
     *
     * @param grouperCalcInfoId 分组类型计算配置主键
     * @return 结果
     */
    public int deleteGrouperCalcInfoByGrouperCalcInfoId(Long grouperCalcInfoId);

    List<GrouperCalcInfo> selectGrouperCalcInfoByGrouperDictId(Long grouperDictId);

    GrouperCalcInfo selectGrouperCalcInfoByGrouperDictCode(String grouperDictCode);

    List<GrouperCalcInfo> selectGroupBySettleCode(String settleCode);

    /**
     * @description:查询分组类型配置
     * @Param : settleDictCode
     * @Date: 2023/8/22 15:49
     * @Return: GrouperCalcInfoVo
     */
    GrouperCalcInfoVo selectGrouperCalcInfoListBySettleDictCode(String settleDictCode);

    /**
     * @description:修改分组类型配置
     * @Param : grouperCalcInfoVo
     * @Date: 2023/8/24 13:54
     * @Return: void
     */
    void updateGrouperCalcInfoByGrouperCalcInfoVo(GrouperCalcInfoVo grouperCalcInfoVo);

    /**
     * @description:去除多余字段
     * @Param : null
     * @Date: 2023/8/22 15:48
     * @Return: null
     */
    GrouperCalcInfoExcVo exceptRemark(GrouperCalcInfoVo grouperCalcInfoVo);

    /**
     * @description:上传导入按项目实际支付病种
     * @Param : url
     * @Date: 2023/8/25 16:05
     * @Return: void
     */
    void uploadGrouperCalcInfos(String url);

    /**
     * @description:导入据实支付——新
     * @Param : file
     * @Date: 2023/12/5 21:42
     * @Return: void
     */
    void uploadGrouperCalcInfos2(MultipartFile file);
}
