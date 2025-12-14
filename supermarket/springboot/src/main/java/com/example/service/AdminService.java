package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Admin;
import com.example.mapper.AdminMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Resource
    private AdminMapper adminMapper;

    public void add(Admin admin) {
        if (ObjectUtil.isEmpty(admin.getPassword())) {
            admin.setPassword("123456");
        }
        adminMapper.insert(admin);
    }

    public PageInfo<Admin> selectPage(Integer pageNum, Integer pageSize, Admin admin) {
        PageHelper.startPage(pageNum, pageSize);
        List<Admin> list = adminMapper.selectAll(admin);
        return PageInfo.of(list);
    }


    public void update(Admin admin) {
        adminMapper.updateById(admin);

    }

    public void deleteById(Integer id) {
        adminMapper.deleteById(id);
    }

    public Admin login(Admin admin) {
        Admin dbAdmin = adminMapper.selectByUsernameAndPassword(
                admin.getUsername(),
                admin.getPassword()
        );

        if (dbAdmin == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        return dbAdmin;
    }

    public void updatePassword(Admin admin) {

            // 1. 校验两次密码是否一致
            if (!admin.getNewPassword().equals(admin.getNew2Password())) {
                throw new RuntimeException("两次输入的密码不一致");
            }

            // 2. 根据 id 查数据库中的用户
            Admin dbAdmin = adminMapper.selectById(admin.getId());

            if (dbAdmin == null) {
                throw new RuntimeException("用户不存在");
            }

            // 3. 设置新密码
            dbAdmin.setPassword(admin.getNewPassword());

            // 4. 更新数据库
            adminMapper.updatePassword(dbAdmin);

    }
}
