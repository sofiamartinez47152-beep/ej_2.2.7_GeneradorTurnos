import java.util.ArrayList;
import java.util.List;
public class GeneradorTurnos {
    //Atributo estático privado que almacena la única instancia
    private static GeneradorTurnos instanciaUnica;
    //Atributos protegidos del sistema de turnos
    private int proximoNumero;
    private List<String> historial;
    //Constructor privado para evitar que usen 'new GeneradorTurnos()' desde afuera
    private GeneradorTurnos(){
        this.proximoNumero = 1;//Comienza a numerar desde el 1
        this.historial = new ArrayList<>();
        System.out.println("[Sistema] Generador Central de Turnos inicializado. Contador en 1.");
    }
    //Metodo estático de acceso público
    public static synchronized GeneradorTurnos getInstance(){
        //Si la instancia es única nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new GeneradorTurnos();
        }
        //Devolvemos la instancia que se creó recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
    //Metodo para pedir un turno, pero las terminales NO pueden modificar el contador directamente.
    public synchronized int solicitarTurno(String nombreTerminal){
        int numeroAsignado = proximoNumero;
        proximoNumero++;//Incrementa el contador
        //Registramos qué terminal solicitó cada número para el historial
        String registro = "Turno Nº " +numeroAsignado+ " emitido por [" +nombreTerminal+ "]";
        historial.add(registro);

        System.out.println("[" +nombreTerminal+ "] -> Entregó el Turno: #" +numeroAsignado);
        return numeroAsignado;
    }
    //Metodo para consultar el último número emitido sin incrementar el contador
    public synchronized int consultarUltimoNumero(){
        if(proximoNumero == 1){
            System.out.println("Aún no se han emitido turnos en el sistema.");
            return 0;
        }
        return proximoNumero - 1;//Se le resta 1 porque el numero que esta guardado es el que le toca al proximo, no el ultimo turno
    }
    //Metodo para mostrar el historial completo de números entregados
    public void mostrarHistorial(){
        System.out.println("\nHISTORIAL GENERAL DE TURNOS ENTREGADOS:");
        if(historial.isEmpty()){
            System.out.println("No hay registros de turnos todavía.");
        }else{
            for(String item : historial){
                System.out.println("- " + item);
            }
        }
    }
}
