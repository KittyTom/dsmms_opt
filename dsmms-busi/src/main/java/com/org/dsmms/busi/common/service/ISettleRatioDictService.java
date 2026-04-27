package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.SettleRatioDict;
import com.org.dsmms.busi.common.vo.exc.SettleRatioDictExc;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * 结算点值费率Service接口
 *
 * @author Captain
 * @date 2022-11-26
 */
public interface ISettleRatioDictService {
    /**
     * 查询结算点值费率
     *
     * @param settleRatioDictId 结算点值费率主键
     * @return 结算点值费率
     */
    public SettleRatioDict selectSettleRatioDictBySettleRatioDictId(Long settleRatioDictId);

    /**
     * 查询结算点值费率列表
     *
     * @param settleRatioDict 结算点值费率
     * @return 结算点值费率集合
     */
    public List<SettleRatioDict> selectSettleRatioDictList(SettleRatioDict settleRatioDict);

    /**
     * 新增结算点值费率
     *
     * @param settleRatioDict 结算点值费率
     * @return 结果
     */
    public int insertSettleRatioDict(SettleRatioDict settleRatioDict);

    /**
     * 修改结算点值费率
     *
     * @param settleRatioDict 结算点值费率
     * @return 结果
     */
    public int updateSettleRatioDict(SettleRatioDict settleRatioDict);

    /**
     * 批量删除结算点值费率
     *
     * @param settleRatioDictIds 需要删除的结算点值费率主键集合
     * @return 结果
     */
    public int deleteSettleRatioDictBySettleRatioDictIds(String settleRatioDictIds);

    /**
     * 删除结算点值费率信息
     *
     * @param settleRatioDictId 结算点值费率主键
     * @return 结果
     */
    public int deleteSettleRatioDictBySettleRatioDictId(Long settleRatioDictId);

    int insertSettleRatioDicts(List<SettleRatioDict> settleRatioDicts);

    /**
     * @description:点值费率导入接口
     * @Param : url
     * @Param : profile
     * @Date: 2023/7/20 14:19
     * @Return: int
     */
    int readExcel(String url, String profile);

    /**
     * 查询当前点值费率配置
     *
     * @param paramMap
     * @return
     */
    public List<SettleRatioDict> getCurrentSettleRatioDict(Map<String, Object> paramMap);

    List<SettleRatioDictExc> expectRemark(List<SettleRatioDict> settleRatioDicts);

    List<String> selectAllYear();

    /**
     * @description:根据基金类型和结算方式获取点值费率
     * @Param : funcTypeDict
     * @Date: 2023/4/26 15:59
     * @Return: SettleRatioDict
     */
    SettleRatioDict querySettleRatioByFuncType(FuncTypeDict funcTypeDict);

    /**
     * @description:导入点值费率
     * @Param : file
     * @Date: 2023/12/5 21:44
     * @Return: void
     */
    void readExcel2(MultipartFile file);
}
