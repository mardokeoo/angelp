package com.example.demo.Controller;

import com.example.demo.model.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;

@Controller
public class MenuController {

    @GetMapping("/")
    public String mostrarMenu(Model model) {

        Map<Integer, ProductoMenu> menu = new LinkedHashMap<>();
        menu.put(1, new Hamburguesa("Clásica", 8000, "Res"));
        menu.put(2, new Hamburguesa("Pollo BBQ", 9000, "Pollo"));
        menu.put(3, new Bebida("Coca-Cola", 3000, "Mediana", true, true));
        menu.put(4, new Bebida("Jugo de Mango", 3500, "Grande", false, true));

        model.addAttribute("menu", menu);

        int total = menu.values().stream().mapToInt(ProductoMenu::calcularPrecioFinal).sum();
        model.addAttribute("total", total);

        return "menu"; 
    }
}