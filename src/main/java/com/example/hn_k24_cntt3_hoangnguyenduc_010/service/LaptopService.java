package com.example.hn_k24_cntt3_hoangnguyenduc_010.service;

import com.example.hn_k24_cntt3_hoangnguyenduc_010.model.dto.Laptop;

import java.util.List;

public interface LaptopService {
    List<Laptop> getLaptopList();
    Laptop getLaptop(Long laptopId);
    boolean deleteLaptop(Long laptopId);
    void add(Laptop laptop);
    void update(Long id,Laptop laptop);
}
