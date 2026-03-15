package view;

import controller.KillController;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        KillController kill = new KillController();

        int opcao = 0;

        while (opcao != 9) {

            opcao = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "1 - Listar Processos\n" +
                                    "2 - Matar por PID\n" +
                                    "3 - Matar por Nome\n" +
                                    "9 - Sair"
                    )
            );

            switch (opcao) {

                case 1:
                    kill.listaProcessos();
                    break;

                case 2:
                    int pid = Integer.parseInt(
                            JOptionPane.showInputDialog("Digite o PID:")
                    );
                    kill.mataPid(pid);
                    break;

                case 3:
                    String nome = JOptionPane.showInputDialog("Digite o nome do processo:");
                    kill.mataNome(nome);
                    break;

                case 9:
                    System.exit(0);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida");
            }
        }
    }
}