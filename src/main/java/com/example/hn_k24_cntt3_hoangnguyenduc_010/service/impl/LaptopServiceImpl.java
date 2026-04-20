package com.example.hn_k24_cntt3_hoangnguyenduc_010.service.impl;

import com.example.hn_k24_cntt3_hoangnguyenduc_010.model.dto.Laptop;
import com.example.hn_k24_cntt3_hoangnguyenduc_010.repository.impl.LaptopRepositoryImpl;
import com.example.hn_k24_cntt3_hoangnguyenduc_010.service.LaptopService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LaptopServiceImpl implements LaptopService {
    private LaptopRepositoryImpl laptopRepositoryImpl;
    public LaptopServiceImpl(LaptopRepositoryImpl laptopRepositoryImpl) {
        this.laptopRepositoryImpl = laptopRepositoryImpl;
    }
    @Override
    public List<Laptop> getLaptopList() {
        return laptopRepositoryImpl.getListLaptop();
    }

    @Override
    public boolean deleteLaptop(Long laptopId) {
        return laptopRepositoryImpl.delete(laptopId);
    }

    @Override
    public Laptop getLaptop(Long laptopId) {
        return laptopRepositoryImpl.getLaptopById(laptopId);
    }

    @Override
    public void add(Laptop laptop) {
        laptopRepositoryImpl.add(laptop);
    }

    @Override
    public void update(Long id, Laptop laptop) {
        laptopRepositoryImpl.update(id, laptop);
    }
}
