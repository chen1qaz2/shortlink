package com.nageoffer.shortlink.project.dto.req;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nageoffer.shortlink.project.dao.entity.ShortLinkDO;
import lombok.Data;

@Data
// 短链接分页请求参数
public class ShortLinkPageReqDTO extends Page<ShortLinkDO> {

    //分组标识
    private  String gid;
}
