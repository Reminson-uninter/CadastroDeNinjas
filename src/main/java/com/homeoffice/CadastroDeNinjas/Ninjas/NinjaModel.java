package com.homeoffice.CadastroDeNinjas.Ninjas;

import com.homeoffice.CadastroDeNinjas.Missoes.MissoesModel;
import jakarta.persistence.*;

<<<<<<< HEAD
@Entity
=======
import java.util.List;

//Entity transfoma uma classe em uma entidade do DB
@Entity
//Tabela da entidade
>>>>>>> 096ba72ba3a16088481e0a078cb2a9e286422f01
@Table(name = "tb_cadastro_de_ninjas")
public class NinjaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private int idade;
    private List<MissoesModel> missoes;

    //@ManyToOne Um ninja tem uma unica missão
    @ManyToOne
    @JoinColumn(name = "missoes_id") //foreing key ou chave estrangeira
    private MissoesModel missoes;

    public NinjaModel() {
    }

    public NinjaModel(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public MissoesModel getMissoes() {
        return missoes;
    }

    public void setMissoes(MissoesModel missoes) {
        this.missoes = missoes;
    }
}