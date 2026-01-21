package com.example.webdevelopmentapipradipta.dtos.request;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderRequest {

    private String customerName;
    private String itemName;
    private BigDecimal amount;
}
