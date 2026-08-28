package com.tek.productservice.commons;

import lombok.Data;
import org.springframework.data.annotation.*;

import java.time.LocalDate;

@Data
public class BaseClass {
    @Id
    private String id;
    @CreatedDate
    private LocalDate createdDate;
    @CreatedBy
    private String createdByName;
    @LastModifiedBy
    private String  modifiedByName;
    @LastModifiedDate
    private  LocalDate modifiedDate;
    private Boolean isDeleted = false;
    private Boolean isActive = true;
}
