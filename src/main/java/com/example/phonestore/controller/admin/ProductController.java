package com.example.phonestore.controller.admin;

import com.example.phonestore.model.Product;
import com.example.phonestore.model.User;
import com.example.phonestore.service.ProductService;
import com.example.phonestore.service.UploadFileService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Controller
public class ProductController {

    private final ProductService productService;
    private final UploadFileService uploadFileService;

    public ProductController(ProductService productService, UploadFileService uploadFileService) {
        this.productService = productService;
        this.uploadFileService = uploadFileService;
    }

    @GetMapping("/admin/product")
    public String getAdminProduct(Model model){
        List<Product> products = this.productService.getAllProducts();
        model.addAttribute("products", products);
        return "admin/product/show";
    }

    @GetMapping("/admin/product/create")
    public String createProduct(Model model){
        model.addAttribute("product", new Product());
        return "admin/product/create";
    }

    @PostMapping("/admin/product/create")
    public String saveProduct(Model model, @ModelAttribute("product") @Valid Product product, BindingResult bindingResult, @RequestParam("file") MultipartFile file  ) {

        List<FieldError> errors = bindingResult.getFieldErrors();
        for (FieldError error : errors ) {
            System.out.println (error.getField() + " - " + error.getDefaultMessage());
        }
        if(bindingResult.hasErrors()) {
            return "admin/product/create";
        }

        product.setImage(this.uploadFileService.uploadFile(file, "file-upload"));
        this.productService.addProduct(product);

        return "redirect:/admin/product";
    }

    @GetMapping("/admin/product/delete/{id}")
    public String getDeleteProduct(Model model, @PathVariable long id) {
        Optional<Product> product = this.productService.getProductById(id);
        model.addAttribute("product", product);
        model.addAttribute("id", id);
        return "admin/product/delete";
    }

    @PostMapping("/admin/product/delete")
    public String deleteProduct(Model model, @ModelAttribute("user") User user) {
        this.productService.deleteProductById(user.getId());
        return "redirect:/admin/product";
    }

    @GetMapping("/admin/product/{id}")
    public String getProductDetailPage(Model model, @PathVariable long id) {
        Optional<Product> product = this.productService.getProductById(id);
        model.addAttribute("product", product);
        return "admin/product/productDetails";
    }

    @GetMapping("/admin/product/update/{id}")
    public String getUpdateProduct(Model model, @PathVariable long id) {
        Optional<Product> product = this.productService.getProductById(id);
        if(product.isPresent()) {
            model.addAttribute("product", product);
            model.addAttribute("image", product.get().getImage());
            return "admin/product/update";
        }
        return "admin/product/update";
    }

    @PostMapping("/admin/product/update")
    public String updateProduct(
            @Valid @ModelAttribute("product") Product product,
            BindingResult bindingResult,
            @RequestParam("file") MultipartFile file,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("product", product);
            return "admin/product/update";
        }

        Optional<Product> currentProductOpt = productService.getProductById(product.getId());
        if (currentProductOpt.isEmpty()) {
            model.addAttribute("errorMessage", "Product not found!");
            return "admin/product/update";
        }

        Product currentProduct = currentProductOpt.get();

        currentProduct.setName(product.getName());
        currentProduct.setBrand(product.getBrand());
        currentProduct.setPrice(product.getPrice());
        currentProduct.setQuantity(product.getQuantity());
        currentProduct.setDescription(product.getDescription());

        if (!file.isEmpty()) {
            String imageUrl = uploadFileService.uploadFile(file, "file-upload");
            currentProduct.setImage(imageUrl);
        }

        productService.addProduct(currentProduct);

        return "redirect:/admin/product";
    }

}
