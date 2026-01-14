package pacote2;

class ClasseDefaultPacote2 {
    public char letra;
    float numero;
    private String segredo;
    
    ClasseDefaultPacote2(char letra, float numero, String segredo) {
        this.letra = letra;
        this.numero = numero;
        this.segredo = segredo;
    }
    
    public String getSegredo() {
        return segredo;
    }
    
    public void setSegredo(String segredo) {
        this.segredo = segredo;
    }
    
    void exibir() {
        System.out.println("Letra: " + letra + ", Número: " + numero + ", Segredo: " + segredo);
    }
}