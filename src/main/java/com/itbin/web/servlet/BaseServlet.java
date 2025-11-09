package com.itbin.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class BaseServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String URI = req.getRequestURI();
        int index = URI.lastIndexOf('/');
        String methodName = URI.substring(index+1);

        //获取类的字节码文件class
        //this->谁用this(this所在的方法),this就代表谁
        //在BaseServlet中，如BrandServlet继承BaseServlet，调用BaseServlet中的service方法，this代表BrandServlet
        Class<? extends BaseServlet> cla = this.getClass();
        //根据Method对象，有方法名，参数类 获取方法对象 new
        try {
            //获取Method对象
            Method method = cla.getMethod(methodName, HttpServletRequest.class, HttpServletResponse.class);
            //执行方法
            method.invoke(this, req,resp);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        //方法名.invoke(类，参数映射)执行方法

    }
}
