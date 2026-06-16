package com.example.pigfarm.mapper;

import com.example.pigfarm.dto.DashboardStats;
import com.example.pigfarm.dto.OutboundCostRow;
import java.time.LocalDate;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ReportMapper {
    List<OutboundCostRow> outboundCost(@Param("batchNo") String batchNo,
                                       @Param("startDate") LocalDate startDate,
                                       @Param("endDate") LocalDate endDate);

    DashboardStats dashboardStats();
}
