import javax.swing.*; //jframe, jbutton, etc.
import java.awt.*; // layouts cores e fontes
import java.awt.event.*; //ouvir eventoos

public class Main {

    private JTextField display; //display
    private double num1 = 0; //numero padrao antes de qualquer operaçao
    private String operador = ""; //guarda a operaçao escolhida

    public static void main(String[] args) {
        new Main().criarGUI(); // cria um objeto da classe main e chama criarGui() pra montar a interface
    }

    public void criarGUI() { //metodo responsavel por criar a interface
        // Janela principal
        JFrame frame = new JFrame("My own Java Calculator :)"); //cria a janela e seu titulo
        frame.setSize(300, 400); // define tamanho
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //encerra o programa quando a janela for fechada
        frame.setLayout(new BorderLayout());//define organizacao dos componentes

        // CRIACAO DO DISPLAY
        display = new JTextField();
        display.setEditable(false); //usuario nao digita no teclado, só botoes
        display.setHorizontalAlignment(JTextField.RIGHT); //numeros alinhados a direita
        display.setFont(new Font("Arial", Font.PLAIN, 30)); //seta a fonte e tamanho
        frame.add(display, BorderLayout.NORTH); //adiciona o display na parte north da janela

        // Painel de botões
        JPanel panel = new JPanel(); // novo painel
        panel.setLayout(new GridLayout(4, 4, 5, 5)); // seta 4x4 com espaço entre eles
        frame.add(panel, BorderLayout.CENTER); //centraliza o painel

        // Botões
        String[] botoes = {
                "1","2","3","/",
                "4","5","6","*",
                "7","8","9","-",
                "0","C","=","+"
        };

        for (String texto : botoes) { //faz isso pra cada um da matriz
            JButton botao = new JButton(texto); // cria botao com o texto
            botao.setFont(new Font("Arial", Font.PLAIN, 25));
            botao.addActionListener(new ActionListener() { //define o que acontece quando clica no botao
                public void actionPerformed(ActionEvent e) {
                    botaoClicado(texto); // chama esse aqui
                }
            });
            panel.add(botao); //adiciona o botao no painel
        }

        // Mostra janela, sem isso nada aparece na tela
        frame.setVisible(true);
    }

    // Lógica dos botões --> o que acontece depois do clique
    private void botaoClicado(String texto) {
        switch (texto) {
            case "C":
                display.setText("");
                operador = "";
                num1 = 0;
                break;
            case "+": case "-": case "*": case "/": // guarda o primeiro numero e limpa o display aguardando o segundo
                if (!display.getText().isEmpty()) {
                    num1 = Double.parseDouble(display.getText());
                    operador = texto;
                    display.setText("");
                }
                break;
            case "=": // gaurda o segundo numero e mostra o resultado
                if (!display.getText().isEmpty() && !operador.isEmpty()) {
                    double num2 = Double.parseDouble(display.getText());
                    double resultado = 0;
                    switch (operador) {
                        case "+": resultado = num1 + num2; break;
                        case "-": resultado = num1 - num2; break;
                        case "*": resultado = num1 * num2; break;
                        case "/":
                            if (num2 != 0) {
                                resultado = num1 / num2;
                            } else {
                                JOptionPane.showMessageDialog(null, "Erro: divisão por zero!");
                                display.setText("");
                                operador = "";
                                return;
                            }
                            break;
                    }
                    display.setText("" + resultado);
                    operador = ""; // reseta o operador
                }
                break;
            default: // números
                display.setText(display.getText() + texto); //adiciona o numero clicado no display, um a um.
        }
    }
}