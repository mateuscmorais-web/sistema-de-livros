package biblioteca;

import javax.swing.*;
import java.awt.*;

public class TelaBiblioteca extends JFrame {

    private Biblioteca biblioteca;
    private JTextArea areaVisualizacao;

    private JTextField txtCodigo, txtTitulo, txtAutor, txtAno, txtPesquisa;
    private JTextField txtIdUsuario, txtNomeUsuario, txtEmpLivro, txtEmpUsuario, txtDevLivro;
    private JLabel lblContador;

    public TelaBiblioteca() {
        biblioteca = new Biblioteca();

        setTitle("Sistema Gerencial de Biblioteca");
        setSize(750, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Painel de abas puramente textual para alternar entre as telas
        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Menu Livros", criarAbaLivros());
        abas.addTab("Menu Operações", criarAbaOperacoes());

        // Área de texto para exibir as listas e relatórios
        areaVisualizacao = new JTextArea();
        areaVisualizacao.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaVisualizacao);

        // Contador simples no rodapé
        lblContador = new JLabel("Total de livros cadastrados: 0", SwingConstants.LEFT);
        lblContador.setFont(new Font("Arial", Font.BOLD, 12));
        lblContador.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        add(abas, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(lblContador, BorderLayout.SOUTH);
    }

    private JPanel criarAbaLivros() {
        JPanel painelAbasLivros = new JPanel(new BorderLayout());

        // Formulário básico de cadastro
        JPanel campos = new JPanel(new GridLayout(5, 2, 5, 5));
        campos.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        campos.add(new JLabel("Código do Livro:")); txtCodigo = new JTextField(); campos.add(txtCodigo);
        campos.add(new JLabel("Título:")); txtTitulo = new JTextField(); campos.add(txtTitulo);
        campos.add(new JLabel("Autor:")); txtAutor = new JTextField(); campos.add(txtAutor);
        campos.add(new JLabel("Ano:")); txtAno = new JTextField(); campos.add(txtAno);
        campos.add(new JLabel("Buscar por Título:")); txtPesquisa = new JTextField(); campos.add(txtPesquisa);

        // Painel simples contendo apenas os botões de ação
        JPanel botoes = new JPanel(new FlowLayout());
        JButton btnCadastrar = new JButton("Cadastrar Livro");
        JButton btnListar = new JButton("Listar Livros");
        JButton btnPesquisar = new JButton("Pesquisar Livro");
        JButton btnRemover = new JButton("Remover Livro");
        JButton btnLimpar = new JButton("Limpar Campos");

        botoes.add(btnCadastrar);
        botoes.add(btnListar);
        botoes.add(btnPesquisar);
        botoes.add(btnRemover);
        botoes.add(btnLimpar);

        // Vinculando as funções do sistema aos botões
        btnCadastrar.addActionListener(e -> cadastrarLivro());
        btnListar.addActionListener(e -> listarLivros());
        btnPesquisar.addActionListener(e -> pesquisarLivro());
        btnRemover.addActionListener(e -> removerLivro());
        btnLimpar.addActionListener(e -> limparCamposLivro());

        painelAbasLivros.add(campos, BorderLayout.CENTER);
        painelAbasLivros.add(botoes, BorderLayout.SOUTH);
        return painelAbasLivros;
    }

    private JPanel criarAbaOperacoes() {
        // Alinhamento vertical simples para as seções de botões
        JPanel painelGeral = new JPanel(new GridLayout(3, 1, 10, 10));
        painelGeral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Seção Usuário
        JPanel pUsuario = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pUsuario.add(new JLabel("ID Usuário:")); txtIdUsuario = new JTextField(5); pUsuario.add(txtIdUsuario);
        pUsuario.add(new JLabel("Nome:")); txtNomeUsuario = new JTextField(15); pUsuario.add(txtNomeUsuario);
        JButton btnCadUser = new JButton("Salvar Usuário");
        JButton btnListUser = new JButton("Listar Usuários");
        pUsuario.add(btnCadUser); pUsuario.add(btnListUser);

        // Seção Empréstimo
        JPanel pEmprestimo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pEmprestimo.add(new JLabel("Cód. Livro:")); txtEmpLivro = new JTextField(5); pEmprestimo.add(txtEmpLivro);
        pEmprestimo.add(new JLabel("ID Usuário:")); txtEmpUsuario = new JTextField(5); pEmprestimo.add(txtEmpUsuario);
        JButton btnEmp = new JButton("Confirmar Empréstimo");
        JButton btnRelatorio = new JButton("Exibir Relatório de Empréstimos");
        pEmprestimo.add(btnEmp); pEmprestimo.add(btnRelatorio);

        // Seção Devolução
        JPanel pDevolucao = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pDevolucao.add(new JLabel("Cód. Livro para Devolver:")); txtDevLivro = new JTextField(5); pDevolucao.add(txtDevLivro);
        JButton btnDev = new JButton("Confirmar Devolução");
        pDevolucao.add(btnDev);

        // Vinculando as funções aos botões de operações
        btnCadUser.addActionListener(e -> cadastrarUsuario());
        btnListUser.addActionListener(e -> listarUsuarios());
        btnEmp.addActionListener(e -> realizarEmprestimo());
        btnDev.addActionListener(e -> realizarDevolucao());
        btnRelatorio.addActionListener(e -> gerarRelatorioEmprestimos());

        painelGeral.add(pUsuario);
        painelGeral.add(pEmprestimo);
        painelGeral.add(pDevolucao);
        return painelGeral;
    }

    // --- MÉTODOS DE LÓGICA DO FORMULÁRIO ---

    private void cadastrarLivro() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText().trim());
            String titulo = txtTitulo.getText().trim();
            String autor = txtAutor.getText().trim();
            int ano = Integer.parseInt(txtAno.getText().trim());

            if(titulo.isEmpty() || autor.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha o título e o autor.");
                return;
            }

            biblioteca.adicionarLivro(new Livro(codigo, titulo, autor, ano));
            JOptionPane.showMessageDialog(this, "Livro inserido!");
            atualizarContador();
            limparCamposLivro();
            listarLivros();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: Insira números em Código e Ano.");
        }
    }

    private void listarLivros() {
        areaVisualizacao.setText("--- LISTA DE LIVROS NO ACERVO ---\n");
        if (biblioteca.getLivros().isEmpty()) {
            areaVisualizacao.append("Nenhum livro cadastrado.");
            return;
        }
        for (Livro l : biblioteca.getLivros()) areaVisualizacao.append(l + "\n");
    }

    private void pesquisarLivro() {
        String busca = txtPesquisa.getText().toLowerCase().trim();
        areaVisualizacao.setText("--- RESULTADO DA BUSCA ---\n");
        boolean achou = false;
        for (Livro l : biblioteca.getLivros()) {
            if(l.getTitulo().toLowerCase().contains(busca)) {
                areaVisualizacao.append(l + "\n");
                achou = true;
            }
        }
        if(!achou) areaVisualizacao.append("Nenhum livro correspondente.");
    }

    private void removerLivro() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText().trim());
            if (biblioteca.removerLivro(codigo)) {
                JOptionPane.showMessageDialog(this, "Livro removido.");
                atualizarContador();
                listarLivros();
                limparCamposLivro();
            } else {
                JOptionPane.showMessageDialog(this, "Código não encontrado.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Insira um código numérico.");
        }
    }

    private void cadastrarUsuario() {
        try {
            int id = Integer.parseInt(txtIdUsuario.getText().trim());
            String nome = txtNomeUsuario.getText().trim();
            if (nome.isEmpty()) return;

            biblioteca.adicionarUsuario(new Usuario(id, nome));
            JOptionPane.showMessageDialog(this, "Usuário salvo!");
            txtIdUsuario.setText(""); txtNomeUsuario.setText("");
            listarUsuarios();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "O ID precisa ser numérico.");
        }
    }

    private void listarUsuarios() {
        areaVisualizacao.setText("--- USUÁRIOS CADASTRADOS ---\n");
        if(biblioteca.getUsuarios().isEmpty()) {
            areaVisualizacao.append("Nenhum usuário cadastrado.");
            return;
        }
        for (Usuario u : biblioteca.getUsuarios()) areaVisualizacao.append(u + "\n");
    }

    private void realizarEmprestimo() {
        try {
            int codLivro = Integer.parseInt(txtEmpLivro.getText().trim());
            int idUser = Integer.parseInt(txtEmpUsuario.getText().trim());

            if (biblioteca.realizarEmprestimo(codLivro, idUser)) {
                JOptionPane.showMessageDialog(this, "Empréstimo efetuado com sucesso!");
                txtEmpLivro.setText(""); txtEmpUsuario.setText("");
                gerarRelatorioEmprestimos();
            } else {
                JOptionPane.showMessageDialog(this, "Falha no empréstimo. Verifique a disponibilidade.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Preencha os códigos com números.");
        }
    }

    private void realizarDevolucao() {
        try {
            int codLivro = Integer.parseInt(txtDevLivro.getText().trim());
            if (biblioteca.realizarDevolucao(codLivro)) {
                JOptionPane.showMessageDialog(this, "Devolvido com sucesso!");
                txtDevLivro.setText("");
                gerarRelatorioEmprestimos();
            } else {
                JOptionPane.showMessageDialog(this, "Código incorreto ou o livro não estava emprestado.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Insira um código válido.");
        }
    }

    private void gerarRelatorioEmprestimos() {
        areaVisualizacao.setText("--- RELATÓRIO DE LIVROS EMPRESTADOS ---\n");
        if (biblioteca.getEmprestimos().isEmpty()) {
            areaVisualizacao.append("Nenhum empréstimo ativo.");
            return;
        }
        for (Emprestimo emp : biblioteca.getEmprestimos()) {
            areaVisualizacao.append(emp + "\n");
        }
    }

    private void atualizarContador() {
        lblContador.setText("Total de livros cadastrados: " + biblioteca.getTotalLivros());
    }

    private void limparCamposLivro() {
        txtCodigo.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
        txtAno.setText("");
        txtPesquisa.setText("");
    }
}