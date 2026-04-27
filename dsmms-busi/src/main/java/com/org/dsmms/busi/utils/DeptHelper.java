package com.org.dsmms.busi.utils;





import com.org.dsmms.common.core.domain.entity.SysDeptVo;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-29 22:01
 * @Describe
 */
public class DeptHelper {
    //构建树形结构
    public static List<SysDeptVo> bulidTree(List<SysDeptVo> sysDeptList,Long hospitalId) {
        //创建集合封装最终数据
        List<SysDeptVo> trees = new ArrayList<>();
        //遍历所有菜单集合
        for (SysDeptVo sysDeptVo : sysDeptList) {
            //找到递归入口，parentid=0
            if (sysDeptVo.getParentId().longValue() == hospitalId) {
                trees.add(findChildren(sysDeptVo, sysDeptList));
            }
        }
        return trees;
    }

    //从根节点进行递归查询，查询子节点
    // 判断 id =  parentid是否相同，如果相同是子节点，进行数据封装
    private static SysDeptVo findChildren(SysDeptVo sysDeptVo, List<SysDeptVo> treeNodes) {
        //数据初始化
        sysDeptVo.setChildren(new ArrayList<SysDeptVo>());
        //遍历递归查找
        for (SysDeptVo it : treeNodes) {
            //获取当前菜单id
//            String id = sysMenu.getId();
//            long cid = Long.parseLong(id);
            //获取所有菜单parentid
//            Long parentId = it.getParentId();
            //比对
            if (sysDeptVo.getDeptId().equals(it.getParentId())) {
                if (sysDeptVo.getChildren() == null) {
                    sysDeptVo.setChildren(new ArrayList<>());
                }
                sysDeptVo.getChildren().add(findChildren(it, treeNodes));
            }
        }
        return sysDeptVo;
    }
}
