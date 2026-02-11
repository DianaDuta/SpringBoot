package com.tema5.practica4.controller;

import com.tema5.practica4.entity.Cliente;
import com.tema5.practica4.entity.Trabajo;
import com.tema5.practica4.repository.IClienteRepository;
import com.tema5.practica4.repository.ITrabajoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/trabajos")
public class TrabajoController {

    private final ITrabajoRepository tt;
    private final IClienteRepository cc;

    public TrabajoController(ITrabajoRepository tt, IClienteRepository cc) {
        this.tt = tt;
        this.cc = cc;
    }

    // LISTADO
    @GetMapping("/listado")
    public String listado(Model model) {
        List<Trabajo> lista = tt.findAll();
        model.addAttribute("listaTrabajos", lista);
        return "trabajos/listado";
    }

    // FORMULARIO TRABAJO NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("trabajo", new Trabajo());
        model.addAttribute("clientes", cc.findAll());
        return "trabajos/formularios";
    }

    @PostMapping("/nuevo")
    public String crear(@ModelAttribute Trabajo trabajo) {
        tt.save(trabajo);
        return "redirect:/trabajos";
    }

    // FORMULARIO EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        Trabajo trabajo = tt.findById(id).orElseThrow();
        model.addAttribute("trabajo", trabajo);
        model.addAttribute("clientes", cc.findAll());
        return "trabajos/formularios";
    }

    // --- POST: Procesar actualización ---
    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable int id, @ModelAttribute Trabajo trabajo, Model model) {
        tt.actualizarTrabajo(
                id,
                trabajo.getNombre(),
                trabajo.getDescripcion()
        );
        model.addAttribute("listaTrabajos", tt.findAll());
        return "trabajos/listado";
    }

    // BORRAR
    @GetMapping("/borrar")
    public String borrar(Model model) {
        model.addAttribute("trabajo", tt.findAll());
        return "trabajos/borrar";
    }

    @PostMapping("/borrar/{id}")
    public String borrarConfirmar(@PathVariable int id) {
        tt.borrarTrabajo(id);
        return "redirect:/trabajos/borrar";
    }
}
