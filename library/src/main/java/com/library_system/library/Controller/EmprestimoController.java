package com.library_system.library.Controller;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.library_system.library.Service.EmprestimoService;
import com.library_system.library.dto.emprestimo.EmprestimoRequestDTO;
import com.library_system.library.dto.emprestimo.EmprestimoResponseDTO;
import com.library_system.library.entity.Emprestimo;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/emprestimos")

public class EmprestimoController {
      private final EmprestimoService service;

    public EmprestimoController(EmprestimoService service) {
        this.service = service;
    }

    @PostMapping
    public EmprestimoResponseDTO realizarEmprestimo( @Valid @RequestBody EmprestimoRequestDTO dto) {
        return service.realizarEmprestimo(dto);
    }

    @GetMapping
    public List<Emprestimo> listarEmprestimos() {
        return service.listarEmprestimos();
    }

    @GetMapping("/{id}")
    public Emprestimo buscarEmprestimoPorId(@PathVariable Long id) {
        return service.buscarEmprestimoPorId(id);
    }

    @PutMapping("/{id}/devolucao")
    public Emprestimo registrarDevolucao(@PathVariable EmprestimoRequestDTO dto) {
        return service.registrarDevolucao(dto);
    }

    @DeleteMapping("/{id}")
    public void deletarEmprestimo(@PathVariable Long id) {
        service.deletarEmprestimo(id);
    }
    
}
