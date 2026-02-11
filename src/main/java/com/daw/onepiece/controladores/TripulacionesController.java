package com.daw.onepiece.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.daw.onepiece.servicio.interfaces.PirataService;
import com.daw.onepiece.servicio.interfaces.TripulacionService;

@Controller
@RequestMapping("/tripulaciones")
public class TripulacionesController {

    private final TripulacionService tripulacionService;
    private final PirataService pirataService;

    public TripulacionesController(TripulacionService tripulacionService, PirataService pirataService) {
        this.tripulacionService = tripulacionService;
        this.pirataService = pirataService;
    }

    @GetMapping("/listadoTripulaciones")
    public String listadoGet(Model model) {
        model.addAttribute("lista", null);
        return "tripulaciones/listadoTripulaciones";
    }

    @PostMapping("/listadoTripulaciones")
    public String listadoPost(@RequestParam(required = false) String nombre,
                              @RequestParam(required = false) String barco,
                              @RequestParam(required = false) Integer estaActiva,
                              Model model) {
        Boolean soloActivas = (estaActiva != null && estaActiva == 1) ? Boolean.TRUE : null;
        model.addAttribute("lista", tripulacionService.buscarTripulaciones(nombre, barco, soloActivas));
        return "tripulaciones/listadoTripulaciones";
    }

    @GetMapping("/detallesTripulacion")
    public String detalles(@RequestParam("id") Long idTripulacion, Model model) {
        model.addAttribute("tripulacion", tripulacionService.obtenerTripulacion(idTripulacion));
        model.addAttribute("miembros", tripulacionService.listarMiembros(idTripulacion));
        model.addAttribute("piratasActivos", pirataService.listarPiratasActivos());
        return "tripulaciones/detallesTripulacion";
    }

    @PostMapping("/agregarMiembro")
    public String agregarMiembro(@RequestParam Long idTripulacion,
                                 @RequestParam Integer idPirata,
                                 @RequestParam String rol) {
        tripulacionService.agregarMiembro(idTripulacion, idPirata, rol);
        return "redirect:/tripulaciones/detallesTripulacion?id=" + idTripulacion;
    }

    @PostMapping("/eliminarMiembro")
    public String eliminarMiembro(@RequestParam Long idTripulacion,
                                  @RequestParam Integer idPirata) {
        tripulacionService.eliminarMiembro(idTripulacion, idPirata);
        return "redirect:/tripulaciones/detallesTripulacion?id=" + idTripulacion;
    }

    @GetMapping("/insertarTripulacion")
    public String insertarGet(Model model) {
        model.addAttribute("resultado", null);
        return "tripulaciones/insertarTripulacion";
    }

    @PostMapping("/insertarTripulacion")
    public String insertarPost(@RequestParam String nombre,
                               @RequestParam String barco,
                               @RequestParam(required = false) Integer estaActiva,
                               Model model) {
        Boolean activa = (estaActiva != null && estaActiva == 1);
        Long res = tripulacionService.insertarTripulacion(nombre, barco, activa);
        model.addAttribute("resultado", res != null ? res : 0);
        return "tripulaciones/insertarTripulacion";
    }

    @GetMapping("/formularioActualizarTripulaciones")
    public String formActualizarGet(Model model) {
        model.addAttribute("lista", null);
        model.addAttribute("resultado", null);
        return "tripulaciones/actualizarTripulaciones";
    }

    @PostMapping("/formularioActualizarTripulaciones")
    public String formActualizarPost(@RequestParam(required = false) Integer id,
                                     @RequestParam(required = false) String nombre,
                                     @RequestParam(required = false) Integer estaActiva,
                                     Model model) {
        Boolean soloActivas = (estaActiva != null && estaActiva == 1) ? Boolean.TRUE : null;
        model.addAttribute("lista", tripulacionService.buscarTripulaciones(nombre, null, soloActivas)
                .stream()
                .filter(t -> id == null || t.getId().intValue() == id)
                .toList());
        model.addAttribute("resultado", null);
        return "tripulaciones/actualizarTripulaciones";
    }

    @PostMapping("/actualizarTripulacion")
    public String actualizarTripulacion(@RequestParam Long id,
                                        @RequestParam String nombre,
                                        @RequestParam String barco,
                                        @RequestParam(required = false) Integer estaActiva,
                                        Model model) {
        Boolean activa = (estaActiva != null && estaActiva == 1);
        Long res = tripulacionService.actualizarTripulacion(id, nombre, barco, activa);
        model.addAttribute("resultado", res != null ? res : 0);
        model.addAttribute("lista", null);
        return "tripulaciones/actualizarTripulaciones";
    }

    @GetMapping("/formularioBorrarTripulaciones")
    public String formBorrarGet(Model model) {
        model.addAttribute("lista", null);
        model.addAttribute("resultado", null);
        return "tripulaciones/borrarTripulaciones";
    }

    @PostMapping("/formularioBorrarTripulaciones")
    public String formBorrarPost(@RequestParam(required = false) Integer id,
                                 @RequestParam(required = false) String nombre,
                                 Model model) {
        model.addAttribute("lista", tripulacionService.buscarTripulaciones(nombre, null, null)
                .stream()
                .filter(t -> id == null || t.getId().intValue() == id)
                .toList());
        model.addAttribute("resultado", null);
        return "tripulaciones/borrarTripulaciones";
    }

    @PostMapping("/borrarTripulacion")
    public String borrarTripulacion(@RequestParam Long id, Model model) {
        Long res = tripulacionService.borrarTripulacionLogico(id);
        model.addAttribute("resultado", res != null ? res : 0);
        model.addAttribute("lista", null);
        return "tripulaciones/borrarTripulaciones";
    }
}
/*DLM */