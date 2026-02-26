public class Animal {
    
    protected String nombre;
    protected int edad;
    protected String sonido;

    public Animal (String nombre, int edad, String sonido){
        this.nombre = nombre;
        this.edad = edad;
        this.sonido = sonido;
    }

    public void hacerSonido(){
        System.out.println("Animal: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("El animal hace: " + sonido);
    }


}
