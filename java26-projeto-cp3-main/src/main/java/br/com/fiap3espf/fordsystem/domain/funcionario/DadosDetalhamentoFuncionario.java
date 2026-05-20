package br.com.fiap3espf.fordsystem.domain.funcionario;

import br.com.fiap3espf.fordsystem.domain.endereco.DadosEndereco;

public record DadosDetalhamentoFuncionario(
        Long id,
        String nome,
        String email,
        String telefone,
        String cpf,
        Cargo cargo,
        DadosEndereco endereco,
        boolean ativo) {
    public DadosDetalhamentoFuncionario(Funcionario funcionario) {
        this(
                funcionario.getId(),
                funcionario.getNome(),
                funcionario.getEmail(),
                funcionario.getTelefone(),
                funcionario.getCpf(),
                funcionario.getCargo(),
                new DadosEndereco(funcionario.getEndereco()),
                funcionario.isAtivo()
        );
    }
}