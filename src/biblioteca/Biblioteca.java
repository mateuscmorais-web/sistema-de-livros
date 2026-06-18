package biblioteca;

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Emprestimo> emprestimos;

    public Biblioteca() {
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public int getTotalLivros() {
        return livros.size();
    }

    public boolean removerLivro(int codigo) {
        return livros.removeIf(livro -> livro.getCodigo() == codigo);
    }

    public Livro buscarLivro(int codigo) {
        for (Livro l : livros) {
            if (l.getCodigo() == codigo) return l;
        }
        return null;
    }

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public Usuario buscarUsuario(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    public boolean realizarEmprestimo(int codigoLivro, int idUsuario) {
        Livro livro = buscarLivro(codigoLivro);
        Usuario usuario = buscarUsuario(idUsuario);

        if (livro != null && usuario != null && livro.isDisponivel()) {
            livro.setDisponivel(false);
            emprestimos.add(new Emprestimo(livro, usuario));
            return true;
        }
        return false;
    }

    public boolean realizarDevolucao(int codigoLivro) {
        Livro livro = buscarLivro(codigoLivro);
        if (livro != null && !livro.isDisponivel()) {
            livro.setDisponivel(true);
            emprestimos.removeIf(emp -> emp.getLivro().getCodigo() == codigoLivro);
            return true;
        }
        return false;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
}