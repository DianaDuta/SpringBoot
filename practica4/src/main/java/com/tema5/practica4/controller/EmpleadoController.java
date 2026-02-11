package com.tema5.practica4.controller;

import com.tema5.practica4.entity.Empleado;
import com.tema5.practica4.repository.IEmpleadoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    private final IEmpleadoRepository ee;

    //Inyector de repositorio
    public EmpleadoController(IEmpleadoRepository ee){
        this.ee = ee;
    }

    //GET /empleados/nuevo
    @GetMapping("/nuevo")
    public String crear(Model model) {
        model.addAttribute("empleado", new Empleado());
        return "empleados/formularios";
    }

    //POST /clientes/nuevo
    @PostMapping("/nuevo")
    public String crear(@ModelAttribute Empleado empleado) {
        ee.save(empleado);
        return "redirect:/empleados";
    }


    //GET /empleados/lista
    @GetMapping("/lista")
    public String lista(Model model) {
        model.addAttribute("empleado", ee.findAll());
        return "empleados/listado";
    }

    // GET: FORMULARIOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        Empleado empleado = ee.findById(id).orElseThrow();
        model.addAttribute("empleado", empleado);
        return "empleados/formularios";
    }

    //POST: PROCESAR ACTUALIZACION
    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable int id, @ModelAttribute Empleado empleado, Model model) {
        ee.actualizarEmpleado(
                id,
                empleado.getNombre(),
                empleado.getApellidos(),
                empleado.getDni(),
                empleado.getSueldo()
        );
        model.addAttribute("listaEmpleados", ee.findAll());
        return "redirect:empleados/listado";
    }

    //GET BORRAR
    @GetMapping("/borrar")
    public String borrarEmpleado(Model model) {
        model.addAttribute("empleado", ee.findAll());
        return "empleados/borrar";
    }

    // POST BORRAR /empleados/borrar/{id}
    @PostMapping("/borrar")
    public String borrar(@PathVariable int id) {
        ee.deleteById(id);
        return "redirect:/empleados";
    }
}
