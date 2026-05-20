package br.com.fiap3espf.fordsystem.controller;

import br.com.fiap3espf.fordsystem.domain.cliente.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    @Autowired
    private ClienteRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoCliente> cadastrarCliente(
            @RequestBody @Valid DadosCadastroCliente dados,
            UriComponentsBuilder uriBuilder) {
        Cliente cliente = new Cliente(dados);
        Cliente saved = repository.save(cliente);
        URI uri = uriBuilder.buildAndExpand("/cliente/{id}").toUri();
        DadosDetalhamentoCliente dto = new DadosDetalhamentoCliente(saved);
        return ResponseEntity.created(uri).body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemCliente>> listarCliente(
            @PageableDefault(size = 10, sort = "nome") Pageable paginacao) {
        Page page = repository.findAllByAtivoTrue(paginacao).map(DadosListagemCliente::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoCliente> detalharCliente(@PathVariable Long id) {
        Cliente cliente = repository.getReferenceById(id);
        return ResponseEntity.ok(new DadosDetalhamentoCliente(cliente));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoCliente> atualizarCliente(@RequestBody @Valid DadosAtualizacaoCliente dados) {
        Cliente cliente = repository.getReferenceById(dados.id());
        cliente.atualizarInformacoes(dados);
        Cliente saved = repository.save(cliente);
        return ResponseEntity.ok(new DadosDetalhamentoCliente(saved));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> excluirCliente(@PathVariable Long id) {
        Cliente cliente = repository.getReferenceById(id);
        cliente.excluir();
        repository.save(cliente);
        return ResponseEntity.noContent().build();
    }
}
