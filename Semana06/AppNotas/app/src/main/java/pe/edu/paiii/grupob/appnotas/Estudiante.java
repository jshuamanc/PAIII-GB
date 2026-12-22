package pe.edu.paiii.grupob.appnotas;

public class Estudiante {
    private String nombre;
    private String codigo;
    private double nota1;
    private double nota2;

    public Estudiante(String nombre, String codigo, double nota1, double nota2) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularPromedio(){
        return (nota1+nota2)/2;
    }

    public static boolean validarCodigo(String pCodigo){
        return pCodigo!=null && pCodigo.matches("\\d{6}");
    }

    @Override
    public String toString() {
        return nombre + "("+codigo+") - Promedio = "+this.calcularPromedio();
    }
}
