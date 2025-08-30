/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modulos;

import Gestores.Listar;
import Sistema.Taller.ClasesLogicas.Categoria;
import Sistema.Taller.ClasesLogicas.Chofer;
import Sistema.Taller.ClasesLogicas.ChoferCategoria;
import Sistema.Taller.ClasesLogicas.Colectivo;
import Sistema.Taller.ClasesLogicas.Minibus;
import Sistema.Taller.ClasesLogicas.Vehiculo;
import java.util.Scanner;
import static Modulos.menu.ejecutarMenu;
import Sistema.Taller.ClasesLogicas.CategoriaClase;
import Sistema.Taller.ClasesLogicas.Ciudad;
import Sistema.Taller.ClasesLogicas.Provincia;
import Sistema.Taller.ClasesLogicas.Viaje;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;


 /**
     * Esta clase es la encargada de solicitar los datos para asociarlos a un viaje, 
     * registrar un vehiculo, registrar un chofer, planificar un nuevo viajes, o cargar
     * una patente de un colectivo para conocer sus viajes futuros.
     * 
     * 
     */
public class CargaDatos {
    
    /**
     * Método para asociar un vehículo y un chofer a un viaje.
     * 
     * Muestra al usuario las listas disponibles de vehículos, choferes y viajes,
     * solicita los datos necesarios y llama a la función encargada de la asociación.
     * Al finalizar, vuelve a mostrar el menú principal.
     * 
     */
    
    public static void CargaAsociarVehiculoChoferAViaje(){
        //Aca solo le pido los datos que necesito asociar
        Scanner sc= new Scanner(System.in);
        System.out.println("---------------------------------------------------------");
        System.out.println("Lista de vehiculos disponibles");
        System.out.println("---------------------------------------------------------");
        Listar.listarColectivos();
        Listar.listarMinibuses();
        System.out.println("---------------------------------------------------------");
        System.out.println("Ingrese patente del vehiculo que quiere asociar al viaje");
        System.out.println("---------------------------------------------------------");
        String patente = sc.nextLine();
        //Adquiero el vehiculo por patente
        Vehiculo vehiculo= menu.gestorvehiculos.getVehiculo(patente);
        Categoria c = null;
        while(vehiculo==null){
            System.out.println("---------------------------------------------------------");
            System.out.println("Vehiculo no encontrado");
            System.out.println("---------------------------------------------------------");
            Listar.listarColectivos();
            Listar.listarMinibuses();
            System.out.println("---------------------------------------------------------");
            System.out.println("Ingrese una patente valida: ");
            System.out.println("---------------------------------------------------------");
            patente = sc.nextLine();
            vehiculo=menu.gestorvehiculos.getVehiculo(patente);
        }
        
        if(vehiculo instanceof Colectivo){
            c= Categoria.COLECTIVO;
        }else{
            c=Categoria.MICROBUS;
        }
        long dni = -1;
        Chofer chofer = menu.gestorchofer.retornarChoferPorDni(dni);
        
        while(chofer==null){
            while (dni == -1) {
                
                Listar.listarChoferes();
                System.out.println("---------------------------------------------------------");
                System.out.print("Ingrese DNI del conductor: ");
                try {
                    dni = sc.nextLong();
                    chofer = menu.gestorchofer.retornarChoferPorDni(dni);
                    sc.nextLine(); // limpiar buffer
                    
                }catch (Exception e) {
                        System.out.println("DNI inválido. Ingrese solo números.");
                        sc.nextLine(); // limpiar el buffer si ingresó texto
                        dni=-1;
                }
                if(chofer==null){
                    System.out.println("No existe un chofer con ese dni, ingrese nuevamente.");
                    dni=-1;
                }
                // Comprobamos que el conductor tenga licencia para el vehículo seleccionado
                for(Chofer choferes:menu.gestorchofer.getChoferes()){
                if(choferes.equals(chofer)){
                    for(ChoferCategoria categorias : choferes.getCategorias()){
                        if(categorias.getCategoria().getTipo()!=c){
                            System.out.println("----------------------------------------------------------");
                            System.out.println("----------------------------------------------------------");
                            System.out.println("El chofer no posee licencia para este vehiculo");
                            System.out.println("Ingrese otro que si tenga permiso para conducir: "+ c);
                            System.out.println("----------------------------------------------------------");
                            dni=-1;
                            break;
                        }
                }
                    
                    
                }                
            }
                
            }
            
        }
        System.out.println("---------------------------------------------------------");
            System.out.println("Lista de viajes: ");
            System.out.println("---------------------------------------------------------");
            Listar.listarViajes();
            System.out.println("---------------------------------------------------------");
            System.out.println("Ingrese el id del viaje que quiere asociarle chofer y vehiculo");
        
        String id= sc.nextLine();
        Viaje viaje = menu.gestorviajes.retornarViajePorId(id);
            while(viaje==null){
            System.out.println("El viaje no existe, ingrese una id válida.");
            System.out.println("---------------------------------------------------------");
            System.out.println("Lista de viajes: ");
            System.out.println("---------------------------------------------------------");
            Listar.listarViajes();
            System.out.println("---------------------------------------------------------");
            System.out.println("Ingrese el id del viaje que quiere asociarle chofer y vehiculo");
            id= sc.nextLine();
            }
        
        //Llamo a asociarVehiculoChoferAViaje de metodos para trabajar con los datos recolectados        
        Metodos.asociarVehiculoChoferAViaje( id,patente, dni);
        System.out.println("---------------------------------------------------------");       
        ejecutarMenu();
    }
    
    /**
     * Método para registrar un nuevo chofer.
     * 
     * Solicita al usuario ingresar los datos del chofer, valida que el DNI sea único y correcto,
     * pide la categoría del chofer y la fecha de vencimiento de la licencia.
     * Luego, crea el objeto chofer con la categoría y lo agrega al gestor correspondiente.
     * 
     */
    public static void registroChoferes(){               
        Scanner sc = new Scanner(System.in);
        System.out.println("----------------------------------------");

        long dni = -1;

        while (true) {
            System.out.print("Ingrese DNI del chofer: ");
            try {
                dni = sc.nextLong();
                sc.nextLine(); // limpiar buffer

                // Verificar si el DNI ya existe
                boolean dniRepetido = false;
                for (Chofer c : menu.gestorchofer.getChoferes()) {
                    if (c.getDni() == dni) {
                        dniRepetido = true;
                        break;
                    }
                }

                if (dniRepetido) {
                    System.out.println("------------------------------------------------");
                    System.out.println("Ya existe un chofer con ese DNI. Ingrese otro.");
                    System.out.println("------------------------------------------------");
                } else {
                    break; // DNI válido y no repetido
                }
                
            } catch (Exception e) {
                System.out.println("DNI inválido. Ingrese solo números.");
                sc.nextLine(); // limpiar el buffer si ingresó texto
            }
        }

        System.out.print("Ingrese nombre del chofer: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese apellido del chofer: ");
        String apellido = sc.nextLine();

        System.out.print("Ingrese número de licencia del chofer: ");
        String nroLicencia = sc.nextLine();

        // Validar categoría
        CategoriaClase categoria = new CategoriaClase();
        int cat = -1;
        while (cat != 1 && cat != 2) {
            System.out.print("Ingrese categoría del chofer (1=MICROBUS, 2=COLECTIVO): ");
            try {
                cat = sc.nextInt();
                sc.nextLine(); // limpiar buffer
                if (cat == 1) {
                    categoria.setTipo(Categoria.MICROBUS);
                } else if (cat == 2) {
                    categoria.setTipo(Categoria.COLECTIVO);
                } else {
                    System.out.println("Opción inválida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("----------------------------------------");
                System.out.println("Debe ingresar un número (1 o 2).");
                System.out.println("----------------------------------------");
                sc.nextLine(); // limpiar buffer
            }
        }

        // Creamos el chofer SIN categorías (se las agregamos después)
        Chofer nuevoChofer = new Chofer(nroLicencia, dni, nombre, apellido);
        Metodos.agregarChofer(nuevoChofer);
        // Pedimos la fecha de vencimiento para la categoría
        String fechaVencimiento = "";
        LocalDate fecha = null;

        while (fecha == null) {
            System.out.print("Ingrese fecha de vencimiento de la categoría (ej: 2025-12-31): ");
            fechaVencimiento = sc.nextLine().trim();

            try {
                fecha = LocalDate.parse(fechaVencimiento); // Solo para validar
                LocalDate ahora = LocalDate.now();
                if(ahora.isAfter(fecha)){
                    System.out.println("Ingrese una fecha válida.");
                    fecha=null;
                }
            } catch (DateTimeParseException e) {
                System.out.println("------------------------------------------------");
                System.out.println("Fecha inválida. Formato correcto: YYYY-MM-DD.");
                System.out.println("------------------------------------------------");
            }
            
        }

        // Creamos la ChoferCategoria y la agregamos a la lista del chofer
        ChoferCategoria choferCategoria = new ChoferCategoria(nuevoChofer, categoria, fechaVencimiento);
        Metodos.agregarCategoria(choferCategoria);
        
        nuevoChofer.getCategorias().add(choferCategoria);
        
        
        System.out.println("-----------------------------------------");
        System.out.println("CHOFER AÑADIDO CON ÉXITO!!");
        System.out.println("-----------------------------------------");

        ejecutarMenu();
    }

    
    /**
     * Método para cargar y mostrar el informe de viajes realizados por un colectivo.
     * 
     * Solicita al usuario la patente del colectivo,
     * verifica que exista en el sistema y luego muestra el informe correspondiente.
     * 
     */
    public static void cargaInformeViajesDeColectivo(){
        //Aca solo le pido los datos que necesito asociar
        Scanner sc= new Scanner(System.in);
        Listar.listarColectivos();
        boolean patenteRepetida = false;
        String patente = null;
        while (!patenteRepetida) {
            System.out.println("------------------------------------------------");
            System.out.println("Ingrese la patente del colectivo que quiere visualizar el informe de viajes que contiene el mismo:");
            patente = sc.nextLine().trim();

            if (patente.isEmpty()) {
                System.out.println("------------------------------------------------");
                System.out.println("La patente no puede estar vacía.");
                System.out.println("------------------------------------------------");
                continue;
            }

            // Verificar si la patente existe (ignorando mayúsculas y minúsculas)
            
            for (Vehiculo v : menu.gestorvehiculos.getVehiculos()) {
                if (v.getPatente().equalsIgnoreCase(patente)) {
                    patenteRepetida = true;
                    Metodos.informeViajesDeColectivo(patente);
                    break;
                }
            }
            if(patenteRepetida ==false){
                System.out.println("------------------------------------------------");
                System.out.println("La patente no existe en el sistema.");
                System.out.println("------------------------------------------------");
                continue;
            }
            break;

        }
        Metodos.seleccionarListados();
    }
    
    /**
    * Método para registrar un vehículo en el sistema.
    * Solicita y valida los datos ingresados por el usuario, asegurando que
    * la patente sea única, que la capacidad sea un número entero positivo,
    * y que el tipo de vehículo sea válido (Colectivo o Minibus).
    * Dependiendo del tipo, se solicitan atributos específicos (doble piso, bodega, aire acondicionado).
    * Finalmente, crea el objeto correspondiente y lo agrega al sistema.
    */
    public static void registroVehiculos() {
        Scanner sc = new Scanner(System.in); 

        // ---------- Ingreso de patente con verificación de duplicados ----------
        String patente;
        while (true) {
            System.out.println("------------------------------------------------");
            System.out.println("Ingrese la patente del vehículo:");
            patente = sc.nextLine().trim();

            if (patente.isEmpty()) {
                System.out.println("------------------------------------------------");
                System.out.println("La patente no puede estar vacía.");
                System.out.println("------------------------------------------------");
                continue;
            }

            // Verificar si la patente ya existe (ignorando mayúsculas y minúsculas)
            boolean patenteRepetida = false;
            for (Vehiculo v : menu.gestorvehiculos.getVehiculos()) {
                if (v.getPatente().equalsIgnoreCase(patente)) {
                    patenteRepetida = true;
                    break;
                }
            }

            if (patenteRepetida) {
                System.out.println("------------------------------------------------");
                System.out.println("Ya existe un vehículo con esa patente. Ingrese otra.");
                System.out.println("------------------------------------------------");
            } else {
                break; // Patente válida y única
            }
        }

        // ---------- Ingreso de capacidad ----------
        int capacidad;
        while (true) {
            System.out.println("Ingrese la capacidad del vehículo:");
            if (sc.hasNextInt()) {
                capacidad = sc.nextInt();
                sc.nextLine();
                if (capacidad > 0) break;
                else {
                    System.out.println("------------------------------------------------");
                    System.out.println("La capacidad debe ser mayor a 0.");
                    System.out.println("------------------------------------------------");
                }
            } else {
                System.out.println("------------------------------------------------");
                System.out.println("Debe ingresar un número entero.");
                System.out.println("------------------------------------------------");
                sc.next(); // Limpia entrada incorrecta
            }
        }

        // ---------- Elección del tipo de vehículo ----------
        int tipo;
        while (true) {
            System.out.println("Ingrese el tipo de vehículo.");
            System.out.println("0 = Minibus, 1 = Colectivo");
            String n = sc.nextLine();
            try {
                tipo = Integer.parseInt(n);
                if (tipo == 1 || tipo == 0) break;
                else System.out.println("Opción inválida. Ingrese 1 o 0.");
            } catch (NumberFormatException e) {
                System.out.println("------------------------------------------------");
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
                System.out.println("------------------------------------------------");
            }
        }

        // ---------- Si es Colectivo ----------
        if (tipo == 1) {
            int piso;
            while (true) {
                System.out.println("¿Es doble piso? 1=Sí, 2=No");
                try {
                    piso = Integer.parseInt(sc.nextLine());
                    if (piso == 1 || piso == 2) break;
                    else System.out.println("Opción inválida. Ingrese 1 o 2.");
                } catch (NumberFormatException e) {
                    System.out.println("------------------------------------------------");
                    System.out.println("Debe ingresar un número entero.");
                    System.out.println("------------------------------------------------");
                }
            }

            boolean doblePiso = piso == 1;
            Vehiculo v = new Colectivo(doblePiso, patente, capacidad);
            Metodos.agregarVehiculo(v);

        } else {
            // ---------- Si es Minibus ----------
            int bodega;
            while (true) {
                System.out.println("¿Tiene bodega? 1=Sí, 2=No");
                try {
                    bodega = Integer.parseInt(sc.nextLine());
                    if (bodega == 1 || bodega == 2) break;
                    else System.out.println("Opción inválida. Ingrese 1 o 2.");
                } catch (NumberFormatException e) {
                    System.out.println("------------------------------------------------");
                    System.out.println("Debe ingresar un número entero.");
                    System.out.println("------------------------------------------------");
                }
            }

            int aire;
            while (true) {
                System.out.println("¿Tiene aire acondicionado? 1=Sí, 2=No");
                try {
                    aire = Integer.parseInt(sc.nextLine());
                    if (aire == 1 || aire == 2) break;
                    else System.out.println("Opción inválida. Ingrese 1 o 2.");
                } catch (NumberFormatException e) {
                    System.out.println("------------------------------------------------");
                    System.out.println("Debe ingresar un número entero.");
                    System.out.println("------------------------------------------------");
                }
            }

            boolean tieneBodega = bodega == 1;
            boolean tieneAire = aire == 1;

            Vehiculo m = new Minibus(tieneBodega, tieneAire, patente, capacidad);
            Metodos.agregarVehiculo(m);
        }

        // ---------- Finalización ----------
        System.out.println("--------------------------------------");
        System.out.println("El vehículo se guardó con éxito.");
        System.out.println("--------------------------------------");
        ejecutarMenu();
    }


  /**
    * Método para planificar un viaje.
    * Solicita al usuario que ingrese la información del viaje, realizando
    * validaciones en cada paso:
    * - ID única y no vacía.
    * - Fecha del viaje en formato válido y que sea una fecha futura.
    * - Horas de salida y llegada en formato hh:mm válidas, con restricción de hora futura si es el mismo día.
    * - Selección de provincias de origen y destino entre valores predefinidos.
    * - Ingreso de ciudades de origen y destino no vacías.
    * Crea el objeto Viaje con los datos recopilados y lo agrega al sistema.
    */
    public static void planificarViaje() {        
        Scanner sc = new Scanner(System.in);

        // Valido ID 
        String id;
        while (true) {
            System.out.println("------------------------------------------------");
            System.out.println("Ingrese la ID del viaje:");
            id = sc.nextLine().trim();

            if (id.isEmpty()) {
                System.out.println("------------------------------------------------");
                System.out.println("La ID no puede estar vacía.");
                System.out.println("------------------------------------------------");
                continue;
            }

            // Verifico que no se repita la ID 
            boolean idRepetida = false;
            ArrayList<Viaje> viajes = menu.gestorviajes.getViajes();
            for (Viaje v : viajes) {
                if (v.getId().equalsIgnoreCase(id)) {
                    idRepetida = true;
                    break;
                }
            }

            if (idRepetida) {
                System.out.println("------------------------------------------------");
                System.out.println("Ya existe un viaje con esa ID. Ingrese otra.");
                System.out.println("------------------------------------------------");
            } else {
                break; // ID válida y no repetida
            }
        }

     // --- Validar fecha ---
     
        String fecha = null;
        String horaSalida = null;
        int bandera = 0;
        int verificoSalida=0;
        while (fecha == null||bandera==0) {
            System.out.println("Ingrese la fecha del viaje (formato YYYY-MM-DD):");
            String fechaTexto = sc.nextLine().trim();
            try {
                LocalDate.parse(fechaTexto);  // Validación
               
                LocalDate fechaviaje = LocalDate.parse(fechaTexto);
                LocalDate fechaactual = LocalDate.now();
                if(fechaactual.isBefore(fechaviaje)){
                    verificoSalida=0;
                    bandera=1;
                     fecha = fechaTexto;           // Guardar como String
                }
                 if(fechaactual.isAfter(fechaviaje)){
                System.out.println("La fecha debe ser una fecha futura.");
                bandera=0;
                }else{
                if(fechaactual.equals(fechaviaje)){
                    String horaSalida1 = null;
                    while (horaSalida1 == null) {
                        System.out.println("Ingrese la hora de Salida (formato hh:mm):");
                        String horaTexto = sc.nextLine().trim();
                        try {
                            LocalTime.parse(horaTexto);  // Validación
                            horaSalida1 =horaTexto;
                            LocalTime tactual = LocalTime.now();
                            LocalTime tviaje = LocalTime.parse(horaSalida1);
                            if(tactual.isAfter(tviaje)){
                                System.out.println("La hora ingresada no puede ser pasada. Debe ser a futuro.");
                                horaSalida1 = null;
                                bandera=0;
                            }
                            if(tactual.isBefore(tviaje)){
                                horaSalida=horaTexto;
                                bandera=1;
                                verificoSalida=1;
                                fecha = fechaTexto;           // Guardar como String
                            }
                        } catch (DateTimeParseException e) {
                            System.out.println("------------------------------------------------");
                            System.out.println("Hora inválida. Debe usar formato hh:mm.");
                            System.out.println("------------------------------------------------");
                        }
                    }
                }
            }
            } catch (DateTimeParseException e) {
                System.out.println("------------------------------------------------");
                System.out.println("Fecha inválida. Debe usar formato YYYY-MM-DD.");
                System.out.println("------------------------------------------------");
            }
        }
        if(verificoSalida==0){
            // --- Validar hora de salida ---
            while (horaSalida == null) {
                System.out.println("Ingrese la hora de salida (formato hh:mm):");
                String horaTexto = sc.nextLine().trim();
                try {
                    LocalTime.parse(horaTexto);  // Validación
                    horaSalida = horaTexto;      // Guardar como String
                } catch (DateTimeParseException e) {
                    System.out.println("------------------------------------------------");
                    System.out.println("Hora inválida. Debe usar formato hh:mm.");
                    System.out.println("------------------------------------------------");
                }
            }
        }

        // --- Validar hora de llegada ---
        String horaLlegada = null;
        while (horaLlegada == null) {
            System.out.println("Ingrese la hora de llegada (formato hh:mm):");
            String horaTexto = sc.nextLine().trim();
            try {
                LocalTime.parse(horaTexto);  // Validación
                horaLlegada = horaTexto;     // Guardar como String
            } catch (DateTimeParseException e) {
                System.out.println("------------------------------------------------");
                System.out.println("Hora inválida. Debe usar formato hh:mm.");
                System.out.println("------------------------------------------------");
            }
        }

        // --- Validar Provincia destino ---
        Provincia provinciaDestino = null;
        while (provinciaDestino == null) {
            System.out.println("-----------------------------------------");
            System.out.println("¿Cuál es la Provincia de Destino?");
            Provincia[] provincias = Provincia.values();
            for (int i = 0; i < provincias.length; i++) {
                System.out.println((i + 1) + ". " + provincias[i]);
            }
            System.out.print("Seleccione un número: ");
            String linea = sc.nextLine().trim();
            try {
                int opcion = Integer.parseInt(linea) - 1;// para que no se rompa
                if (opcion >= 0 && opcion < provincias.length) {
                    provinciaDestino = provincias[opcion];
                } else {
                    System.out.println("------------------------------------------------");
                    System.out.println("Opción inválida. Intente de nuevo.");
                    System.out.println("------------------------------------------------");
                }
            } catch (NumberFormatException e) {
                System.out.println("------------------------------------------------");
                System.out.println("Debe ingresar un número entero válido.");
                System.out.println("------------------------------------------------");
            }
        }

        // --- Validar Ciudad destino ---
        String nombreDestino;
        while (true) {
            System.out.println("¿Cuál es la Ciudad de destino?");
            nombreDestino = sc.nextLine().trim();
            if (!nombreDestino.isEmpty()) break;
            System.out.println("------------------------------------------------");
            System.out.println("El nombre de la ciudad no puede estar vacío.");
            System.out.println("------------------------------------------------");
        }
        Ciudad ciudadDestino = new Ciudad(nombreDestino, provinciaDestino);

        // --- Validar Provincia origen ---
        Provincia provinciaOrigen = null;
        while (provinciaOrigen == null) {
            System.out.println("¿Cuál es la Provincia de Origen?");
            Provincia[] provincias = Provincia.values();
            for (int i = 0; i < provincias.length; i++) {
                System.out.println((i + 1) + ". " + provincias[i]);
            }
            System.out.print("Seleccione un número: ");
            if (sc.hasNextInt()) {
                int opcion = sc.nextInt() - 1;
                sc.nextLine(); // limpiar buffer
                if (opcion >= 0 && opcion < provincias.length) {
                    provinciaOrigen = provincias[opcion];
                } else {
                    System.out.println("------------------------------------------------");
                    System.out.println("Opción inválida. Intente de nuevo.");
                    System.out.println("------------------------------------------------");
                }
            } else {
                System.out.println("------------------------------------------------");
                System.out.println("Debe ingresar un número entero.");
                System.out.println("------------------------------------------------");
                sc.nextLine(); // limpiar entrada inválida
            }
        }

        // --- Validar Ciudad origen ---
        String nombreOrigen;
        while (true) {
            System.out.println("¿Cuál es la Ciudad de origen?");
            nombreOrigen = sc.nextLine().trim();
            if (!nombreOrigen.isEmpty()) break;
            System.out.println("------------------------------------------------");
            System.out.println("El nombre de la ciudad no puede estar vacío.");
            System.out.println("------------------------------------------------");
        }
        Ciudad ciudadOrigen = new Ciudad(nombreOrigen, provinciaOrigen);

        // --- Crear el viaje y agregarlo ---
        Viaje viaje = new Viaje(ciudadOrigen, ciudadDestino, fecha, horaLlegada, horaSalida);
        viaje.setId(id);
        Metodos.agregarViaje(viaje);
        System.out.println("-----------------------------------------");
        System.out.println("VIAJE AÑADIDO CON EXITO!!");
        System.out.println("-----------------------------------------");
        // --- Volver al menú ---
        ejecutarMenu();
    }

}
