package com.example.service;

import com.example.pojo.Category;

import java.util.List;

/**
 * ClassName: CategoryService
 * Package: com.example.service
 * Description:
 *
 * @Author ljh
 * @Create 2025/9/13 17:42
 * @Version 1.0
 */

public interface CategoryService {
    //新增分类
    void add(Category category);

    //列表查询
    List<Category> list();

    //根据id查询分类信息
    Category findById(Integer id);

    //更新分类
    void update(Category category);

    //删除分类
    void delete(Integer id);
}
