package com.homeoffice.CadastroDeNinjas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Controller {
   @GetMapping("/boasVindas")
    public String Saudacao() {
       return "Ola, aluno, seja bem-vindo!!";
    }
}
