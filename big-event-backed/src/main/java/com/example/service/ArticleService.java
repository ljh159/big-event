package com.example.service;

import com.example.pojo.Article;
import com.example.pojo.PageBean;

/**
 * ClassName: ArticleService
 * Package: com.example.service
 * Description:
 *
 * @Author ljh
 * @Create 2025/9/14 11:18
 * @Version 1.0
 */

public interface ArticleService {
    //新增文章
    void add(Article article);

    //条件分页列表查询
    PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state);

    //获取文中详情
    Article detail(Integer id);

    //更新文章
    void update(Article article);

    //删除文章
    void delete(Integer id);
}
