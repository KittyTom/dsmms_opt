package com.org.dsmms.busi.utils;

/**
 * @author 不知名小卒
 * @create 2022-12-22 16:28
 * @Describe
 */

import com.org.dsmms.common.core.domain.vo.exc.SysMenuExc;


import java.util.ArrayList;
import java.util.List;

public class MenuHelper {

    //构建树形结构
    public static List<SysMenuExc> bulidTree(List<SysMenuExc> SysMenuExcList) {
        //创建集合封装最终数据
        List<SysMenuExc> trees = new ArrayList<>();
        //遍历所有菜单集合
        for (SysMenuExc SysMenuExc : SysMenuExcList) {
            //找到递归入口，parentid=0
            if (SysMenuExc.getParentId().longValue() == 0) {
                trees.add(findChildren(SysMenuExc, SysMenuExcList));
            }
        }
        return trees;
    }

    //从根节点进行递归查询，查询子节点
    // 判断 id =  parentid是否相同，如果相同是子节点，进行数据封装
    private static SysMenuExc findChildren(SysMenuExc SysMenuExc, List<SysMenuExc> treeNodes) {
        //数据初始化
        SysMenuExc.setChildren(new ArrayList<SysMenuExc>());
        //遍历递归查找
        for (SysMenuExc it : treeNodes) {
            //获取当前菜单id
//            String id = SysMenuExc.getId();
//            long cid = Long.parseLong(id);
            //获取所有菜单parentid
//            Long parentId = it.getParentId();
            //比对
            if (SysMenuExc.getMenuId().equals(it.getParentId())) {
                if (SysMenuExc.getChildren() == null) {
                    SysMenuExc.setChildren(new ArrayList<>());
                }
                SysMenuExc.getChildren().add(findChildren(it, treeNodes));
            }
        }
        return SysMenuExc;
    }

}
