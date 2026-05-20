package br.com.fiap3espf.fordsystem.domain.cliente;

import br.com.fiap3espf.fordsystem.domain.endereco.DadosEndereco;
import br.com.fiap3espf.fordsystem.domain.funcionario.Cargo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DadosCadastroCliente(
        @NotBlank
        String nome,

        @NotBlank
        @Email
        String email,

        @NotBlank
        String telefone,

        @NotBlank
        @Pattern(regexp = "\\d{9,11}")
        String cnh,

        @NotNull
        ModeloCarro modeloCarro,

        @Valid
        DadosEndereco endereco){
}
