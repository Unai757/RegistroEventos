import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Creamos el hashset
        Set<Asistente> asistente = new HashSet<>();
        //Creamos esta variable para decidir cuando queremos terminar el bucle switch
        boolean Programa = true;
        //Creamos esta variable para utilizarla para el switch
        int decision;
        //Creamos esta variable para usarla mas tarde
        boolean encontrado = false;
        //Creamos el while usando la variable programa que mientras sea verdadera que siga el bucle

        while (Programa) {
            System.out.println("-------------------------------------------------");
            System.out.println("1-Registrar asistente");
            System.out.println("2-Buscar asistente");
            System.out.println("3-Mostrar numero de asistentes");
            System.out.println("4-Mostar lista completo de asistentes (emails)");
            System.out.println("5-Salir");
            System.out.println("-------------------------------------------------");
            //Utilizamos la variable decision para que
            decision = sc.nextInt();
            sc.nextLine();
            switch (decision) {
                //Pedimos las variables de nombre, apellidos y email para crear un objeto y añadirlo al hashset
                case 1:
                    System.out.println("Escribe el nombre: ");
                    String nombre = sc.nextLine();
                    System.out.println("Escribe el apellido: ");
                    String apellido = sc.nextLine();
                    System.out.println("Escribe el email: ");
                    String email = sc.nextLine();
                    Asistente a = new Asistente(nombre, apellido, email);
                    asistente.add(a);
                    break;
                case 2:
                    System.out.println("Dime el email que quieres buscar ");
                    String emailbuscar = sc.nextLine();
                    for (Asistente a1 : asistente) {
                        if (a1.getEmail().equals(emailbuscar)) {

                            System.out.println("Email encontrado!");
                            System.out.println("El nombre es " + a1.getNombre());
                            System.out.println("El apellido es " + a1.getApellido());
                            System.out.println("El email es " + a1.getEmail());
                            //Al encontrar el email haremos que la variable encontrada sea true para que sepa que lo ha encontrado
                            encontrado = true;

                    }


                }
                    //Y si no lo encuentra diremos que el email no existe
                    if(!encontrado){
                        System.out.println("El email no existe!");
                    }
                    break;
                case 3:
                    //Esto para mostrar cuantos asistentes ahi en la lista
                    System.out.println("El numero de asistentes son " + asistente.size());
                    break;
                case 4:
                    //Y esto para mostrar todos los emails de los asistentes
                    for (Asistente a1 : asistente) {
                        System.out.println(a1.getEmail());
                        break;
                    }
                    //Si elige el caso 5 saldremos del programa poniendo la variable Programa en false
                case 5:
                    Programa = false;


            }
        }
    }
}
