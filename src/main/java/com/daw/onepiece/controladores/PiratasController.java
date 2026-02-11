package com.daw.onepiece.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.daw.onepiece.servicio.interfaces.PirataService;

import java.time.LocalDate;

@Controller
@RequestMapping("/piratas")
public class PiratasController {

    private final PirataService pirataService;

    public PiratasController(PirataService pirataService) {
        this.pirataService = pirataService;
    }

    @GetMapping("/listadoPiratas")
    public String listadoPiratasGet(Model model) {
        model.addAttribute("lista", null);
        return "piratas/listadoPiratas";
    }

    @PostMapping("/listadoPiratas")
    public String listadoPiratasPost(@RequestParam(required = false) Integer id,
                                     @RequestParam(required = false) String nombre,
                                     @RequestParam(required = false) String frutaDiablo,
                                     @RequestParam(required = false) Integer activo,
                                     Model model) {

        Boolean soloActivos = (activo != null && activo == 1) ? Boolean.TRUE : null;
        model.addAttribute("lista", pirataService.buscarPiratas(id, nombre, frutaDiablo, soloActivos));
        return "piratas/listadoPiratas";
    }

    @GetMapping("/insertarPirata")
    public String insertarPirataGet(Model model) {
        model.addAttribute("desplegableIslas", pirataService.listarIslas());
        model.addAttribute("resultado", null);
        return "piratas/insertarPirata";
    }

    @PostMapping("/insertarPirata")
    public String insertarPirataPost(@RequestParam String nombre,
                                     @RequestParam(required = false) String frutaDiablo,
                                     @RequestParam LocalDate fechaNacimiento,
                                     @RequestParam("islas") Integer idIsla,
                                     @RequestParam(required = false) Integer activo,
                                     Model model) {

        Boolean estaActivo = (activo != null && activo == 1);
        Integer res = pirataService.insertarPirata(nombre, frutaDiablo, fechaNacimiento, idIsla, estaActivo);

        model.addAttribute("desplegableIslas", pirataService.listarIslas());
        model.addAttribute("resultado", res);
        return "piratas/insertarPirata";
    }

    @GetMapping("/formularioActualizarPiratas")
    public String formularioActualizarGet(Model model) {
        model.addAttribute("lista", null);
        model.addAttribute("resultado", null);
        model.addAttribute("desplegableIslas", pirataService.listarIslas());
        return "piratas/actualizarPiratas";
    }

    @PostMapping("/formularioActualizarPiratas")
    public String formularioActualizarPost(@RequestParam(required = false) Integer id,
                                           @RequestParam(required = false) String nombre,
                                           @RequestParam(required = false) String frutaDiablo,
                                           @RequestParam(required = false) Integer activo,
                                           Model model) {

        Boolean soloActivos = (activo != null && activo == 1) ? Boolean.TRUE : null;
        model.addAttribute("lista", pirataService.buscarPiratas(id, nombre, frutaDiablo, soloActivos));
        model.addAttribute("resultado", null);
        model.addAttribute("desplegableIslas", pirataService.listarIslas());
        return "piratas/actualizarPiratas";
    }

    @PostMapping("/actualizarPirata")
    public String actualizarPirata(@RequestParam Integer id,
                                   @RequestParam String nombre,
                                   @RequestParam(required = false) String frutaDiablo,
                                   @RequestParam LocalDate fechaNacimiento,
                                   @RequestParam("isla") Integer idIsla,
                                   @RequestParam(required = false) Integer activo,
                                   Model model) {

        Boolean estaActivo = (activo != null && activo == 1);
        Integer res = pirataService.actualizarPirata(id, nombre, frutaDiablo, fechaNacimiento, idIsla, estaActivo);

        model.addAttribute("resultado", res);
        model.addAttribute("lista", null);
        model.addAttribute("desplegableIslas", pirataService.listarIslas());
        return "piratas/actualizarPiratas";
    }

    @GetMapping("/formularioBorrarPiratas")
    public String formularioBorrarGet(Model model) {
        model.addAttribute("lista", null);
        model.addAttribute("resultado", null);
        return "piratas/borrarPiratas";
    }

    @PostMapping("/formularioBorrarPiratas")
    public String formularioBorrarPost(@RequestParam(required = false) Integer id,
                                       @RequestParam(required = false) String nombre,
                                       Model model) {

        model.addAttribute("lista", pirataService.buscarPiratas(id, nombre, null, null));
        model.addAttribute("resultado", null);
        return "piratas/borrarPiratas";
    }

    @PostMapping("/borrarPirata")
    public String borrarPirata(@RequestParam Integer id, Model model) {
        Integer res = pirataService.borrarPirataLogico(id);
        model.addAttribute("resultado", res);
        model.addAttribute("lista", null);
        return "piratas/borrarPiratas";
    }
}

/*DLM */