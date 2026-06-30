package br.edu.biblioteca.app;

import javax.swing.SwingUtilities;

import br.edu.biblioteca.repository.LivroRepository;
import br.edu.biblioteca.service.BibliotecaService;
import br.edu.biblioteca.ui.CadastroLivroFrame;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LivroRepository repository = new LivroRepository();
            BibliotecaService service = new BibliotecaService(repository);
            CadastroLivroFrame frame = new CadastroLivroFrame(service);
            frame.setVisible(true);
        });
    }
}

