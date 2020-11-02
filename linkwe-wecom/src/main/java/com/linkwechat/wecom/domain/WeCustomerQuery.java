package com.linkwechat.wecom.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.linkwechat.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author sunxiwang
 * @description 客户查询入参实体
 * @date 2020/11/2 11:38
 **/
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WeCustomerQuery extends BaseEntity {

    /**
     * 外部联系人的userid
     */
    private String externalUserid;

    /**
     * 外部联系人名称
     */
    private String name;

    /**
     * 外部联系人头像
     */
    private String avatar;

    /**
     * 外部联系人的类型，1表示该外部联系人是微信用户，2表示该外部联系人是企业微信用户
     */
    private Integer type;

    /**
     * 外部联系人性别 0-未知 1-男性 2-女性
     */
    private Integer gender;

    /**
     * 外部联系人在微信开放平台的唯一身份标识,通过此字段企业可将外部联系人与公众号/小程序用户关联起来。
     */
    private String unionid;

    /**
     * 生日
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthday;


    /**
     * 客户企业简称
     */
    private String corpName;

    /**
     * 客户企业全称
     */
    private String corpFullName;

    /**
     * 职位
     */
    private String position;
}
