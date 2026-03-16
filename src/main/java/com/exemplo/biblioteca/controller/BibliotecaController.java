package com.exemplo.biblioteca.controller;

import com.exemplo.biblioteca.model.Livro;
import com.exemplo.biblioteca.service.BibliotecaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
@RequestMapping("/livros")
public class BibliotecaController {

    private final BibliotecaService bibliotecaService;

    public BibliotecaController(BibliotecaService bibliotecaService) {
        this.bibliotecaService = bibliotecaService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String filtro, Model model) {
        List<Livro> livros;

        // Atividade 1 - Tarefa 1: Lógica de Filtro [cite: 6, 8]
        if ("disponiveis".equals(filtro)) {
            livros = bibliotecaService.listarDisponiveis();
        } else if ("indisponiveis".equals(filtro)) {
            livros = bibliotecaService.listarIndisponiveis();
        } else {
            livros = bibliotecaService.listarTodos();
        }

        // Atividade 1 - Tarefa 3: Contador [cite: 23, 27]
        long total = bibliotecaService.listarTodos().size();
        long disponiveis = bibliotecaService.listarDisponiveis().size();
        long indisponiveis = total - disponiveis;

        model.addAttribute("livros", livros);
        model.addAttribute("filtroAtivo", filtro); // Para o th:classappend [cite: 21, 22]
        model.addAttribute("total", total);
        model.addAttribute("disponiveis", disponiveis);
        model.addAttribute("indisponiveis", indisponiveis);

        return "lista"; // Refere-se a src/main/resources/templates/lista.html
    }
}