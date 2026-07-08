package com.example.article.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.article.domain.Article;
import org.apache.ibatis.annotations.Mapper;

/**
 * ClassName: ArticleDao
 * Description: 文章表 Mapper
 *
 * @Author cgp
 * @Version 1.0
 */
@Mapper
public interface ArticleDao extends BaseMapper<Article> {
}
