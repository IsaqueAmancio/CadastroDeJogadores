package net.fut.CadastroDeJogadores;

import jakarta.persistence.*;

@Entity
@Table(name="tb_cadastro")
public class JogadorModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String nome;

    String email;

    String idade;


    public JogadorModel() {
    }

    public JogadorModel(String email, String nome, String idade) {
        this.email = email;
        this.nome = nome;
        this.idade = idade;
    }
}
