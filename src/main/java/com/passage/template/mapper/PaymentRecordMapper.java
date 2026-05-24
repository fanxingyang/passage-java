package com.passage.template.mapper;

import com.mybatisflex.core.BaseMapper;
import com.passage.template.model.entity.PaymentRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 支付记录 Mapper
 *
 * @author 余落
 */
@Mapper
public interface PaymentRecordMapper extends BaseMapper<PaymentRecord> {
}
