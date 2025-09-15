import java.util.Scanner;

interface Compresor{
    void Comprimir(String fileName);
}

class CompresionZip implements Compresor{
    @Override
    public void Comprimir(String fileName) {
        System.out.println("Archivo \"" + fileName + "\" comprimido en Zip");
    }
}

class CompresionTar implements Compresor{
    @Override
    public void Comprimir(String fileName) {
        System.out.println("Archivo \"" + fileName + "\" comprimido en Tar");
    }
}

abstract class FactoryCompresor {
    public abstract Compresor crearCompresor();
}

class FabricaZip extends FactoryCompresor{
    @Override
    public Compresor crearCompresor() {
        return new CompresionZip();
    }
}

class FabricaTar extends FactoryCompresor{
    @Override
    public Compresor crearCompresor() {
        return new CompresionTar();
    }
}


public class App2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el nombre del archivo a comprimir:");
        String fileName = scanner.nextLine();

        System.out.println("Seleccione el formato de compresión (ZIP o TARGZ):");
        String format = scanner.nextLine().toUpperCase();

        FactoryCompresor factory;

        switch (format) {
            case "ZIP":
                factory = new FabricaZip();
                break;
            case "TARGZ":
                factory = new FabricaTar();
                break;
            default:
                System.out.println("Formato no válido.");
                return;
        }

        Compresor compresor = factory.crearCompresor(); // instancio un objeto de una clase concreta que implementa esa interfaz
        compresor.Comprimir(fileName);

        //una variable de un tipo de interfaz pueda referenciar a cualquier objeto de una clase que implemente esa interfaz.
    }
}
