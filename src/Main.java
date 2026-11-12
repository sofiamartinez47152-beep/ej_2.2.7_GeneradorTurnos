public class Main {
    public static void main(String[] args) {
        System.out.println("SIMULACIÓN DE TERMINALES DE ATENCIÓN DEL HOSPITAL\n");
        //Obtenemos la única instancia del generador desde tres "terminales" distintas
        GeneradorTurnos terminalNorte = GeneradorTurnos.getInstance();
        GeneradorTurnos terminalSur = GeneradorTurnos.getInstance();
        GeneradorTurnos terminalGuardia = GeneradorTurnos.getInstance();
        //Verificamos que todas las terminales comparten exactamente la misma instancia
        System.out.println("¿Terminal Norte, Sur y Guardia comparten el mismo generador?: " +(terminalNorte == terminalSur && terminalSur == terminalGuardia));
        //Simulamos al menos 20 solicitudes alternadas entre las 3 terminales
        System.out.println("\nINICIANDO SOLICITUDES ALTERNADAS (20 turnos)...");
        for(int i = 1; i <= 20; i++){
            //Rotamos la solicitud entre las tres terminales usando el operador módulo (%)
            if(i % 3 == 1){
                terminalNorte.solicitarTurno("Terminal Norte");
            }else if(i % 3 == 2){
                terminalSur.solicitarTurno("Terminal Sur");
            }else{
                terminalGuardia.solicitarTurno("Terminal Guardia");
            }
        }
        //Consultamos el último número emitido sin alterar ni incrementar el contador
        System.out.println("\n[Supervisión de Mostrador]:");
        int ultimoTurno = terminalNorte.consultarUltimoNumero();
        System.out.println("El último número emitido en las pantallas es: " + ultimoTurno);
        //Mostramos el historial completo de turnos entregados
        terminalSur.mostrarHistorial();
    }
}