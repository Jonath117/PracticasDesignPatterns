import java.util.*;
import java.util.List;
import java.util.Map;



interface IPrototype {
    IPrototype clonar();
}

class TarjetaKanban implements IPrototype, Cloneable {
    public String Titulo;
    public String Descripcion;
    public int Prioridad;
    public List<String> CheckList;
    public List<String> criteriosAceptacion;
    public List<String> Tags;

    @Override
    public IPrototype clonar() {
        try {
            //utilizo el metodo super.clone()
            TarjetaKanban clone = (TarjetaKanban) super.clone();

            //copia profunda de las listas mutables
            clone.CheckList = new ArrayList<>(this.CheckList);
            clone.criteriosAceptacion = new ArrayList<>(this.criteriosAceptacion);
            clone.Tags = new ArrayList<>(this.Tags);

            return clone;
        }
        catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}

class TarjetaBug extends TarjetaKanban{
    private String pasosReproduccion;
    private String Impacto;

    public TarjetaBug(String pasosReproduccion, String Impacto, List<String> checkListVerificacion) {
        this.pasosReproduccion = pasosReproduccion;
        this.Impacto = Impacto;
        this.CheckList = checkListVerificacion;
        this.criteriosAceptacion = new ArrayList<>();
        this.Tags = new ArrayList<>();
        this.Prioridad = 1;
    }
}

class TarjetaHistoria extends TarjetaKanban{
    private String ValorNegocio;

    public TarjetaHistoria(String ValorNegocio, List<String> criteriosAceptacion) {
        this.ValorNegocio = ValorNegocio;
        this.criteriosAceptacion = criteriosAceptacion;
        this.CheckList = new ArrayList<>();
        this.Tags = new ArrayList<>();
        this.Prioridad = 2;
    }
}

class TarjetaTareaTecninca extends TarjetaKanban {
    private List<String> subTareas;
    private String definicionListo;

    public TarjetaTareaTecninca(String definicionListo, List<String> subTareas) {
        this.definicionListo = definicionListo;
        this.subTareas = subTareas;
        this.CheckList = new ArrayList<>();
    }
}

class GestorPrototipos{
    private Map<String, IPrototype> prototipos = new HashMap<>();

    public GestorPrototipos() {
        //inicializar los prototipos de las tarjetas
        List<String> checklistBug = Arrays.asList("Recrear el error", "Documentar el impacto", "Verificar la solución");
        TarjetaBug prototipoBug =  new TarjetaBug("Pasos genéricos", "Impacto genérico", checklistBug);

        List<String> criteriosHistoria = Arrays.asList("Validar con el usuario", "Entregar el valor de negocio");
        TarjetaHistoria prototipoHistoria = new TarjetaHistoria("Valor de negocio", criteriosHistoria);

        //agregar prototipos al mapa
        prototipos.put("BUG", prototipoBug);
        prototipos.put("HISTORIA", prototipoHistoria);
    }

    //metodo para obtener una copa(clon del prototipo
    public IPrototype getPrototipo(String tipo) {
        return prototipos.get(tipo).clonar();
    }
}

public class App3 {
    public static void main(String[] args) {
        GestorPrototipos gestor = new GestorPrototipos();

        TarjetaKanban nuevoBug = (TarjetaBug) gestor.getPrototipo("BUG");
        nuevoBug.Titulo = "Error al iniciar sesion";
        nuevoBug.Descripcion = "El boton de login no responde";

        System.out.println("Checklist del nuevo bug:" + nuevoBug.CheckList + "\n");

        TarjetaHistoria nuevaHistoria = (TarjetaHistoria) gestor.getPrototipo("HISTORIA");
        nuevaHistoria.Titulo = "Como usuario quiero una vista de mi perfil";

        System.out.println("Criterios de la nueva historia: " + nuevaHistoria.criteriosAceptacion + "\n");

        TarjetaBug prototipoOriginal = (TarjetaBug) gestor.getPrototipo("BUG");
        prototipoOriginal.Titulo = "title modificado en el original, no recomendado, es un ejemplo";
        System.out.println("Titulo del prototipo original: " + prototipoOriginal.Titulo);
        System.out.println("Titulo de la copia: " + nuevoBug.Titulo);
    }
}