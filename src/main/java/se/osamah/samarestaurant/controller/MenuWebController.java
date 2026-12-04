package se.osamah.samarestaurant.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import se.osamah.samarestaurant.model.MenuCategory;
import se.osamah.samarestaurant.model.MenuItem;
import se.osamah.samarestaurant.service.MenuService;

@Controller
@RequestMapping("/menu")
public class MenuWebController {

    private final MenuService menuService;

    public MenuWebController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping
    public String listMenu(Model model) {
        model.addAttribute("items", menuService.findAll());
        return "menu/list";
    }

    @GetMapping("/{id}")
    public String viewMenuItem(@PathVariable Long id, Model model) {
        model.addAttribute("item", menuService.findById(id));
        return "menu/details";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("menuItem", new MenuItem());
        model.addAttribute("categories", MenuCategory.values());
        model.addAttribute("formAction", "/menu");
        model.addAttribute("pageTitle", "Add Menu Item");
        return "menu/form";
    }

    @PostMapping
    public String createMenuItem(@Valid @ModelAttribute("menuItem") MenuItem menuItem,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", MenuCategory.values());
            model.addAttribute("formAction", "/menu");
            model.addAttribute("pageTitle", "Add Menu Item");
            return "menu/form";
        }
        menuService.create(menuItem);
        return "redirect:/menu";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        MenuItem existing = menuService.findById(id);
        model.addAttribute("menuItem", existing);
        model.addAttribute("categories", MenuCategory.values());
        model.addAttribute("formAction", "/menu/" + id);
        model.addAttribute("pageTitle", "Edit Menu Item");
        return "menu/form";
    }

    @PostMapping("/{id}")
    public String updateMenuItem(@PathVariable Long id,
                                 @Valid @ModelAttribute("menuItem") MenuItem menuItem,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", MenuCategory.values());
            model.addAttribute("formAction", "/menu/" + id);
            model.addAttribute("pageTitle", "Edit Menu Item");
            return "menu/form";
        }
        menuService.update(id, menuItem);
        return "redirect:/menu";
    }

    @PostMapping("/{id}/delete")
    public String deleteMenuItem(@PathVariable Long id) {
        menuService.delete(id);
        return "redirect:/menu";
    }
}