package co.sena.cimm.adso.vacunacion_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import co.sena.cimm.adso.vacunacion_spring.model.Vacuna;
import co.sena.cimm.adso.vacunacion_spring.service.VacunaService;

@Controller
@RequestMapping("/vacunas")
public class VacunaController {

    private final VacunaService vacunaService;

    public VacunaController(VacunaService vacunaService) {
        this.vacunaService = vacunaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("vacunas", vacunaService.listarTodas());
        return "vacunas/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("vacuna", new Vacuna());
        return "vacunas/formulario";
    }

    @PostMapping
    public String guardar(@ModelAttribute Vacuna vacuna,
                          RedirectAttributes redirectAttr) {
        vacunaService.guardar(vacuna);
        redirectAttr.addFlashAttribute("mensaje", "Vacuna guardada correctamente");
        return "redirect:/vacunas";
    }

    @GetMapping("/{id}/editar")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("vacuna", vacunaService.buscarPorId(id));
        return "vacunas/formulario";
    }

    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute Vacuna vacuna,
                             RedirectAttributes redirectAttr) {
        vacuna.setId(id);
        vacunaService.guardar(vacuna);
        redirectAttr.addFlashAttribute("mensaje", "Vacuna actualizada");
        return "redirect:/vacunas";
    }

    @GetMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id,
                           RedirectAttributes redirectAttr) {
        vacunaService.eliminar(id);
        redirectAttr.addFlashAttribute("mensaje", "Vacuna eliminada");
        return "redirect:/vacunas";
    }
}