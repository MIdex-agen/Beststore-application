package com.olamide.bestore.controllers;

import com.olamide.bestore.modules.Product;
import com.olamide.bestore.modules.ProductDto;
import com.olamide.bestore.services.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @GetMapping({"", "/"})
    public String showProductLists(Model model) {
        List<Product> products = repo.findAll(Sort.by(Sort.Direction.ASC, "id"));
        model.addAttribute ("products", products);
        return "products/index";
    }

    @GetMapping("/create")
    public String showCreatePage(Model model) {
        ProductDto productDto = new ProductDto();
        model.addAttribute("productDto", productDto);
        return "products/CreateProduct";
    }

    @PostMapping("/create")
    public String CreateProduct(
       @Valid @ModelAttribute ProductDto productDto,
               BindingResult result
    ) {

        if (productDto.getImagefile().isEmpty()) {
            result.addError(new FieldError("productDto", "imagefile", "The image is"));
        }

        if (result.hasErrors()) {
            return "products/createProduct";
        }
        return "redirect:/products";
    }
}
