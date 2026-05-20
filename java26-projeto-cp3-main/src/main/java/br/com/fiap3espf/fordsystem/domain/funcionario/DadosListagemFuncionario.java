package br.com.fiap3espf.fordsystem.domain.funcionario;

public record DadosListagemFuncionario(
        Long id,
        String nome,
        String email,
        String cpf,
        Cargo cargo) {
    public DadosListagemFuncionario(Funcionario funcionario) {
        this(
                funcionario.getId(),
                funcionario.getNome(),
                funcionario.getEmail(),
                funcionario.getCpf(),
                funcionario.getCargo()
        );
    }
}