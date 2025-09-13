package com.example.productos.controller;

import ch.qos.logback.core.model.Model;
import com.example.productos.model.Product;
import com.example.productos.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;
    public ProductController(ProductService service){
        this.service = service;
    }

    @GetMapping
    public String list(Model model){
        model.addAttribute("products", service.findAll());
        return "products/list";
    }

    @GetMapping("/new")
    public String createFrom(Model model){
        model.addAttribute("product", new Product());
        return "products/from";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("product") Product product, BindingResult result) {
        if (result.hasErrors())
            return "products/from";
        service.save(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        Product p = service.findById(id).orElseThrow(() -> new IllegalArgumentException("ID invalido: " + id));
        model.addAttribute("product", p);
        return "product/from";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        service.deleteByid(id);
        return "redirect:/product";
    }
}
