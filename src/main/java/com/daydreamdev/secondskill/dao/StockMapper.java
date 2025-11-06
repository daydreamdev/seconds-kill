package com.daydreamdev.secondskill.dao;

import com.daydreamdev.secondskill.pojo.Stock;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @auther G.Fukang
 * @date 6/7 11:52
 */
@Mapper
public interface StockMapper {

    /**
     * 初始化 DB
     */
    @Update("UPDATE stock SET count = 50, sale = 0, version = 0")
    int initDBBefore();

    @Select("SELECT * FROM stock WHERE id = #{id, jdbcType = INTEGER}")
    Stock selectByPrimaryKey(@Param("id") int id);

    @Select("SELECT * FROM stock")
    List<Stock> selectAll();

    @Insert("INSERT INTO stock (name, count, sale, version, status) VALUES " +
            "(#{name, jdbcType = VARCHAR}, #{count, jdbcType = INTEGER}, #{sale, jdbcType = INTEGER}, #{version, jdbcType = INTEGER}, #{status, jdbcType = INTEGER})")
    int insertSelective(Stock stock);

    @Update("UPDATE stock SET count = #{count, jdbcType = INTEGER}, name = #{name, jdbcType = VARCHAR}, " +
            "sale = #{sale,jdbcType = INTEGER},version = #{version,jdbcType = INTEGER}, status = #{status, jdbcType = INTEGER} " +
            "WHERE id = #{id, jdbcType = INTEGER}")
    int updateByPrimaryKeySelective(Stock stock);

    @Delete("DELETE FROM stock WHERE id = #{id, jdbcType = INTEGER}")
    int deleteByPrimaryKey(@Param("id") int id);

    /**
     * 乐观锁 version
     */
    @Update("UPDATE stock SET count = count - 1, sale = sale + 1, version = version + 1 WHERE " +
            "id = #{id, jdbcType = INTEGER} AND version = #{version, jdbcType = INTEGER}")
    int updateByOptimistic(Stock stock);
}
