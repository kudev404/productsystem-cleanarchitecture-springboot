package com.kudev.productsystem.web.user;

import com.kudev.productsystem.application.user.CreateUserCommand;
import com.kudev.productsystem.application.user.CreateUserUseCase;
import com.kudev.productsystem.application.user.ListUsersUseCase;
import com.kudev.productsystem.application.user.SetUserEnabledCommand;
import com.kudev.productsystem.application.user.SetUserEnabledUseCase;
import com.kudev.productsystem.application.user.UsernameAlreadyExistsException;
import com.kudev.productsystem.domain.DomainException;
import com.kudev.productsystem.domain.user.Role;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.UUID;

@Controller
@RequestMapping("/users")
class UserController {

    private final ListUsersUseCase listUsers;
    private final CreateUserUseCase createUser;
    private final SetUserEnabledUseCase setUserEnabled;

    UserController(ListUsersUseCase listUsers,
                   CreateUserUseCase createUser,
                   SetUserEnabledUseCase setUserEnabled) {
        this.listUsers = listUsers;
        this.createUser = createUser;
        this.setUserEnabled = setUserEnabled;
    }

    @GetMapping
    String list(Model model) {
        model.addAttribute("users", listUsers.execute());
        return "users/list";
    }

    @GetMapping("/new")
    String newForm(Model model) {
        model.addAttribute("form", new UserForm());
        return formView(model);
    }

    @PostMapping
    String create(@Valid @ModelAttribute("form") UserForm form,
                  BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return formView(model);
        }
        try {
            createUser.execute(new CreateUserCommand(
                    form.getUsername(), form.getPassword(), form.getRole()));
        } catch (UsernameAlreadyExistsException e) {
            result.rejectValue("username", "duplicate", e.getMessage());
            return formView(model);
        } catch (DomainException e) {
            result.reject("domain", e.getMessage());
            return formView(model);
        }
        redirect.addFlashAttribute("message", "Usuario creado.");
        return "redirect:/users";
    }

    @PostMapping("/{id}/enabled")
    String setEnabled(@PathVariable UUID id, @RequestParam boolean enabled,
                      RedirectAttributes redirect) {
        try {
            setUserEnabled.execute(new SetUserEnabledCommand(id, enabled));
            redirect.addFlashAttribute("message",
                    enabled ? "Usuario habilitado." : "Usuario deshabilitado.");
        } catch (DomainException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/users";
    }

    private String formView(Model model) {
        model.addAttribute("roles", Role.values());
        return "users/form";
    }
}