// Product
interface Product {
    void doSomething();
}

// ConcreteProduct
class ConcreteProduct implements Product {
    @Override
    public void doSomething() {
        System.out.println("Doing something with a ConcreteProduct.");
    }
}

// Creator o Factory (clase abstracta)
abstract class Factory {
    // El método que contiene la lógica de negocio.
    public void anotherMethod() {
        Product product = factoryMethod(); // Dependencia a través de la llamada al método
        product.doSomething();
    }

    // El "método de fábrica" abstracto
    public abstract Product factoryMethod();
}

// ConcreteCreator o ConcreteFactory
class ConcreteFactory extends Factory {
    @Override
    public Product factoryMethod() {
        return new ConcreteProduct(); // Aquí es donde se instancia la dependencia real
    }
}

// Ejemplo de uso
public class Main {
    public static void main(String[] args) {
        Factory factory = new ConcreteFactory();
        factory.anotherMethod();
    }
}