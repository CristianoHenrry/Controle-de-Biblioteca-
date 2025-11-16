package Main;

import Model.emprestimo.Emprestimo;
import Model.livro.Livro;
import Model.usuario.Usuario;

import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    private ArrayList<Livro> livros = new ArrayList<>();

    // --- MÉTODO PRINCIPAL ---
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);

        // Criando alguns livros e usuários para teste
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis");
        Livro livro2 = new Livro("O Hobbit", "J.R.R. Tolkien");

        Usuario usuario1 = new Usuario("Cristiano");
        Usuario usuario2 = new Usuario("Henrry");

        // Adicionando ao sistema
        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarUsuario(usuario1);
        biblioteca.adicionarUsuario(usuario2);

        // Agora o usuario pode adicionar mais livros e usuarios via console se desejar
        System.out.println(("-------- Adicionar mais livros --------"));
        System.out.println("Digite o titulo do livro: ");
        String titulo = sc.nextLine();

        System.out.println("Digite o autor do livro: ");
        String autor = sc.nextLine();

        Livro novoLivro = new Livro(titulo, autor);
        biblioteca.adicionarLivro(novoLivro);

        // Testando empréstimo
        biblioteca.emprestarLivro("O Hobbit", "Cristiano");
        biblioteca.devolverLivro("O Hobbit");
    }

    // --- MÉTODOS DE CADASTRO ---
    public void adicionarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro adicionado: " + livro.getTitulo());
    }

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuário adicionado: " + usuario.getNome());
    }

    // --- MÉTODOS DE BUSCA ---
    private Livro buscarLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    private Usuario buscarUsuario(String nomeUsuario) {
        for (Usuario usuario : usuarios) {
            if (usuario.getNome().equalsIgnoreCase(nomeUsuario)) {
                return usuario;
            }
        }
        return null;
    }

    // --- MÉTODOS DE EMPRÉSTIMO E DEVOLUÇÃO ---
    public void emprestarLivro(String titulo, String nomeUsuario) {
        Livro livro = buscarLivro(titulo);
        Usuario usuario = buscarUsuario(nomeUsuario);

        if (livro == null) {
            System.out.println("Livro não encontrado!");
            return;
        }
        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }
        if (livro.isEmprestado()) {
            System.out.println("Livro já está emprestado!");
            return;
        }

        livro.emprestar();
        emprestimos.add(new Emprestimo(livro, usuario));
        System.out.println("Empréstimo realizado com sucesso para " + usuario.getNome());
    }

    public void devolverLivro(String titulo) {
        Livro livro = buscarLivro(titulo);

        if (livro == null) {
            System.out.println("Livro não encontrado!");
            return;
        }
        if (!livro.isEmprestado()) {
            System.out.println("Livro não está emprestado!");
            return;
        }

        livro.devolver();
        emprestimos.removeIf(e -> e.getLivro().getTitulo().equalsIgnoreCase(titulo));
        System.out.println("Livro devolvido com sucesso!");
    }

    // --- MÉTODO EXTRA: LISTAR ---
    public void listarLivros() {
        System.out.println("\n--- Lista de Livros ---");
        for (Livro livro : livros) {
            System.out.println(livro.getTitulo() + " - " +
                    (livro.isEmprestado() ? "Emprestado" : "Disponível"));
        }
    }

    public void listarUsuarios() {
        System.out.println("\n--- Lista de Usuários ---");
        for (Usuario usuario : usuarios) {
            System.out.println(usuario.getNome());
        }
    }
}
