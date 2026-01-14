package pacote1;

public class ClassePublicaPacote1 {
    public String atributoPublic;
    String atributoDefault;
    private String atributoPrivate;
    
    public ClassePublicaPacote1(String publico, String padrao, String privado) {
        this.atributoPublic = publico;
        this.atributoDefault = padrao;
        this.atributoPrivate = privado;
    }
    
    public String getAtributoPrivate() {
        return atributoPrivate;
    }
    
    public void setAtributoPrivate(String atributoPrivate) {
        this.atributoPrivate = atributoPrivate;
    }
    
    public void demonstrarAcesso() {
        System.out.println("Atributo público: " + atributoPublic);
        System.out.println("Atributo default: " + atributoDefault);
        System.out.println("Atributo privado: " + atributoPrivate);
    }
}
