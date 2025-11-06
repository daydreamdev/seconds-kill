package com.daydreamdev.secondskill.pojo;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * 设备指纹实体类
 * 用于记录用户设备信息
 * @auther G.Fukang
 * @date 6/10 16:36
 */
@Getter
@Setter
public class DeviceFingerprint {

    private Long id;
    private String userId;
    private String deviceId;
    private String deviceType;
    private String os;
    private String browser;
    private String ipAddress;
    private String userAgent;
    private String networkType;
    private Date createTime;
    private Date updateTime;
}