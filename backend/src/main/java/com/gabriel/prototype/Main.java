package com.gabriel.prototype;

import com.gabriel.prototype.models.Usuario;

/**
 * Presentation para menus e leitura/formatação de inputs
 * Services para validação de campos obrigatórios e regras de negócio envolvendo estados de objetos
 * ou relacionamento entre eles
 * Models para armazenar as informações válidas das principais entidades e fazer checagens simples de inte-
 * gridade do objeto.
 * Repositories para montar as querys e sql e mandar para o banco.
 * Database representa a conexão com o banco de dados
 * Exceptions representa exceções personalizadas
 * **/
public class Main {
    public static Usuario usuarioLogado;
    public static void main(String[] args) {
        // Ao iniciar pela primeira vez, o usuário é criado e é acessível por todo o sistema
    }
}