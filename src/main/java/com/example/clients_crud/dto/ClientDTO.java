package com.example.clients_crud.dto;

import java.time.LocalDate;

import com.example.clients_crud.entities.Client;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

public class ClientDTO {

  private Long id;

  @NotBlank(message = "Nome não pode ser vazio")
  private String name;
  private String cpf;
  private Double income;

  @PastOrPresent(message = "A data de Nascimento não pode ser futura")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate birthDate;

  private Integer children;

  public ClientDTO() {
  }

  public ClientDTO(Long id, @NotBlank(message = "Nome não pode ser vazio") String name, String cpf, Double income,
      LocalDate birthDate, Integer children) {
    this.id = id;
    this.name = name;
    this.cpf = cpf;
    this.income = income;
    this.birthDate = birthDate;
    this.children = children;
  }

  public ClientDTO(Client entity) {
    id = entity.getId();
    name = entity.getName();
    cpf = entity.getCpf();
    income = entity.getIncome();
    birthDate = entity.getBirthDate();
    children = entity.getChildren();
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getCpf() {
    return cpf;
  }

  public Double getIncome() {
    return income;
  }

  public LocalDate getBirthDate() {
    return birthDate;
  }

  public Integer getChildren() {
    return children;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setCpf(String cpf) {
    this.cpf = cpf;
  }

  public void setIncome(Double income) {
    this.income = income;
  }

  public void setBirthDate(LocalDate birthDate) {
    this.birthDate = birthDate;
  }

  public void setChildren(Integer children) {
    this.children = children;
  }

}
