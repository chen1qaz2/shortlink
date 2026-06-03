package com.nageoffer.shortlink.admin.service;

// 用户接口层


import com.baomidou.mybatisplus.extension.service.IService;
import com.nageoffer.shortlink.admin.dao.entity.UserDO;
import com.nageoffer.shortlink.admin.dto.req.UserRegisterReqDTO;
import com.nageoffer.shortlink.admin.dto.resp.UserRespDTO;

public interface UserService extends IService<UserDO> {

    //根据用户名查询用户信息
    UserRespDTO getUserByUsername(String username);


    //查询用户名是否存在，存在返回true，不存在返回false
    Boolean hasUsername(String username);


    // requestParam 注册用户请求参数
    void register(UserRegisterReqDTO requestParam);

}
