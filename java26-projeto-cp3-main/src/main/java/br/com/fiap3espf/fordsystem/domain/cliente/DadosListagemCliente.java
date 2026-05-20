package br.com.fiap3espf.fordsystem.domain.cliente;

public record DadosListagemCliente(
        Long id,
        String nome,
        String email,
        String cnh,
        ModeloCarro modeloCarro) {
    public DadosListagemCliente(Cliente cliente) {
        this(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getCnh(),
                cliente.getModeloCarro()
        );
    }
}