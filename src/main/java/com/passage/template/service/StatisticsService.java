package com.passage.template.service;

import com.passage.template.model.vo.StatisticsVO;

/**
 * 统计服务
 *
 * @author 余落
 */
public interface StatisticsService {

    /**
     * 获取系统统计数据
     *
     * @return 统计数据
     */
    StatisticsVO getStatistics();
}
