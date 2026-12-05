package com.JMD.JMD.usuario.controller;

import com.JMD.JMD.usuario.business.NotaFiscalService;
import com.JMD.JMD.usuario.infrastructure.entity.Cliente;
import com.JMD.JMD.usuario.infrastructure.entity.NotaFiscal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/notaFiscal")
public class NotaFiscalController {

    private final NotaFiscalService notaFiscalService;

    @PostMapping
    public ResponseEntity<NotaFiscal> salvar(@RequestBody NotaFiscal notaFiscal){
        NotaFiscal novaNota = notaFiscalService.salvar(notaFiscal);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaNota);
    }
    @GetMapping
    public ResponseEntity<List<NotaFiscal>> listarTodos() {
        return ResponseEntity.ok(notaFiscalService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotaFiscal> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(notaFiscalService.buscarPorId(id));
    }
    @PostMapping("/lote")
    public ResponseEntity<List<NotaFiscal>> salvarLote(@RequestBody List<NotaFiscal> notasFiscais) {
        List<NotaFiscal> salvas = notasFiscais.stream()
                .map(notaFiscalService::salvar)
                .toList();
        return ResponseEntity.status(HttpStatus.CREATED).body(salvas);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotaFiscal> alterar(@PathVariable Long id, @RequestBody NotaFiscal notaFiscal) {
        return ResponseEntity.ok(notaFiscalService.alterar(id, notaFiscal));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        notaFiscalService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
