package Robo;

import Efeitos.Efeito;
import Operacoes.ModoOperacao;

public abstract class Robo{
    // Estados
    private String nome;
    private int id;
    private int bateria;

    // Construtor
    public Robo(String nome, int id, int bateria){
        if (nome == null) {
            throw new IllegalArgumentException("O nome do robô não pode ser nulo");
        }

        if (id < 0) {
            throw new IllegalArgumentException("O id do robô não pode ser negativo");
        }

        if (bateria < 0 || bateria > 100){
            throw new IllegalArgumentException("A bateria do robô deve estar entre 0 e 100");
        }

        this.nome = nome;
        this.id = id;
        this.bateria = bateria;
    }

    // Métodos
    public void ligar(){
        System.out.printf("%s foi ligado\n", nome);
    }

    protected void realizarMovimento(){
        System.out.printf("%s se moveu\n", nome);
    }

    protected void verificarBateria(){
        if(getBateria() < 20){
            System.out.println("ALERTA: O robô '" + getNome() + "' precisar ser carregado\nBateria atual em " + getBateria() + "%");
        }
    }

    public void mover(){
        realizarMovimento();
        verificarBateria();
    }

    public void exibirStatus(){
        System.out.println("------------\nStatus atual\n------------");
        System.out.printf("nome: %s\nid: %d\nbateria: %s\n", nome, id, bateria);
    }

    protected void bateria(int quantidade){
        bateria = bateria + quantidade;

        if(bateria > 100){
            bateria = 100;
        }
        else if(bateria < 0){
            bateria = 0;
        }
    }

    public void ativarModo(ModoOperacao modo){
        if(modo == null){
            throw new IllegalArgumentException("O modo não pode ser nulo");
        }

        bateria(modo.calcularGasto(this));
        verificarBateria();
    }

    public void receberEfeito(Efeito efeito){
        if(efeito == null){
            throw new IllegalArgumentException("O efeito não pode ser nulo");
        }

        bateria(efeito.aplicarEfeito(this));
        verificarBateria();
    }

    // Getters
    public String getNome(){
        return nome;
    }

    public int getBateria(){
        return bateria;
    }

    public int getId(){
        return id;
    }

    // Setters
    public void setNome(String nome){
        if (nome == null) {
            throw new IllegalArgumentException("O novo nome não pode ser null");
        }
        
        this.nome = nome;
    }
}