package aplicacao;

import dao.ProdutoDAO;
import domain.Produto;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProdutoDAO produtoDAO=new ProdutoDAO();
        produtoDAO.inserir("Mouse", "Periféricos", 150.0, 10);
        produtoDAO.inserir("Teclado", "Periféricos", 200, 20);
        produtoDAO.inserir("HeadSet", "Periféricos", 120, 20);
        List<Produto> produtos=produtoDAO.buscarProdutos();
        for(Produto produto:produtos){
            System.out.println(produto.toString());
        }
    }
}
