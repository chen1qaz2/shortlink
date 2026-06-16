package com.nageoffer.shortlink.admin.remote.dto.req;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

@Data
// 短链接分页请求参数
public class ShortLinkPageReqDTO extends Page {

    //分组标识
    private  String gid;
}
