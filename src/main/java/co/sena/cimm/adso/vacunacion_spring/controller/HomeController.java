package co.sena.cimm.adso.vacunacion_spring.controller;

import java.time.LocalTime;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import co.sena.cimm.adso.vacunacion_spring.repository.PacienteRepository;
import co.sena.cimm.adso.vacunacion_spring.repository.VacunaRepository;

@Controller
public class HomeController {

    private final PacienteRepository pacienteRepository;
    private final VacunaRepository vacunaRepository;
    private final MessageSource messageSource;

    public HomeController(PacienteRepository pacienteRepository,
            VacunaRepository vacunaRepository,
            MessageSource messageSource) {
        this.pacienteRepository = pacienteRepository;
        this.vacunaRepository = vacunaRepository;
        this.messageSource = messageSource;
    }

    @GetMapping("/")
    public String home(Model model) {
        // Estadísticas
        model.addAttribute("totalPacientes", pacienteRepository.count());
        model.addAttribute("totalVacunas", vacunaRepository.count());
        // Puedes agregar más datos para citasHoy, vacunadosSemana, etc.

        LocalTime now = LocalTime.now();
        String saludoKey;
        if (now.isBefore(LocalTime.NOON)) {
            saludoKey = "saludo.morning";
        } else if (now.isBefore(LocalTime.of(18, 0))) {
            saludoKey = "saludo.afternoon";
        } else {
            saludoKey = "saludo.evening";
        }

        String saludo = messageSource.getMessage(saludoKey, null, LocaleContextHolder.getLocale());
        model.addAttribute("saludo", saludo);

        return "index";
    }

    private String getSaludoKeyByHour() {
        LocalTime now = LocalTime.now();
        if (now.isBefore(LocalTime.NOON)) {
            return "saludo.morning";
        } else if (now.isBefore(LocalTime.of(18, 0))) {
            return "saludo.afternoon";
        } else {
            return "saludo.evening";
        }
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/login-error")
    public String loginError(Model model) {
        model.addAttribute("error", true);
        return "login";
    }
}
