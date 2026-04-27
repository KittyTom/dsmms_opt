package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.OperationDict;
import com.org.dsmms.busi.common.domain.OperationDictRel;
import com.org.dsmms.busi.homepage.domain.ListOperationDetail;

import java.util.List;

/**
 * 手术编码对照关系Service接口
 *
 * @author Captain
 * @date 2023-04-25
 */
public interface IOperationDictRelService {
    /**
     * 查询手术编码对照关系
     *
     * @param operationDictRelId 手术编码对照关系主键
     * @return 手术编码对照关系
     */
    public OperationDictRel selectOperationDictRelByOperationDictRelId(Long operationDictRelId);

    /**
     * 查询手术编码对照关系列表
     *
     * @param operationDictRel 手术编码对照关系
     * @return 手术编码对照关系集合
     */
    public List<OperationDictRel> selectOperationDictRelList(OperationDictRel operationDictRel);

    /**
     * 新增手术编码对照关系
     *
     * @param operationDictRel 手术编码对照关系
     * @return 结果
     */
    public int insertOperationDictRel(OperationDictRel operationDictRel);

    /**
     * 修改手术编码对照关系
     *
     * @param operationDictRel 手术编码对照关系
     * @return 结果
     */
    public int updateOperationDictRel(OperationDictRel operationDictRel);

    /**
     * 批量删除手术编码对照关系
     *
     * @param operationDictRelIds 需要删除的手术编码对照关系主键集合
     * @return 结果
     */
    public int deleteOperationDictRelByOperationDictRelIds(String operationDictRelIds);

    /**
     * 删除手术编码对照关系信息
     *
     * @param operationDictRelId 手术编码对照关系主键
     * @return 结果
     */
    public int deleteOperationDictRelByOperationDictRelId(Long operationDictRelId);

    //通过手术编码查询对照

    /**
     * @description:
     * @Param : operCodes
     * @Param : type   值为 All,YB,GL 分别对应获取所有，医保，国临版本
     * @Date: 2023/4/26 14:30
     * @Return: List<OperationDict>
     */
    List<OperationDict> queryByCodeAndName(String operCodes, String type);

    /**
     * @description: 手术部分替换版本
     * @Param : listOperDets
     * @Param : type
     * @Date: 2023/9/8 17:07
     * @Return: List<ListOperationDetail>
     */
    List<ListOperationDetail> dealOperYBAndGL(List<ListOperationDetail> listOperDets, String type);
}
