package com.tema5.practica4.controller;


import com.tema5.practica4.entity.Cliente;
import com.tema5.practica4.repository.IClienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final IClienteRepository cc;

    // 1) Constructor para inyección de repositorio
    public ClienteController(IClienteRepository cc) {
        this.cc = cc;
    }

    // GET /clientes/nuevo
    @GetMapping("/nuevo")
    public String nuevoCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/formularios";
    }

    // POST /clientes/nuevo
    @PostMapping("/nuevo")
    public String crear(@ModelAttribute Cliente cliente) {
        cc.save(cliente);
        return "redirect:/clientes";
    }

    // GET /clientes/lista
    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("clientes", cc.findAll());
        return "clientes/listado";
    }

    // --- GET: Mostrar formulario ---
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        Cliente cliente = cc.findById(id).orElseThrow();
        model.addAttribute("cliente", cliente);
        return "clientes/formularios";
    }

    // --- POST: Procesar actualización ---
    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable int id, @ModelAttribute Cliente cliente, Model model) {
        cc.actualizarCliente(
                id,
                cliente.getNombre(),
                cliente.getApellidos(),
                cliente.getFechaNac(),
                cliente.getSexo(),
                cliente.isCasado()

        );
        model.addAttribute("listaClientes", cc.findAll());
        return "redirect:/clientes/listado";
    }

    // GET /clientes/borrar
    @GetMapping("/borrar")
    public String borrarLista(Model model) {
        model.addAttribute("clientes", cc.findAll());
        return "clientes/borrar";
    }

    // POST /clientes/borrar/{id}
    @PostMapping("/borrar/{id}")
    public String borrar(@PathVariable int id) {
        cc.borrarCliente(id);
        return "redirect:/clientes/borrar";
    }
}
