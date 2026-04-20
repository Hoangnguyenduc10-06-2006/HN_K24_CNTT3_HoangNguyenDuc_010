package com.example.hn_k24_cntt3_hoangnguyenduc_010.controller;

import com.example.hn_k24_cntt3_hoangnguyenduc_010.model.dto.Laptop;
import com.example.hn_k24_cntt3_hoangnguyenduc_010.service.impl.LaptopServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping({"/","/home"})
public class LaptopController {
    private LaptopServiceImpl laptopService;
    public LaptopController(LaptopServiceImpl laptopRepositoryImpl) {
        this.laptopService = laptopRepositoryImpl;
    }
    @GetMapping("list")
    public String list(Model model) {
        model.addAttribute("laptop", laptopService.getLaptopList());
        return "list";
    }
    @GetMapping("list/delete/{id}")
    public String delete(@PathVariable("id") Long idDelete, Model model) {
     model.addAttribute("laptop",laptopService.deleteLaptop(idDelete));
     return "redirect:/list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        return "form-add";
    }

    @PostMapping("/add")
    public String add(@RequestParam Laptop laptop, Model model) {
        laptopService.add(laptop);
        return "redirect:/list";
    }

//    @GetMapping("list/update/{id}")
//    public String update(@PathVariable("id") Long idUpdate, Model model) {
//        model.addAttribute("laptop",laptopService.update(idUpdate,););
//        return "redirect:/list";
//    }
}
