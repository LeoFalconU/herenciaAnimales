public class Raza extends Animal {

    protected String raza;

    public Raza(String nombre, int edad, String sonido, String raza){
        super(nombre, edad, sonido);
        this.raza = raza;

    }

@Override
public void hacerSonido(){
        System.out.println("Animal: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("El animal hace: " + sonido);
        System.out.println("Raza: " + raza);
}

}
