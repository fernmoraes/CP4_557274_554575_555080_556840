/*
José Guilherme RM557274
Gabriel Terra Lilla RM554575
Fernando Navajas Moraes RM555080
Paulo Akira Okama RM556840
 */
package br.com.fiap.bean;

import java.io.IOException;

/**
 * Interface que define operações básicas de persistência
 * para objetos DragonBallSuper usando arquivo texto.
 */
public interface IDBSuper {

    /**
     * Lê os dados do personagem a partir de um arquivo texto.
     * O arquivo deve estar no diretório informado e se chamar
     * nome_do_personagem + ".txt".
     *
     * @param path caminho da pasta onde está o arquivo
     * @return a própria instância preenchida com os dados lidos
     * @throws IOException se ocorrer erro de acesso ou leitura
     */
    DragonBallSuper ler(String path) throws IOException;

    /**
     * Grava os dados do personagem em um arquivo texto.
     * O arquivo será criado/atualizado no diretório informado
     * com o nome nome_do_personagem + ".txt".
     *
     * @param path caminho da pasta onde o arquivo será gravado
     * @return mensagem de sucesso ou de erro da operação
     */
    String gravar(String path);
}
