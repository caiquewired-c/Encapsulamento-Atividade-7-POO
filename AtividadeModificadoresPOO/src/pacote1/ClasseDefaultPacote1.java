package pacote1;

class ClasseDefaultPacote1 {
    public int publico;
    int padrao;
    private double privado;
    
    ClasseDefaultPacote1(int publico, int padrao, double privado) {
        this.publico = publico;
        this.padrao = padrao;
        this.privado = privado;
    }
    
    public double getPrivado() {
        return privado;
    }
    
    public void setPrivado(double privado) {
        this.privado = privado;
    }
    
    void mostrarValores() {
        System.out.println("Público: " + publico + ", Padrão: " + padrao + ", Privado: " + privado);
    }
}
