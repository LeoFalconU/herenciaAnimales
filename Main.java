public class Main {
    public static void main(String[] args) {
        
        Animal perro = new Animal("Firulais", 10, "Woof");
        perro.hacerSonido();

        Raza gato = new Raza("Spot", 9, "Meow", "Calico");
        gato.hacerSonido();
    }
}
