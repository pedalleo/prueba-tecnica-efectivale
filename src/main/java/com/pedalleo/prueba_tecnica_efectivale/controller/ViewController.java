package com.pedalleo.prueba_tecnica_efectivale.controller;

import com.pedalleo.prueba_tecnica_efectivale.service.ClienteService;
import com.pedalleo.prueba_tecnica_efectivale.service.ConsignatarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ViewController {

    private final ClienteService clienteService;

    private final ConsignatarioService consignatarioService;

    @GetMapping("/")
    public String home() {

        return "redirect:/clientes";
    }

    @GetMapping("/clientes")
    public String clientesView(Model model) {

        model.addAttribute("clientes", clienteService.findLast5Clientes());

        return "clientes";
    }

    @GetMapping("/consignatarios")
    public String consignatariosView(Model model) {

        model.addAttribute("consignatarios", consignatarioService.findLast5Consignatarios());

        return "consignatarios";
    }

}
