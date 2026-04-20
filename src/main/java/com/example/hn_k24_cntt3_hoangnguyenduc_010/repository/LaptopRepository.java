package com.example.hn_k24_cntt3_hoangnguyenduc_010.repository;

import com.example.hn_k24_cntt3_hoangnguyenduc_010.model.dto.Laptop;

import java.util.List;

public interface LaptopRepository {
    List<Laptop> getListLaptop();
    Laptop getLaptopById(Long id);
    public boolean delete(Long id);
    void add(Laptop laptop);
    void update(Long id,Laptop laptop);
}
