package com.org.dsmms.common.core.domain.entity;

/**
 * @author 不知名小卒
 * @create 2023-02-08 17:01
 * @Describe
 */
/**
 * Copyright 2023 bejson.com
 */
import java.util.List;

/**
 * Auto-generated: 2023-02-08 17:1:0
 *
 * @author bejson.com (i@bejson.com)
 * @website http://www.bejson.com/java2pojo/
 */
public class SysMenuVo {

    private String icon;
    private Long menuId;
    private String menuName;
    private String menuType;
    private String orderNum;
    private int parentId;
    private List<Children> children;
    public void setIcon(String icon) {
        this.icon = icon;
    }
    public String getIcon() {
        return icon;
    }

    public Long getMenuId() {
        return menuId;
    }

    public void setMenuId(Long menuId) {
        this.menuId = menuId;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }
    public String getMenuName() {
        return menuName;
    }

    public void setMenuType(String menuType) {
        this.menuType = menuType;
    }
    public String getMenuType() {
        return menuType;
    }

    public void setOrderNum(String orderNum) {
        this.orderNum = orderNum;
    }
    public String getOrderNum() {
        return orderNum;
    }

    public void setParentId(int parentId) {
        this.parentId = parentId;
    }
    public int getParentId() {
        return parentId;
    }

    public void setChildren(List<Children> children) {
        this.children = children;
    }
    public List<Children> getChildren() {
        return children;
    }

}
