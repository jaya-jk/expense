package com.jk.project.ExpenseTracker.model;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name="expense_tracker")
public class ExpenseData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(
            nullable = false,
            length = 30
    )
    public String category;

    @Column(
            nullable = false,
            length = 100

    )
    public String products;

    @Column(
            nullable = false,
            precision = 6,
            scale = 2
    )
    private BigDecimal price;

    @Column(
            nullable = false
    )
    private LocalDate date;

    @UpdateTimestamp
    @Column(
            name = "updated_date",
            nullable = false

    )
    private LocalDate updatedDate;

    public ExpenseData(){

    }

    public ExpenseData(String category, String products, BigDecimal price, LocalDate date) {
        this.category = category;
        this.products = products;
        this.price = price;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;

    }

    public String getProducts() {
        return products;
    }

    public void setProducts(String products) {
        this.products = products;

    }

    public LocalDate getDate() {
        return date;
    }

    public ExpenseData setDate(LocalDate date) {
        this.date = date;
        return this;

    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;

    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }

    @Override
    public String toString() {
        return "ExpenseData{" +
                "id=" + id +
                ", category='" + category + '\'' +
                ", products='" + products + '\'' +
                ", price=" + price +
                ", date=" + date +
                ", updatedDate=" + updatedDate +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ExpenseData that = (ExpenseData) o;
        return Objects.equals(id, that.id) && Objects.equals(category, that.category) && Objects.equals(products, that.products) && Objects.equals(price, that.price) && Objects.equals(date, that.date) && Objects.equals(updatedDate, that.updatedDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, category, products, price, date, updatedDate);
    }
}
