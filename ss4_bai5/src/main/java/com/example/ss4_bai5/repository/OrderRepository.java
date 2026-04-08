package com.example.ss4_bai5.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    public String findById(Long id) {
        return "Thong tin don hang ID: " + id;
    }

    public String save() {
        return "Tao don hang thanh cong";
    }

    public String delete(Long id) {
        return "Da huy don hang ID: " + id;
    }
}