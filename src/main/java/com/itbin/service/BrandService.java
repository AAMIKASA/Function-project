package com.itbin.service;

import com.itbin.pojo.Brand;
import com.itbin.pojo.PageBean;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BrandService {
    public List<Brand> selectAll();
    void add(Brand brand);
    Brand selectById(int id);
    void update(Brand brand);
    void delete(int id);
    void deleteByIds(int[] ids);
    //分页查询

    /**
     * 前端发送来的数据
     * 1.当前页数字 pageNum
     * 2.每页多少条数据 pageSize
     * @param currentPage
     * @param pageSize
     * @return
     */
    PageBean<Brand> selectByPage(int currentPage,int pageSize);

    PageBean<Brand> selectByPageAndCondition(int currentPage,int pageSize,Brand brand);

}
