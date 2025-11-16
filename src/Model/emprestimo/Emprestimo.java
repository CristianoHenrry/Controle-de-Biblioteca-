package Model.emprestimo;

import Model.livro.Livro;
import Model.usuario.Usuario;

public class Emprestimo {
    private Livro livro;
    private Usuario usuario;

    public Emprestimo(Livro livro, Usuario usuario){
        this.livro = livro;
        this.usuario = usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }
    @Override
    public String toString(){
        return usuario.getNome() + "pegou o livro " + livro.getTitulo() + "";
    }

}

