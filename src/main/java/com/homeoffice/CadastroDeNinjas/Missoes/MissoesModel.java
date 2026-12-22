package com.homeoffice.CadastroDeNinjas.Missoes;

<<<<<<< HEAD
import com.homeoffice.CadastroDeNinjas.Ninjas.NinjaModel;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "tb_cadastro_missoes")
public class MissoesModel {

    @Id // Para preenchimento de id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String dificuldade;

    // @OneToMany: uma missão pode ter vários ninjas
    @OneToMany(mappedBy = "missoes") //mappedBy é usado para conectar duas tabelas por meio de chave estrangeira
    private List<NinjaModel> ninjas;

    public MissoesModel() {
    }

=======
import jakarta.persistence.*;

@Entity
@Table(name = "tb_cadastro_missoes")
public class MissoesModel {
    @Id //Para preenchimento de id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String dificuldade;
    private  String ninja;

    public MissoesModel() {

    }
>>>>>>> 096ba72ba3a16088481e0a078cb2a9e286422f01
    public MissoesModel(String nome, String dificuldade) {
        this.nome = nome;
        this.dificuldade = dificuldade;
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

    public String getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
    }
<<<<<<< HEAD

    public List<NinjaModel> getNinjas() {
        return ninjas;
    }

    public void setNinjas(List<NinjaModel> ninjas) {
        this.ninjas = ninjas;
    }
}
=======
    public String getNinja() {
        return ninja;
    }
    public void setNinja(String ninja) {
        this.ninja = ninja;
    }
}
>>>>>>> 096ba72ba3a16088481e0a078cb2a9e286422f01
