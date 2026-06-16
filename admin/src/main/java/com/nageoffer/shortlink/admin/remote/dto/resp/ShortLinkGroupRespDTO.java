package com.nageoffer.shortlink.admin.remote.dto.resp;

//短链接分组信息响应对象

import lombok.Data;

@Data
public class ShortLinkGroupRespDTO {

    //分组标识
    private String gid;

    //分组名称
    private String name;

}
