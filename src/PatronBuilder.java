public class PatronBuilder {
    public static void main(String[] args) {
        // 1. Elegimos un ConcreteBuilder.
        PizzaMargheritaBuilder builder = new PizzaMargheritaBuilder();
        PizzaNormalBuilder builder1 = new PizzaNormalBuilder();

        // 2. Creamos un Director y le pasamos el builder.
        Director director = new Director(builder);
        Director director1 = new Director(builder1);

        // 3. El Director construye la pizza siguiendo su lógica.
        director.constructPizza();
        director1.constructPizza2();


        // 4. Obtenemos el resultado del builder.
        Pizza pizza = builder.getResult();
        System.out.println(pizza);

        Pizza pizza1 = builder1.getResult();
        System.out.println(pizza1);
    }
}

// Interfaz que define los pasos de construcción
interface PizzaBuilder {
    void buildMasa(String masa);
    void buildSalsa(String salsa);
    void buildQuesoExtra();
    Pizza getResult();
}

// El ConcreteBuilder que implementa la interfaz
class PizzaMargheritaBuilder implements PizzaBuilder {
    // en este atributo guardo la pizza (o sea el objeto) que se este construyendo
    //porque la idea es que cada metodo modifique esta misma instancia y la devuelva ya construidap
    private Pizza pizza;

    public PizzaMargheritaBuilder() {
        this.pizza = new Pizza();
    }

    @Override
    public void buildMasa(String masa) {
        pizza.setMasa(masa);
    }

    @Override
    public void buildSalsa(String salsa) {
        pizza.setSalsa(salsa);
    }

    @Override
    public void buildQuesoExtra() {
        pizza.setQuesoExtra(true);
    }

    @Override
    public Pizza getResult() {
        return this.pizza;
    }
}

class PizzaNormalBuilder implements PizzaBuilder {
    private Pizza pizza;

    public PizzaNormalBuilder() {
        this.pizza = new Pizza();;
    }

    @Override
    public void buildMasa(String masa) {
        pizza.setMasa(masa);
    }

    @Override
    public void buildSalsa(String salsa) {
        pizza.setSalsa(salsa);
    }

    @Override
    public void buildQuesoExtra() {
        pizza.setQuesoExtra(false);
    }

    @Override
    public Pizza getResult() {
        return this.pizza;
    }
}

// El Director que coordina la construcción
class Director {
    private PizzaBuilder builder;

    public Director(PizzaBuilder builder) {
        this.builder = builder;
    }

    public void constructPizza() {
        builder.buildMasa("delgada");
        builder.buildSalsa("tomate");
        builder.buildQuesoExtra();
    }

    public void constructPizza2() {
        builder.buildMasa("normal");
        builder.buildSalsa("tomate");
        builder.buildQuesoExtra();
    }
}

// El Producto que se construye
class Pizza {
    private String masa;
    private String salsa;
    private boolean quesoExtra;

    public void setMasa(String masa) {
        this.masa = masa;
    }

    public void setSalsa(String salsa) {
        this.salsa = salsa;
    }

    public void setQuesoExtra(boolean quesoExtra) {
        this.quesoExtra = quesoExtra;
    }

    @Override
    public String toString() {
        return "Pizza: Masa=" + masa + ", Salsa=" + salsa + ", QuesoExtra=" + quesoExtra;
    }
}