/*
José Guilherme RM557274
Gabriel Terra Lilla RM554575
Fernando Navajas Moraes RM555080
Paulo Akira Okama RM556840
 */
package br.com.fiap.main;

import br.com.fiap.bean.DragonBallSuper;
import javax.swing.*;
import java.io.IOException;

/**
 * Classe com o método main que realiza a interação com o usuário
 * via JOptionPane para cadastrar ou consultar um personagem.
 *
 * Fluxo geral:
 * 1) Mostrar menu (1 - Cadastrar, 2 - Consultar).
 * 2) Pedir caminho da pasta e nome do personagem.
 * 3) Executar a operação escolhida e exibir mensagens.
 * 4) Perguntar se deseja continuar; caso não, encerrar.
 */
public class UsaDBSuper {

    /**
     * Ponto de entrada da aplicação.
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        String nome_do_personagem, aux, path;
        int  ki, tecnicas, velocidade, transformacao, opcao;
        DragonBallSuper dragonBallSuper;
        do {
            try {
                aux = JOptionPane.showInputDialog("Escolha:\n1.Cadastrar\n2.Consultar");
                opcao = Integer.parseInt(aux);

                // 1) Primeiro: caminho da pasta (diretório)
                path = JOptionPane.showInputDialog("Digite o caminho da pasta");

                // 2) Depois: nome do personagem
                nome_do_personagem = JOptionPane.showInputDialog("Digite o nome do personagem");

                dragonBallSuper = new DragonBallSuper();
                dragonBallSuper.setNome_do_personagem(nome_do_personagem);

                switch (opcao) {
                    case 1:
                        ki = Integer.parseInt(JOptionPane.showInputDialog(String.format("Digite o KI do personagem %s:", nome_do_personagem)));
                        tecnicas = Integer.parseInt(JOptionPane.showInputDialog(String.format("Digite as Técnicas do personagem %s:", nome_do_personagem)));
                        velocidade = Integer.parseInt(JOptionPane.showInputDialog(String.format("Digite a velocidade do personagem %s:", nome_do_personagem)));
                        transformacao = Integer.parseInt(JOptionPane.showInputDialog(String.format("Digite a quantidade de transformações do personagem %s:", nome_do_personagem)));
                        dragonBallSuper.setKi(ki);
                        dragonBallSuper.setTecnicas(tecnicas);
                        dragonBallSuper.setVelocidade(velocidade);
                        dragonBallSuper.setTransformacoes(transformacao);
                        JOptionPane.showMessageDialog(null, dragonBallSuper.gravar(path));
                        break;

                    case 2:
                        dragonBallSuper = dragonBallSuper.ler(path);
                        if (nome_do_personagem == null) {
                            JOptionPane.showMessageDialog(null, "Caminho e/ou nome informado inexistente");
                        } else {
                            JOptionPane.showMessageDialog(null, "Exibindo dados:"
                                    + "\nCaminho: " + path
                                    + "\nArquivo: " + path + "/" + dragonBallSuper.getNome_do_personagem() + ".txt"
                                    + "\nNome do Personagem: " + dragonBallSuper.getNome_do_personagem()
                                    + "\nKI: " + dragonBallSuper.getKi()
                                    + "\nTécnicas: " + dragonBallSuper.getTecnicas()
                                    + "\nVelocidade: " + dragonBallSuper.getVelocidade()
                                    + "\nTransformações: " + dragonBallSuper.getTransformacoes());
                        }
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "Escolha Incorreta");
                }
            } catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Erro de Conversão!\n" + e.getMessage(), "ERRO", JOptionPane.ERROR_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Erro ao Acessar Arquivo!\n" + e.getMessage(), "ERRO", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro: " +e.getMessage(), "ERRO", JOptionPane.ERROR_MESSAGE);
            }
        } while (JOptionPane.showConfirmDialog(null, "Deseja Continuar?", "Atenção", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == 0);
        JOptionPane.showMessageDialog(null, "Fim de Programa");
    }
}
