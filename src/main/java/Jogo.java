import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Jogo extends JFrame implements ActionListener {
    JFrame fim;
    JPanel cima, baixo;
    Btn[][] btn;
    JButton reset, jogar;
    JLabel placar,finalizar,quem;

    int jogadas = 0;
    int[] vitorias = {0,0};
    Color preto,branco,vermelho,verde;


    Jogo(){
        jogar=new JButton("jogar");
        jogar.setFocusable(false);
        jogar.addActionListener(this);
        preto = new Color(24, 29, 66);
        branco = new Color(201, 215, 239);
        verde=new Color(149, 255, 82);
        vermelho=new Color(255, 69, 69);
        btn = new Btn[3][3];
        reset=new JButton("Reset");
        reset.setFocusable(false);
        reset.setBorderPainted(false);
        reset.addActionListener(this);

        quem= new JLabel("X");
        quem.setFont(new Font("Arial",Font.BOLD,25));
        quem.setForeground(branco);
        quem.setHorizontalAlignment(JLabel.CENTER);
        placar=new JLabel("X:"+vitorias[0]+" || "+vitorias[1]+":O ");
        placar.setFont(new Font("Arial",Font.BOLD,25));
        placar.setForeground(branco);
        placar.setHorizontalAlignment(JLabel.CENTER);
        cima= new JPanel();
        cima.setBackground(preto);
        cima.setPreferredSize(new Dimension(0,100));
        cima.setLayout(new BorderLayout());
        cima.add(placar,BorderLayout.CENTER);
        cima.add(reset,BorderLayout.WEST);
        cima.add(quem,BorderLayout.EAST);


        baixo= new JPanel();
        baixo.setBackground(preto);

        baixo.setLayout(new GridLayout(3,3,10,10));
        for (int i = 0; i < btn.length; i++) {
            for (int j = 0; j < btn[i].length; j++) {
                btn[i][j]=new Btn();
                btn[i][j].setBackground(branco);
                btn[i][j].addActionListener(this);
                btn[i][j].setFont(new Font("Arial",Font.BOLD,25));
                btn[i][j].setFocusable(false);
                baixo.add(btn[i][j]);
            }
        }

        this.setSize(700,800);
        this.setLayout(new BorderLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.add(cima,BorderLayout.NORTH);
        this.add(baixo,BorderLayout.CENTER);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()==jogar){
            fim.dispose();
            limpar();
        }
        if (e.getSource()==reset){
            if (jogadas==0){
                vitorias[1]=0;
                vitorias[0]=0;
                placar.setText("X:"+vitorias[0]+" || "+vitorias[1]+":O ");
            }
            limpar();
        }
        for (int i = 0; i < btn.length; i++) {
            for (int j = 0; j < btn[i].length; j++) {
                if (e.getSource()==btn[i][j]){
                    if(jogadas%2==0){
                        btn[i][j].setBackground(verde);
                        btn[i][j].setText("X");
                        btn[i][j].removeActionListener(this);
                        btn[i][j].tipo=1;
                        jogadas+=1;
                        System.out.println("X");
                        quem.setText("O");
                        verificacao();
                    }else{
                        btn[i][j].setBackground(vermelho);
                        btn[i][j].setText("O");
                        btn[i][j].removeActionListener(this);
                        btn[i][j].tipo=2;
                        jogadas+=1;
                        System.out.println("O");
                        quem.setText("X");
                        verificacao();
                    }
                }
            }
        }
    }
    public void verificacao(){
        int terminou = 0;
        for (int i = 0; i < btn.length; i++) {
            if (btn[i][0].tipo!=0 && btn[i][0].tipo==btn[i][1].tipo && btn[i][2].tipo==btn[i][1].tipo){
                switch (btn[i][0].tipo){
                    case 1:
                        terminou=1;
                        break;
                    case 2:
                        terminou=2;
                        break;
                }
            }
            if (btn[0][i].tipo!=0 && btn[0][i].tipo==btn[1][i].tipo && btn[1][i].tipo==btn[2][i].tipo){
                switch (btn[0][i].tipo){
                    case 1:
                        terminou=1;
                        break;
                    case 2:
                        terminou=2;
                        break;
                }
            }
            if (btn[1][1].tipo!=0 && ((btn[0][0].tipo==btn[2][2].tipo && btn[0][0].tipo==btn[1][1].tipo)||(btn[0][2].tipo==btn[2][0].tipo && btn[2][0].tipo==btn[1][1].tipo))){
                switch (btn[1][1].tipo){
                    case 1:
                        terminou=1;
                        break;
                    case 2:
                        terminou=2;
                        break;
                }
        }
        }

        if (jogadas==9 && terminou==0){

        }
        if (terminou!=0){
            for (int i = 0; i < btn.length; i++) {
                for (int j = 0; j <btn[i].length; j++) {
                    btn[i][j].removeActionListener(this);
                }
            }
        }
        switch (terminou){
            case 1:
                vitorias[0]+=1;
                placar.setText("X:"+vitorias[0]+" || "+vitorias[1]+":O ");
                criar("X",false);
                break;
            case 2:
                vitorias[1]+=1;
                placar.setText("X:"+vitorias[0]+" || "+vitorias[1]+":O ");
                criar("O",false);
                break;
        }

    }
    public void limpar(){

        for (int i = 0; i < btn.length; i++) {
            for (int j = 0; j < btn[i].length; j++) {
                btn[i][j].tipo=0;
                btn[i][j].setBackground(branco);
                btn[i][j].addActionListener(this);
                btn[i][j].setText("");
            }
        }
        quem.setText("X");
        jogadas=0;
    }
    public void criar(String ganhou,boolean empate){
        finalizar=new JLabel();
        finalizar.setHorizontalAlignment(JLabel.CENTER);
        if (empate){
            finalizar.setText("Empate");
        }else {
            finalizar.setText(ganhou+" Ganhou");
        }
        fim = new JFrame();

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(2, 1));

        painel.add(finalizar);
        painel.add(jogar);

        fim.add(painel);
        fim.pack();
        fim.setLocationRelativeTo(null);
        fim.setResizable(false);
        fim.setVisible(true);
        fim.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    }
}
