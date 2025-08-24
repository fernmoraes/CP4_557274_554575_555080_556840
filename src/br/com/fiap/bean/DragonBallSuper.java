/*
José Guilherme RM557274
Gabriel Terra Lilla RM554575
Fernando Navajas Moraes RM555080
Paulo Akira Okama RM556840
 */
package br.com.fiap.bean;

import java.io.*;

/**
 * Classe de modelo do personagem e implementação das operações
 * de leitura e gravação em arquivo texto (uma informação por linha).
 */
public class DragonBallSuper implements IDBSuper {
    // Dados do personagem
    private String nome_do_personagem;
    private int ki;
    private int tecnicas;
    private int velocidade;
    private int transformacoes;

    /** Construtor padrão sem parâmetros. */
    public DragonBallSuper() {
    }

    /** @return nome do personagem */
    public String getNome_do_personagem() {
        return nome_do_personagem;
    }

    /**
     * Define o nome do personagem.
     * Observação: também é usado para formar o nome do arquivo.
     * @param nome_do_personagem nome do personagem
     */
    public void setNome_do_personagem(String nome_do_personagem) {
        this.nome_do_personagem = nome_do_personagem;
    }

    /** @return ki do personagem */
    public int getKi() {
        return ki;
    }

    /** @param ki valor do ki do personagem */
    public void setKi(int ki) {
        this.ki = ki;
    }

    /** @return técnicas do personagem */
    public int getTecnicas() {
        return tecnicas;
    }

    /** @param tecnicas lista/descrição das técnicas */
    public void setTecnicas(int tecnicas) {
        this.tecnicas = tecnicas;
    }

    /** @return velocidade do personagem */
    public int getVelocidade() {
        return velocidade;
    }

    /** @param velocidade valor/descrição da velocidade */
    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    /** @return transformações do personagem */
    public int getTransformacoes() {
        return transformacoes;
    }

    /** @param transformacoes quantidade/descrição das transformações */
    public void setTransformacoes(int transformacoes) {
        this.transformacoes = transformacoes;
    }

    /**
     * Lê os dados do arquivo path + "/" + nome_do_personagem + ".txt"
     * e preenche os atributos na mesma ordem em que foram gravados.
     *
     * Pré-condição: nome_do_personagem já deve estar definido.
     *
     * @param path diretório onde o arquivo está salvo
     * @return esta instância com os campos preenchidos
     * @throws IOException se o arquivo não existir ou houver falha de leitura
     */
    @Override
    public DragonBallSuper ler(String path) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path + "/" + nome_do_personagem + ".txt"));
        nome_do_personagem = br.readLine();
        ki = Integer.parseInt(br.readLine());
        tecnicas = Integer.parseInt(br.readLine());
        velocidade = Integer.parseInt(br.readLine());
        transformacoes = Integer.parseInt(br.readLine());
        br.close();
        return this;
    }

    /**
     * Grava os dados no arquivo path + "/" + nome_do_personagem + ".txt".
     * Cria o diretório se ele não existir (um nível).
     *
     * @param path diretório onde o arquivo será salvo
     * @return mensagem indicando sucesso ou explicando a falha
     */
    @Override
    public String gravar(String path) {
        try {
            File dir = new File(path);
            if (!dir.exists()) {
                dir.mkdir();
            }
            PrintWriter pw = new PrintWriter(path + "/" + nome_do_personagem + ".txt");
            pw.println(nome_do_personagem);
            pw.println(ki);
            pw.println(tecnicas);
            pw.println(velocidade);
            pw.println(transformacoes);
            pw.flush(); // Economiza Memória
            pw.close();
            return "Arquivo gravado com sucesso!";
        } catch (IOException e){
            return "Falha ao gravar arquivo: " + e.getMessage();
        }
    }
}
