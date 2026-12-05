package com.kudev.productsystem.web;

import com.kudev.productsystem.application.*;
import com.kudev.productsystem.domain.DomainException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.UUID;

@Controller
@RequestMapping("/products")
class ProductController {

    private final CreateProductUseCase createProduct;
    private final UpdateProductUseCase updateProduct;
    private final DeleteProductUseCase deleteProduct;
    private final GetProductUseCase getProduct;
    private final ListProductsUseCase listProducts;

    ProductController(CreateProductUseCase createProduct,
                      UpdateProductUseCase updateProduct,
                      DeleteProductUseCase deleteProduct,
                      GetProductUseCase getProduct,
                      ListProductsUseCase listProducts) {
        this.createProduct = createProduct;
        this.updateProduct = updateProduct;
        this.deleteProduct = deleteProduct;
        this.getProduct = getProduct;
        this.listProducts = listProducts;
    }

    @GetMapping
    String list(Model model) {
        model.addAttribute("products", listProducts.execute());
        return "products/list";
    }

    @GetMapping("/new")
    String newForm(Model model) {
        model.addAttribute("form", new CreateProductForm());
        return formView(model, true, "/products");
    }

    @PostMapping
    String create(@Valid @ModelAttribute("form") CreateProductForm form,
                  BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return formView(model, true, "/products");
        }
        try {
            createProduct.execute(new CreateProductCommand(
                    form.getName(), form.getDescription(), form.getPrice(), form.getStock()));
        } catch (DomainException e) {
            result.reject("domain", e.getMessage());
            return formView(model, true, "/products");
        }
        redirect.addFlashAttribute("message", "Producto creado.");
        return "redirect:/products";
    }

    @GetMapping("/{id}/edit")
    String editForm(@PathVariable UUID id, Model model) {
        ProductResult product = getProduct.execute(id);

        ProductForm form = new ProductForm();
        form.setName(product.name());
        form.setDescription(product.description());
        form.setPrice(product.price());

        model.addAttribute("form", form);
        return formView(model, false, "/products/" + id);
    }

    @PostMapping("/{id}")
    String update(@PathVariable UUID id,
                  @Valid @ModelAttribute("form") ProductForm form,
                  BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return formView(model, false, "/products/" + id);
        }
        try {
            updateProduct.execute(new UpdateProductCommand(
                    id, form.getName(), form.getDescription(), form.getPrice()));
        } catch (DomainException e) {
            result.reject("domain", e.getMessage());
            return formView(model, false, "/products/" + id);
        }
        redirect.addFlashAttribute("message", "Producto actualizado.");
        return "redirect:/products";
    }

    @PostMapping("/{id}/delete")
    String delete(@PathVariable UUID id, RedirectAttributes redirect) {
        deleteProduct.execute(id);
        redirect.addFlashAttribute("message", "Producto eliminado.");
        return "redirect:/products";
    }

    private String formView(Model model, boolean isNew, String action) {
        model.addAttribute("isNew", isNew);
        model.addAttribute("action", action);
        return "products/form";
    }
}