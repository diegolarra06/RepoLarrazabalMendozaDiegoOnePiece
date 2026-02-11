package com.daw.onepiece.controladores;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.daw.onepiece.servicio.interfaces.RecompensaService;
import com.daw.onepiece.servicio.interfaces.TripulacionService;

@Controller
@RequestMapping("/recompensas")
public class RecompensasController {

    private final RecompensaService recompensaService;
    private final TripulacionService tripulacionService;

    public RecompensasController(RecompensaService recompensaService, TripulacionService tripulacionService) {
        this.recompensaService = recompensaService;
        this.tripulacionService = tripulacionService;
    }

    @GetMapping("/listadoRecompensas")
    public String listadoGet(Model model) {
        model.addAttribute("tripulacionesActivas", tripulacionService.listarTripulacionesActivas());
        model.addAttribute("lista", null);
        return "recompensas/listadoRecompensas";
    }

    @PostMapping("/listadoRecompensas")
    public String listadoPost(@RequestParam(required = false) String nombrePirata,
                              @RequestParam(required = false) Long idTripulacion,
                              @RequestParam(required = false) BigDecimal cantidad,
                              @RequestParam(required = false) Integer estaVigente,
                              Model model) {

        Boolean soloVigentes = (estaVigente != null && estaVigente == 1) ? Boolean.TRUE : null;

        model.addAttribute("tripulacionesActivas", tripulacionService.listarTripulacionesActivas());
        model.addAttribute("lista", recompensaService.buscarRecompensas(null, nombrePirata, idTripulacion, cantidad, soloVigentes));
        return "recompensas/listadoRecompensas";
    }

    @GetMapping("/emitirRecompensa")
    public String emitirGet(Model model) {
        model.addAttribute("piratasActivos", recompensaService.listarPiratasActivos());
        model.addAttribute("resultado", null);
        model.addAttribute("error", null);
        return "recompensas/emitirRecompensa";
    }

    @PostMapping("/emitirRecompensa")
    public String emitirPost(@RequestParam Integer idPirata,
                             @RequestParam BigDecimal cantidad,
                             Model model) {
        try {
            Integer res = recompensaService.emitirRecompensa(idPirata, cantidad);
            model.addAttribute("resultado", res);
            model.addAttribute("error", null);
        } catch (Exception e) {
            model.addAttribute("resultado", 0);
            model.addAttribute("error", e.getMessage());
        }
        model.addAttribute("piratasActivos", recompensaService.listarPiratasActivos());
        return "recompensas/emitirRecompensa";
    }

    @GetMapping("/formularioActualizarRecompensas")
    public String formActualizarGet(Model model) {
        model.addAttribute("lista", null);
        model.addAttribute("resultado", null);
        model.addAttribute("piratasActivos", recompensaService.listarPiratasActivos());
        return "recompensas/actualizarRecompensas";
    }

    @PostMapping("/formularioActualizarRecompensas")
    public String formActualizarPost(@RequestParam(required = false) Integer id,
                                     @RequestParam(required = false) String nombrePirata,
                                     @RequestParam(required = false) Integer estaVigente,
                                     Model model) {
        Boolean soloVigentes = (estaVigente != null && estaVigente == 1) ? Boolean.TRUE : null;

        model.addAttribute("lista", recompensaService.buscarRecompensas(id, nombrePirata, null, null, soloVigentes));
        model.addAttribute("resultado", null);
        model.addAttribute("piratasActivos", recompensaService.listarPiratasActivos());
        return "recompensas/actualizarRecompensas";
    }

    @PostMapping("/actualizarRecompensa")
    public String actualizar(@RequestParam Integer id,
                             @RequestParam Integer idPirata,
                             @RequestParam BigDecimal cantidad,
                             @RequestParam(required = false) Integer estaVigente,
                             Model model) {
        Boolean vigente = (estaVigente != null && estaVigente == 1);
        Integer res = recompensaService.actualizarRecompensa(id, idPirata, cantidad, vigente);
        model.addAttribute("resultado", res);
        model.addAttribute("lista", null);
        model.addAttribute("piratasActivos", recompensaService.listarPiratasActivos());
        return "recompensas/actualizarRecompensas";
    }

    @GetMapping("/formularioBorrarRecompensas")
    public String formBorrarGet(Model model) {
        model.addAttribute("lista", null);
        model.addAttribute("resultado", null);
        return "recompensas/borrarRecompensas";
    }

    @PostMapping("/formularioBorrarRecompensas")
    public String formBorrarPost(@RequestParam(required = false) Integer id,
                                 @RequestParam(required = false) String nombrePirata,
                                 Model model) {
        model.addAttribute("lista", recompensaService.buscarRecompensas(id, nombrePirata, null, null, null));
        model.addAttribute("resultado", null);
        return "recompensas/borrarRecompensas";
    }

    @PostMapping("/borrarRecompensa")
    public String borrar(@RequestParam Integer id, Model model) {
        Integer res = recompensaService.borrarRecompensaLogico(id);
        model.addAttribute("resultado", res);
        model.addAttribute("lista", null);
        return "recompensas/borrarRecompensas";
    }
}
/*DLM */