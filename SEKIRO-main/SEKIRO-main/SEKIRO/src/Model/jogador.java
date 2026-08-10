/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class jogador {
    
        private int id, vida;
        private String nome;

    public jogador(int id, int vida, String nome) {
        this.id = id;
        this.vida = vida;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    
    @Override
    public String toString() {
        return "jogador{" + "id=" + id + ", vida=" + vida + ", nome=" + nome + '}';
    }
        
        

    
    
    
}
