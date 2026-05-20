package br.com.fiap3espf.fordsystem.domain.funcionario;

import br.com.fiap3espf.fordsystem.domain.endereco.DadosEndereco;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoFuncionario(
        @NotNull
        Long id,
        String nome,
        String telefone,
        DadosEndereco endereco) {
}