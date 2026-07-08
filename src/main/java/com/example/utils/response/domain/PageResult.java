package com.example.utils.response.domain;

import java.util.List;

/**
 * ClassName: PageResult
 * Description: 统一分页返回结构 { list, total, page, page_size }
 *
 * @Author cgp
 * @Version 1.0
 */
public class PageResult<T> {
    /** 当前页数据列表 */
    private List<T> list;
    /** 总记录数 */
    private long total;
    /** 当前页码 */
    private long page;
    /** 每页大小（字段名与前端保持一致：page_size） */
    private long page_size;

    public PageResult() {}

    public PageResult(List<T> list, long total, long page, long page_size) {
        this.list = list;
        this.total = total;
        this.page = page;
        this.page_size = page_size;
    }

    public List<T> getList() { return list; }
    public void setList(List<T> list) { this.list = list; }

    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }

    public long getPage() { return page; }
    public void setPage(long page) { this.page = page; }

    public long getPage_size() { return page_size; }
    public void setPage_size(long page_size) { this.page_size = page_size; }
}
