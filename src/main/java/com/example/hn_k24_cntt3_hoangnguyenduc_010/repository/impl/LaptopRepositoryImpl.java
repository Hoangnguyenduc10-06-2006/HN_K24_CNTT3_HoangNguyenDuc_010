package com.example.hn_k24_cntt3_hoangnguyenduc_010.repository.impl;

import com.example.hn_k24_cntt3_hoangnguyenduc_010.model.dto.Laptop;
import com.example.hn_k24_cntt3_hoangnguyenduc_010.repository.LaptopRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class LaptopRepositoryImpl implements LaptopRepository {

    private List<Laptop> laptopList;
    public LaptopRepositoryImpl() {
        this.laptopList = new ArrayList<>();
    }


    @Override
    public List<Laptop> getListLaptop() {
       try{
           laptopList.add(new Laptop(1L,"MacBook Pro M3","Apple",3900.0,15));
           laptopList.add(new Laptop(2L,"thinkBook 11","Lenovo",7900.0,20));
           laptopList.add(new Laptop(3L,"acer nitro5","ACER",19000.0,1));
           laptopList.add(new Laptop(4L,"Dell","Dell",8900.0,5));
       }catch(Exception e){
           e.printStackTrace();
       }
        return laptopList;
    }

    @Override
    public Laptop getLaptopById(Long id) {
        return laptopList.stream().filter(l -> l.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public boolean delete(Long id) {
        return laptopList.removeIf(l -> l.getId().equals(id));
    }

    @Override
    public void add(Laptop laptop) {
        laptopList.add(laptop);
    }

    @Override
    public void update(Long id,Laptop laptop) {
        for (Laptop l : laptopList) {
            if (l.getId().equals(id)) {
                l.setModelName(laptop.getModelName());
                l.setBrand(laptop.getBrand());
                l.setPrice(laptop.getPrice());
                l.setQuantity(laptop.getQuantity());
            }
        }
    }
}
