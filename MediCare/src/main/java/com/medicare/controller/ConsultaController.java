package com.medicare.controller;

import com.medicare.domain.CitaMedica;
import com.medicare.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final CitaMedicaService citaMedicaService;

    @Autowired
    public ConsultaController(CitaMedicaService citaMedicaService) {
        this.citaMedicaService = citaMedicaService;
    }

    @GetMapping
    public String consultas(Model model) {
        model.addAttribute("totalActivas", citaMedicaService.contarActivas());
        if (!model.containsAttribute("resultados")) {
            model.addAttribute("resultados", Collections.emptyList());
        }
        return "consultas/consultas";
    }

    @GetMapping("/por-estado")
    public String porEstado(@RequestParam Boolean activa, Model model) {
        List<CitaMedica> resultados = citaMedicaService.buscarPorEstado(activa);
        model.addAttribute("resultados", resultados);
        model.addAttribute("tipoConsulta", "Citas con estado: " + (activa ? "Activas" : "Inactivas"));
        model.addAttribute("totalActivas", citaMedicaService.contarActivas());
        return "consultas/consultas";
    }

    @GetMapping("/por-fechas")
    public String porFechas(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
                             @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin,
                             Model model) {
        List<CitaMedica> resultados = citaMedicaService.buscarPorRangoFechas(inicio, fin);
        model.addAttribute("resultados", resultados);
        model.addAttribute("tipoConsulta", "Citas entre " + inicio + " y " + fin);
        model.addAttribute("totalActivas", citaMedicaService.contarActivas());
        return "consultas/consultas";
    }

    @GetMapping("/por-especialidad")
    public String porEspecialidad(@RequestParam String especialidad, Model model) {
        List<CitaMedica> resultados = citaMedicaService.buscarPorEspecialidad(especialidad);
        model.addAttribute("resultados", resultados);
        model.addAttribute("tipoConsulta", "Citas con especialidad que contiene: " + especialidad);
        model.addAttribute("totalActivas", citaMedicaService.contarActivas());
        return "consultas/consultas";
    }
}
