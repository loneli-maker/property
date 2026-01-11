package com.edu.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class BorrowApply {
    private Long id;
    private Long userId;        // 申请人ID
    private Long classroomId;   // 教室ID

    // 核心修改：时间类型改为LocalDateTime + 格式注解
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm", timezone = "GMT+8")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    private LocalDateTime startTime; // 借用开始时间

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm", timezone = "GMT+8")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    private LocalDateTime endTime; // 借用结束时间

//    private Date startTime;     // 开始时间
//    private Date endTime;       // 结束时间
    private String reason;      // 借用原因
    private Integer status;     // 状态：0-待审批，1-通过，2-驳回
    private Long approverId;    // 审批人ID
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "GMT+8")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    private LocalDateTime approveTime;
    private String approveRemark; // 审批备注

    // 扩展字段（非数据库字段）
    private String username;    // 申请人姓名
    private String roomNo;      // 教室编号
    private String approverName;// 审批人姓名

    // 关键补充：添加createTime字段（对应数据库create_time），类型统一为LocalDateTime
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "GMT+8")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    private LocalDateTime createTime; // 对应数据库的create_time（自动生成）
}
