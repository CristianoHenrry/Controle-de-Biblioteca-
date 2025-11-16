package Model.livro;

public class Livro {
    private String titulo;
    private boolean emprestado;

    public Livro(String titulo, String machadoDeAssis){
        this.titulo = titulo;
        this.emprestado = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isEmprestado() {
        return emprestado;
    }
    public void emprestar(){
        emprestado = true;
    }
    public void devolver(){
        emprestado = false;
    }
    @Override
    public String toString(){
        return "Livro" + titulo + "| Emprestado:" + (emprestado? "Sim" : "Não");
    }
}
