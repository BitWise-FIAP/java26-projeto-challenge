package br.com.fiap3espf.fordsystem.domain.cliente;

import br.com.fiap3espf.fordsystem.domain.endereco.DadosEndereco;

public record DadosDetalhamentoCliente(
        Long id,
        String nome,
        String email,
        String telefone,
        String cnh,
        ModeloCarro modeloCarro,
        DadosEndereco endereco,
        boolean ativo) {
    public DadosDetalhamentoCliente(Cliente cliente) {
        this(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getTelefone(),
                cliente.getCnh(),
                cliente.getModeloCarro(),
                new DadosEndereco(cliente.getEndereco()),
                cliente.isAtivo()
        );
    }
}
