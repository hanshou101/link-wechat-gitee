package com.linkwechat.domain.wecom.vo.agent.query;

import com.linkwechat.domain.wecom.query.WeBaseQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

@ApiModel
@Data
@EqualsAndHashCode(callSuper = true)
public class WeAgentRemoteQuery extends WeBaseQuery {

    @ApiModelProperty("应用密钥")
    @NotBlank(message = "应用密钥不能为空")
    private String  secret;
}
