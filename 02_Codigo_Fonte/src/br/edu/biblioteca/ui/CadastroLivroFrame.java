package br.edu.biblioteca.ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.service.BibliotecaService;

public class CadastroLivroFrame extends JFrame {
    private final BibliotecaService service;
    private final JTextField tituloField = new JTextField();
    private final JTextField autorField = new JTextField();
    private final JTextField anoField = new JTextField();
    private final JTextField categoriaField = new JTextField();
    private final DefaultTableModel tableModel;

    public CadastroLivroFrame(BibliotecaService service) {
        this.service = service;
        this.tableModel = new DefaultTableModel(new Object[] {"ID", "Titulo", "Autor", "Ano", "Categoria"}, 0);

        setTitle("Biblioteca Swing Simples");
        setSize(760, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(criarFormulario(), BorderLayout.NORTH);
        add(new JScrollPane(new JTable(tableModel)), BorderLayout.CENTER);
        add(criarBotoes(), BorderLayout.SOUTH);

        atualizarTabela();
    }

    private JPanel criarFormulario() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 6, 6));
        panel.add(new JLabel("Titulo"));
        panel.add(tituloField);
        panel.add(new JLabel("Autor"));
        panel.add(autorField);
        panel.add(new JLabel("Ano"));
        panel.add(anoField);
        panel.add(new JLabel("Categoria"));
        panel.add(categoriaField);
        return panel;
    }

    private JPanel criarBotoes() {
        JButton cadastrarButton = new JButton("Cadastrar");
        JButton removerButton = new JButton("Remover ID");
        JButton limparButton = new JButton("Limpar");
        JButton resumoButton = new JButton("Resumo");

        cadastrarButton.addActionListener(event -> cadastrarLivro());
        removerButton.addActionListener(event -> removerLivro());
        limparButton.addActionListener(event -> limparCampos());
        resumoButton.addActionListener(event -> JOptionPane.showMessageDialog(this, service.gerarResumo()));

        JPanel panel = new JPanel();
        panel.add(cadastrarButton);
        panel.add(removerButton);
        panel.add(limparButton);
        panel.add(resumoButton);
        return panel;
    }

    private void cadastrarLivro() {
        try {
            int ano = Integer.parseInt(anoField.getText().trim());
            service.cadastrarLivro(tituloField.getText(), autorField.getText(), ano, categoriaField.getText());
            limparCampos();
            atualizarTabela();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ano deve ser numerico.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void removerLivro() {
        String valor = JOptionPane.showInputDialog(this, "Informe o ID do livro:");
        if (valor == null || valor.trim().isEmpty()) {
            return;
        }

        try {
            int id = Integer.parseInt(valor.trim());
            if (!service.removerLivro(id)) {
                JOptionPane.showMessageDialog(this, "Livro nao encontrado.");
            }
            atualizarTabela();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID deve ser numerico.");
        }
    }

    private void limparCampos() {
        tituloField.setText("");
        autorField.setText("");
        anoField.setText("");
        categoriaField.setText("");
    }

    private void atualizarTabela() {
        tableModel.setRowCount(0);
        List<Livro> livros = service.listarLivros();
        for (Livro livro : livros) {
            tableModel.addRow(new Object[] {
                    livro.getId(),
                    livro.getTitulo(),
                    livro.getAutor(),
                    livro.getAno(),
                    livro.getCategoria()
            });
        }
    }
}

