package com.daydreamdev.secondskill.pojo;

import lombok.Getter;
import lombok.Setter;

/**
 * @auther G.Fukang
 * @date 6/7 10:36
 */
@Getter
@Setter
public class Stock {

    private Integer id;

    private String name;

    private Integer count;

    private Integer sale;

    private Integer version;

    private Integer status; // 0: 下架, 1: 上架
}
