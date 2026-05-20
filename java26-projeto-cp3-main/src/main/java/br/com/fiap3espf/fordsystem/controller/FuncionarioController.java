package br.com.fiap3espf.fordsystem.controller;

import br.com.fiap3espf.fordsystem.domain.funcionario.*;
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
@RequestMapping("/funcionarios")
public class FuncionarioController {
    @Autowired
    private FuncionarioRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoFuncionario> cadastrarFuncionario(
            @RequestBody @Valid DadosCadastroFuncionario dados,
            UriComponentsBuilder uriBuilder) {
        Funcionario funcionario = new Funcionario(dados);
        Funcionario saved = repository.save(funcionario);
        URI uri = uriBuilder.buildAndExpand("/funcionarios/{id}").toUri();
        DadosDetalhamentoFuncionario dto = new DadosDetalhamentoFuncionario(saved);
        return ResponseEntity.created(uri).body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemFuncionario>> listarFuncionarios(
            @PageableDefault(size = 10, sort = "nome") Pageable paginacao) {
        Page page = repository.findAllByAtivoTrue(paginacao).map(DadosListagemFuncionario::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoFuncionario> detalharFuncionario(@PathVariable Long id) {
        Funcionario funcionario = repository.getReferenceById(id);
        return ResponseEntity.ok(new DadosDetalhamentoFuncionario(funcionario));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoFuncionario> atualizarFuncionario(@RequestBody @Valid DadosAtualizacaoFuncionario dados) {
        Funcionario funcionario = repository.getReferenceById(dados.id());
        funcionario.atualizarInformacoes(dados);
        Funcionario saved = repository.save(funcionario);
        return ResponseEntity.ok(new DadosDetalhamentoFuncionario(saved));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> excluirFuncionario(@PathVariable Long id) {
        Funcionario funcionario = repository.getReferenceById(id);
        funcionario.excluir();
        repository.save(funcionario);
        return ResponseEntity.noContent().build();
    }
}