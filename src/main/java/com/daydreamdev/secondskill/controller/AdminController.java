package com.daydreamdev.secondskill.controller;

import com.daydreamdev.secondskill.pojo.Stock;
import com.daydreamdev.secondskill.service.api.StockService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 后台管理系统控制器
 * @auther G.Fukang
 * @date 6/7 15:36
 */
@Slf4j
@Controller
@RequestMapping(value = "/admin")
public class AdminController {

    private static final String success = "SUCCESS";
    private static final String error = "ERROR";

    @Autowired
    private StockService stockService;

    /**
     * 获取所有商品列表
     * @return List<Stock>
     */
    @RequestMapping(value = "/product", method = RequestMethod.GET)
    @ResponseBody
    public List<Stock> getAllProducts() {
        try {
            return stockService.getAllStocks();
        } catch (Exception e) {
            log.error("Exception: ", e);
            return null;
        }
    }

    /**
     * 添加商品
     * @param stock
     * @return String
     */
    @RequestMapping(value = "/product", method = RequestMethod.POST)
    @ResponseBody
    public String addProduct(@RequestBody Stock stock) {
        try {
            // 设置默认状态为上架
            if (stock.getStatus() == null) {
                stock.setStatus(1);
            }
            // 设置初始销量为0
            if (stock.getSale() == null) {
                stock.setSale(0);
            }
            // 设置初始版本号为0
            if (stock.getVersion() == null) {
                stock.setVersion(0);
            }
            int res = stockService.addStock(stock);
            return res == 1 ? success : error;
        } catch (Exception e) {
            log.error("Exception: ", e);
            return error;
        }
    }

    /**
     * 更新商品状态（上架/下架）
     * @param id
     * @param status
     * @return String
     */
    @RequestMapping(value = "/product/status", method = RequestMethod.PUT)
    @ResponseBody
    public String updateProductStatus(int id, int status) {
        try {
            Stock stock = stockService.getStockById(id);
            if (stock == null) {
                return error;
            }
            stock.setStatus(status);
            int res = stockService.updateStockById(stock);
            return res == 1 ? success : error;
        } catch (Exception e) {
            log.error("Exception: ", e);
            return error;
        }
    }

    /**
     * 更新商品库存
     * @param id
     * @param count
     * @return String
     */
    @RequestMapping(value = "/stock", method = RequestMethod.PUT)
    @ResponseBody
    public String updateStock(int id, int count) {
        try {
            Stock stock = stockService.getStockById(id);
            if (stock == null) {
                return error;
            }
            stock.setCount(count);
            int res = stockService.updateStockById(stock);
            return res == 1 ? success : error;
        } catch (Exception e) {
            log.error("Exception: ", e);
            return error;
        }
    }

    /**
     * 删除商品
     * @param id
     * @return String
     */
    @RequestMapping(value = "/product", method = RequestMethod.DELETE)
    @ResponseBody
    public String deleteProduct(int id) {
        try {
            int res = stockService.deleteStockById(id);
            return res == 1 ? success : error;
        } catch (Exception e) {
            log.error("Exception: ", e);
            return error;
        }
    }
}