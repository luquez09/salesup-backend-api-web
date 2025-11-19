package com.companys.apisalesup.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "sale_details")
public class SaleDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSaleDetail;

    @Column(name = "sale_id")
    private Integer idSale;

    @Column(name = "product_id")
    private Integer idProduct;

    @Column(name = "employee_id")
    private Integer idEmployee;

    @Column(name = "quantity_price")
    private Integer quantityPrice;

    @Column(name = "quantity_price_total")
    private Integer quantityPriceTotal;

    @Column(name = "quantity_article")
    private Integer quantityArticle;

    @Column(name = "paid")
    private Boolean paid;

    @Column(name = "register_detail")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDateTime registerDetail;

}
