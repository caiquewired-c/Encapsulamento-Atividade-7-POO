package pacote2;
import pacote1.ClassePublicaPacote1;

public class MainApp {
    public static void main(String[] args) {
        
        System.out.println("=== INSTANCIANDO CLASSES PÚBLICAS ===");
        
        ClassePublicaPacote1 obj1 = new ClassePublicaPacote1("Valor público", "Valor default", "Valor privado");
        System.out.println("Objeto do pacote1 criado com sucesso!");
        
        System.out.println("Atributo público: " + obj1.atributoPublic);
        
        System.out.println("Atributo privado (via getter): " + obj1.getAtributoPrivate());
        
        obj1.setAtributoPrivate("Novo valor privado");
        System.out.println("Atributo privado após setter: " + obj1.getAtributoPrivate());
        
        System.out.println("\n");
        
        ClassePublicaPacote2 obj2 = new ClassePublicaPacote2(true, "Descrição", 1001);
        System.out.println("Objeto do pacote2 criado com sucesso!");
        System.out.println("Atributo público: " + obj2.ativo);
        System.out.println("Código (via getter): " + obj2.getCodigo());
        
        System.out.println("\n=== TENTANDO INSTANCIAR CLASSES DEFAULT ===");
        
        System.out.println("Comentado: Não é possível instanciar ClasseDefaultPacote1 fora do pacote1");
        System.out.println("Motivo: Classes com modificador default só são visíveis dentro do mesmo pacote");
        
        System.out.println("Comentado: Não é possível instanciar ClasseDefaultPacote2 fora do pacote2");
        System.out.println("Motivo: Classes com modificador default só são visíveis dentro do mesmo pacote");
        
        System.out.println("\n=== DEMONSTRANDO MODIFICADORES DE ATRIBUTOS ===");
        
        obj1.atributoPublic = "Modificado diretamente";
        System.out.println("Atributo público modificado: " + obj1.atributoPublic);
        
        System.out.println("Comentado: Não é possível acessar atributo default fora do pacote");
        
        obj1.setAtributoPrivate("Modificado via setter");
        System.out.println("Atributo privado modificado via setter: " + obj1.getAtributoPrivate());
        
        System.out.println("\n=== RESUMO DOS MODIFICADORES ===");
        System.out.println("PUBLIC: Acessível de qualquer lugar");
        System.out.println("DEFAULT: Acessível apenas no mesmo pacote");
        System.out.println("PRIVATE: Acessível apenas na mesma classe");
    }
}