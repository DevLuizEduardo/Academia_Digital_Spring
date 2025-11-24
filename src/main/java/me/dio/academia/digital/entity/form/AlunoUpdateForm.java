package me.dio.academia.digital.entity.form;

import java.time.LocalDate;

public class AlunoUpdateForm {

  private String nome;

  private String bairro;

  private LocalDate dataDeNascimento;

    public String getNome() {
        return nome;
    }

    public String getBairro() {
        return bairro;
    }

    public LocalDate getDataDeNascimento() {
        return dataDeNascimento;
    }
}
