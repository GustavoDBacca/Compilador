import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;

import javax.swing.*;

public class CompiladorUI extends JFrame {

    private JTextArea editor;
    private JTextArea mensagens;
    private JLabel status;

    private File ArquivoAtual = null;

    public CompiladorUI(){

        setTitle("compilador");
        setSize(1500,800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        setResizable(false);

        criarToolBar();
        criarEditorMensagens();
        CriarStatusBar();

        setVisible(true);
    }

    private void criarToolBar(){

        JToolBar toolBar = new JToolBar();
        toolBar.setPreferredSize(new Dimension(1500, 70));
        toolBar.setFloatable(false);

        toolBar.add(criarBotao("Novo", "ctrl N", e -> novoArquivo()));
        toolBar.add(criarBotao("Abrir", "ctrl O", e -> abrirArquivo()));
        toolBar.add(criarBotao("Salvar", "ctrl S", e -> salvarArquivo()));

        toolBar.add(criarBotao("Copiar", "ctrl C", e -> copiarArquivo()));
        toolBar.add(criarBotao("Colar", "ctrl V", e -> colarArquivo()));
        toolBar.add(criarBotao("Cortar", "ctrl X", e -> cortarArquivo()));

        toolBar.addSeparator();

        toolBar.add(criarBotao("Compilar", "F7", e -> compilar()));

        toolBar.addSeparator();

        toolBar.add(criarBotao("Equipe", "F1", e -> equipe()));

    }

    private JButton criarBotao(String nome, String atalho, ActionListener acao){

        JButton botao = new JButton("<html>" + nome + "<br>[" + atalho + "}</html>");
        botao.setPreferredSize(new Dimension(120, 60));
        botao.addActionListener(acao);

        return botao;
    }

    private void criarEditorMensagens(){
        editor = new JTextArea();
        mensagens = new JTextArea();

        mensagens.setEditable(false);

        JScrollPane scrollEditor = new JScrollPane(editor);
        JScrollPane scrollMensagem = new JScrollPane(mensagens);

        scrollEditor.setVerticalScrollBarPolicy(JPanel.VERTICAR_SCROLLBAR_ALWAYS);
        scrollEditor.setHorizontalScrollBarPolicy(JPanel.HORIZONTAL_SCROLLBAR_ALWAYS);

        scrollMensagem.setVerticalScrollBarPolicy(JPanel.VERTICAR_SCROLLBAR_ALWAYS);
        scrollMensagem.setHorizontalScrollBarPolicy(JPanel.HORIZONTAL_SCROLLBAR_ALWAYS);

        adicionarNumeroLinhas(scrollEditor);

        
    }



}
