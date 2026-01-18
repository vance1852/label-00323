package com.personal.website.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("experience")
public class Experience {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String company;
    
    private String position;
    
    private String description;
    
    private LocalDate startDate;
    
    private LocalDate endDate;
    
    private Integer sortOrder;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
