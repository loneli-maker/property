package com.edu.mapper;

import com.edu.entity.Permission;
import com.edu.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface RoleMapper {
    // 根据角色ID查询权限
    List<Permission> selectPermissionsByRoleId(Long roleId);

    // 查询所有角色
    List<Role> selectAll();
}