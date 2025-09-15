// Interfaz Producto
interface Transporte {
    void entregar();
}

// Productos Concretos
class Camion implements Transporte {
    public void entregar() {
        System.out.println("Entrega por carretera.");
    }
}
class Barco implements Transporte {
    public void entregar() {
        System.out.println("Entrega por mar.");
    }
}

class Avion implements Transporte {
    public void entregar() {

        System.out.println("Entrega por aire.");
    }
}

class Tren implements Transporte {
    public void entregar() {
        System.out.println("Entrega por tren.");
    }
}

// Creador o Fabrica
abstract class FabricaTransporte {
    public abstract Transporte crearTransporte();

    public void planificarEntrega() {
        Transporte transporte = crearTransporte(); // El metodo de fábrica
        transporte.entregar();
    }
}

// Creadores Concretos
class FabricaCamion extends FabricaTransporte {
    public Transporte crearTransporte() {

        return new Camion();
    }
}
class FabricaBarco extends FabricaTransporte {
    public Transporte crearTransporte() {

        return new Barco();
    }
}

class FabricaAvion extends FabricaTransporte {
    public Transporte crearTransporte() {

        return new Avion();
    }
}

class FabricaTren extends FabricaTransporte{
    public Transporte crearTransporte() {
        return new Tren();
    }
}

// Uso en el código cliente
class App {
    public static void main(String[] args) {

        FabricaTransporte camion1 = new FabricaCamion();
        camion1.planificarEntrega(); // La lógica de creación está encapsulada

        FabricaTransporte barco1 = new FabricaBarco();
        barco1.planificarEntrega();

        FabricaTransporte avion1 = new FabricaAvion();
        avion1.planificarEntrega();

        FabricaTransporte tren1 = new FabricaTren();
        tren1.planificarEntrega();
    }
}
