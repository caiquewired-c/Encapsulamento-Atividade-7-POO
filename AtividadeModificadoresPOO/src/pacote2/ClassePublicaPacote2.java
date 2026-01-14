package pacote2;

public class ClassePublicaPacote2 {
    public boolean ativo;
    String descricao;
    private int codigo;
    
    public ClassePublicaPacote2(boolean ativo, String descricao, int codigo) {
        this.ativo = ativo;
        this.descricao = descricao;
        this.codigo = codigo;
    }
    
    public int getCodigo() {
        return codigo;
    }
    
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    public void exibirInformacoes() {
        System.out.println("Código: " + codigo + ", Ativo: " + ativo + ", Descrição: " + descricao);
    }
}