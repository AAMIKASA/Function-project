package com.itbin.web.servlet;

import com.alibaba.fastjson.JSON;
import com.itbin.pojo.Brand;
import com.itbin.pojo.PageBean;
import com.itbin.service.BrandService;
import com.itbin.service.impl.BrandServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;
@WebServlet("/brand/*")
public class BrandServlet extends BaseServlet{
    private BrandService brandService = new BrandServiceImpl();
    public void selectAll(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //调用service查询
        List<Brand> brands = brandService.selectAll();

        //转为JSON
        String s = JSON.toJSONString(brands);
        //写数据，响应的数据中含有中文
        resp.setContentType("text/JSON;charset=utf-8");
        resp.getWriter().write(s);
    }
    public void add(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        BufferedReader reader = req.getReader();
        String s = reader.readLine();
        Brand brand = JSON.parseObject(s, Brand.class);
        brandService.add(brand);

        resp.setContentType("text/JSON;charset=utf-8");
        resp.getWriter().write("success");
    }
    public void selectById(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("UTF-8");

        resp.setContentType("text/JSON;charset=utf-8");
        BufferedReader reader = req.getReader();
        String s = reader.readLine(); // 接收到的 JSON 字符串，比如 {"id":3}
        //将JSON字符串转为Brand对象
        Brand param = JSON.parseObject(s, Brand.class);
        //通过Brand的getId方法获取到数字id
        Integer id = param.getId();
        //调用service根据id查询的方法
        Brand brand = brandService.selectById(id);
        //查询到一个brand对象，再将其转为JSON字符串
        String result = JSON.toJSONString(brand);
        //将JSON字符串result响应给前端
        resp.getWriter().write(result);
    }
    public void update(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("UTF-8");

        resp.setContentType("text/JSON;charset=utf-8");
        BufferedReader reader = req.getReader();
        String s = reader.readLine();
        //将JSON字符串转为brand对象
        Brand brand = JSON.parseObject(s, Brand.class);
        //调用service中修改方法
        brandService.update(brand);

        resp.getWriter().write("success");
    }
    public void deleteById(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        BufferedReader reader = req.getReader();
        String s = reader.readLine();
        Brand brand = JSON.parseObject(s, Brand.class);
        Integer id = brand.getId();

        brandService.delete(id);

        resp.getWriter().write("success");
    }
    public void deleteByIds(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        BufferedReader reader = req.getReader();
        String s = reader.readLine();
        int[] ints = JSON.parseObject(s, int[].class);

       /* BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        String json = sb.toString();
        int[] ints = JSON.parseObject(json, int[].class);*/
        brandService.deleteByIds(ints);

        resp.getWriter().write("success");
    }
    public void selectByPage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        //接收前端发送的当前页码和每页数据数
        String _begin = req.getParameter("currentPage");
        String _size = req.getParameter("pageSize");
        PageBean<Brand> pageBean = brandService.selectByPage(Integer.parseInt(_begin), Integer.parseInt(_size));
        //转为JSON数据，转发到前端
        String s = JSON.toJSONString(pageBean);

        resp.setContentType("text/JSON;charset=utf-8");
        resp.getWriter().write(s);

    }
    public void selectByPageAndCondition(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("UTF-8");
        String currentPage = req.getParameter("currentPage");
        String pageSize = req.getParameter("pageSize");

        int _currentPage = Integer.parseInt(currentPage);
        int _pageSize = Integer.parseInt(pageSize);

        BufferedReader reader = req.getReader();
        String s = reader.readLine();
        Brand brand = JSON.parseObject(s, Brand.class);


        PageBean<Brand> pageBean = brandService.selectByPageAndCondition(_currentPage, _pageSize, brand);

        String s1 = JSON.toJSONString(pageBean);
        resp.setContentType("text/JSON;charset=utf-8");
        resp.getWriter().write(s1);

    }


}
