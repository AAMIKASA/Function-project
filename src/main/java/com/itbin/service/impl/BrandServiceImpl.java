package com.itbin.service.impl;

import com.itbin.mapper.BrandMapper;
import com.itbin.pojo.Brand;
import com.itbin.pojo.PageBean;
import com.itbin.service.BrandService;
import com.itbin.util.SqlSessionFactoryUtils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.Collections;
import java.util.List;

public class BrandServiceImpl implements BrandService {
    SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
    @Override
    public List<Brand> selectAll() {

        SqlSession sqlSession = factory.openSession();
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);
        List<Brand> brands = brandMapper.SelectAll();

        sqlSession.close();
        return brands;
    }
    public void add(Brand brand){
        SqlSession sqlSession = factory.openSession();
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);
        brandMapper.add(brand);

        sqlSession.commit();
        sqlSession.close();
    }

    @Override
    public Brand selectById(int id) {
        SqlSession sqlSession = factory.openSession();
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);
        Brand brand = brandMapper.selectById(id);
        sqlSession.commit();
        return brand;
    }

    @Override
    public void update(Brand brand) {
        SqlSession sqlSession = factory.openSession();
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);
        brandMapper.update(brand);

        sqlSession.commit();
        sqlSession.close();
    }

    @Override
    public void delete(int id) {
        SqlSession sqlSession = factory.openSession();
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);
        brandMapper.deleteById(id);

        sqlSession.commit();
        sqlSession.close();
    }

    @Override
    public void deleteByIds(int[] ids) {
        SqlSession sqlSession = factory.openSession();
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);
        brandMapper.deleteByIds(ids);

        sqlSession.commit();
        sqlSession.close();
    }

    @Override
    public PageBean<Brand> selectByPage(int currentPage, int pageSize) {
        SqlSession sqlSession = factory.openSession();
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);

        int begin = (currentPage-1)*pageSize;
        int size = pageSize;
        List<Brand> rows = brandMapper.selectByPage(begin, size);

        int count = brandMapper.selectAllCount();
        PageBean<Brand> PageBean = new PageBean<>();
        PageBean.setRows(rows);
        PageBean.setTotalCount(count);
        sqlSession.close();
        return PageBean;
    }

    @Override
    public PageBean<Brand> selectByPageAndCondition(int currentPage,int pageSize, Brand brand) {
        SqlSession sqlSession = factory.openSession();
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);
        int begin = (currentPage-1)*pageSize;
        int size = pageSize;

        String brandName = brand.getBrandName();
        if (brandName!=null && brandName.length()>0){
            brand.setBrandName("%"+brandName.trim()+"%");
        }

        String companyName = brand.getCompanyName();
        if (companyName!=null && companyName.length()>0){
            brand.setCompanyName("%"+companyName.trim()+"%");
        }


        List<Brand> brands = brandMapper.selectByPageAndCondition(begin, size, brand);

        Integer count = brandMapper.selectTotalCount(brand);


        PageBean<Brand> pageBean = new PageBean<>();
        pageBean.setRows(brands);
        pageBean.setTotalCount(count);

        System.out.println("brandName = " + brand.getBrandName());
        System.out.println("companyName = " + brand.getCompanyName());
        System.out.println("status = " + brand.getStatus());
        return pageBean;
    }


}
