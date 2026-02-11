package com.tema5.practica4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MenuController {
    @GetMapping({"/"})
    public String indice() {
        return "indice";
    }

    @GetMapping({"/clientes"})
    public String menuClientes() {
        return "/clientes/menu";
    }

    @GetMapping({"/trabajos"})
    public String menuTrabajos() { return "/trabajos/menu"; }

    @GetMapping({"/empleados"})
    public String menuEmpleados() { return "/empleados/menu"; }

}