// Interfaces de productos abstractos
interface Silla {
    void sentarse();
}
interface Mesa {
    void colocar();
}

// Productos concretos de la familia "Moderno"
class SillaModerna implements Silla {
    public void sentarse() { System.out.println("Me siento en una silla moderna."); }
}
class MesaModerna implements Mesa {
    public void colocar() { System.out.println("Coloco algo en una mesa moderna."); }
}

// Productos concretos de la familia "Victoriano"
class SillaVictoriana implements Silla {
    public void sentarse() { System.out.println("Me siento en una silla victoriana."); }
}
class MesaVictoriana implements Mesa {
    public void colocar() { System.out.println("Coloco algo en una mesa victoriana."); }
}

// Fábrica abstracta
interface FabricaMuebles {
    Silla crearSilla();
    Mesa crearMesa();
}

// Fábricas concretas
class FabricaModernos implements FabricaMuebles {
    public Silla crearSilla() { return new SillaModerna(); }
    public Mesa crearMesa() { return new MesaModerna(); }
}
class FabricaVictorianos implements FabricaMuebles {
    public Silla crearSilla() { return new SillaVictoriana(); }
    public Mesa crearMesa() { return new MesaVictoriana(); }
}

public class MainAbstract {
    public static void main(String[] args) {
        FabricaMuebles fabricaModerna = new FabricaModernos();
        Silla sillaModerna = fabricaModerna.crearSilla();
        Mesa mesaModerna = fabricaModerna.crearMesa();

        sillaModerna.sentarse();
        mesaModerna.colocar();

        System.out.println("--------------------");
    }
}