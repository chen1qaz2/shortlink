package com.nageoffer.shortlink.admin.dto.req;


import lombok.Data;

@Data
//分组排序参数
public class ShortlinkGroupSortReqDTO {

    //分组id
    private String gid;

    //排序
    private Integer sortOrder;

}
