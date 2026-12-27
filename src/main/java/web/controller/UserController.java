package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import web.model.User;
import web.service.UserService;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @ModelAttribute
    public void addDateLimits(Model model) {
        LocalDate today = LocalDate.now();

        model.addAttribute("minBirthDate", today.minusYears(150).toString());
        model.addAttribute("maxBirthDate", today.toString());
    }

    @GetMapping
    public String showUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "users";
    }

    @GetMapping("/new")
    public String showNewUserForm(Model model) {
        model.addAttribute("user", new User());
        return "form";
    }

    @PostMapping
    public String saveUser (
            @Valid @ModelAttribute("user") User user,
                BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "form";
        }
        userService.saveUser(user);
        return "redirect:/users";
    }

    @GetMapping("/edit")
    public String showEditForm(@RequestParam("id") Long id, Model model) {
        User user = userService.getUserById(id);

        if (user == null) {
            return "redirect:/users";
        }
        model.addAttribute("user", user);
        return "form";
    }

    @PostMapping("/update")
    public String updateUser(
            @Valid @ModelAttribute("user") User user,
            BindingResult bindingResult) {

        if (user.getId() == null ||
                userService.getUserById(user.getId()) == null) {
            return "redirect:/users";
        }

        if (bindingResult.hasErrors()) {
            return "form";
        }

        userService.updateUser(user);
        return "redirect:/users";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
}
