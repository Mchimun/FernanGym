package ejemplos;

import java.util.Scanner;

// Como puedes ver, use la IA para describir el codigo, la usa para corregor cosas que no conseguia que funcionara, cambia lo que quieras que pienses que sea raro o demasiado maquina

/**
 * FernanGym - Tema 2 -> PARTE DEL COMPAÑERO A (usuarios, acceso y menús).
 *
 *  - Esta parte (hecha): usuarios, login con bloqueo, los 3 menús, panel de control del
 *    administrador, configuración y cerrar sesión.
 *  - Parte del compañero B (ya añadida): variables de las clases, cartera digital,
 *    "Invita a un amigo" y el bloque de clases (listado, detalle, crear, modificar,
 *    eliminar e inscripción).
 *
 *
 * IDENTIFICADORES DE USUARIO (idActual): 1 = administrador, 2 = entrenador, 3 y 4 = socios.
 *
 * VARIABLES COMPARTIDAS entre las dos partes:
 *  - idActual ........ id del usuario con la sesión iniciada.
 *  - esAdmin, esEntrenador, esSocio ... perfil del usuario actual.
 *  - actNombre, actCont, actSaldo, actAmigos ... copia de trabajo del usuario actual
 *    (se vuelca a u1..u4 al cerrar sesión).
 *  - u1Saldo, u2Saldo, u3Saldo, u4Saldo ... saldos de cada usuario. Cuando un socio se inscribe,
 *    el 10 % va a u1Saldo (admin) y el 90 % a u2Saldo (entrenador). OJO: el saldo del usuario
 *    que tiene la sesión iniciada está en actSaldo, no en u?Saldo.
 *  - accion .......... lo que ha elegido el usuario en el menú: "Mis_Clases", "Clases", "Cartera"
 *    y "Amigos" son las que gestiona la parte B.
 */
public class miParteTema2 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);


        // ===================== USUARIOS =====================
        // Datos de los usuarios creados directamente en el código: nombre, contraseña y saldo.
        // Entrenador y socios tienen además "Bloq" (cuenta bloqueada) y "Fallos" (contraseñas
        // incorrectas seguidas). Los socios guardan también su cadena de amigos referidos.
        String u1Nombre = "admin", u1Cont = "admin123";
        double u1Saldo = 0;

        String u2Nombre = "entrenador", u2Cont = "entre123";
        double u2Saldo = 0;
        boolean u2Bloq = false;
        int u2Fallos = 0;

        String u3Nombre = "socio1", u3Cont = "socio123", u3Amigos = "";
        double u3Saldo = 100; // saldo inicial de prueba
        boolean u3Bloq = false;
        int u3Fallos = 0;

        String u4Nombre = "socio2", u4Cont = "socio456", u4Amigos = "";
        double u4Saldo = 100; // saldo inicial de prueba
        boolean u4Bloq = false;
        int u4Fallos = 0;

        // Usuario con la sesión iniciada. Al entrar se copian aquí sus datos, se trabaja con ellos
        // y al cerrar sesión se vuelcan de nuevo a u1..u4 (así no hace falta un array de usuarios).
        int idActual = 0;
        String actNombre = "", actCont = "", actAmigos = "";
        double actSaldo = 0;


        // ===================== DATOS DE LAS CLASES (parte del compañero) =====================
        // Se guardan los datos de las tres clases sin utilizar arrays ni listas.
        boolean c1Existe = false, c2Existe = false, c3Existe = false;
        String c1Nombre = "", c1Descripcion = "", c1Categoria = "", c1Fecha = "", c1Sala = "";
        String c2Nombre = "", c2Descripcion = "", c2Categoria = "", c2Fecha = "", c2Sala = "";
        String c3Nombre = "", c3Descripcion = "", c3Categoria = "", c3Fecha = "", c3Sala = "";
        int c1Aforo = 0, c1Inscritos = 0, c1Creador = 0, c1Tipos = 0;
        int c2Aforo = 0, c2Inscritos = 0, c2Creador = 0, c2Tipos = 0;
        int c3Aforo = 0, c3Inscritos = 0, c3Creador = 0, c3Tipos = 0;

        String c1Tipo1 = "", c1Tipo2 = "", c1Tipo3 = "";
        String c2Tipo1 = "", c2Tipo2 = "", c2Tipo3 = "";
        String c3Tipo1 = "", c3Tipo2 = "", c3Tipo3 = "";
        int c1Plazas1 = 0, c1Plazas2 = 0, c1Plazas3 = 0, c1Ocupadas1 = 0, c1Ocupadas2 = 0, c1Ocupadas3 = 0;
        int c2Plazas1 = 0, c2Plazas2 = 0, c2Plazas3 = 0, c2Ocupadas1 = 0, c2Ocupadas2 = 0, c2Ocupadas3 = 0;
        int c3Plazas1 = 0, c3Plazas2 = 0, c3Plazas3 = 0, c3Ocupadas1 = 0, c3Ocupadas2 = 0, c3Ocupadas3 = 0;
        double c1Precio1 = 0, c1Precio2 = 0, c1Precio3 = 0;
        double c2Precio1 = 0, c2Precio2 = 0, c2Precio3 = 0;
        double c3Precio1 = 0, c3Precio2 = 0, c3Precio3 = 0;
        int c1Socio3 = 0, c1Socio4 = 0, c2Socio3 = 0, c2Socio4 = 0, c3Socio3 = 0, c3Socio4 = 0;
        double c1Pago3 = 0, c1Pago4 = 0, c2Pago3 = 0, c2Pago4 = 0, c3Pago3 = 0, c3Pago4 = 0;

        // ===================== PROGRAMA PRINCIPAL =====================
        // Bucle principal: pantalla de inicio (iniciar sesión / salir). Se repite hasta que se elige salir.
        boolean salirApp = false;
        while (!salirApp) {
            System.out.println("\n");
            System.out.println("1. Iniciar sesión");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            String opLogin = s.nextLine();

            if (opLogin.equals("0")) {
                salirApp = true;

            } else if (opLogin.equals("1")) {
                // ---------- LOGIN ----------
                // Se pide usuario y contraseña. Primero se busca el id del usuario por su nombre; si no
                // existe se da un mensaje genérico.
                System.out.print("Usuario: ");
                String usuarioIntro = s.nextLine();
                System.out.print("Contraseña: ");
                String contIntro = s.nextLine();

                int idLogin = 0;
                if (usuarioIntro.equals(u1Nombre)) {
                    idLogin = 1;
                } else{
                    if (usuarioIntro.equals(u2Nombre)) {
                        idLogin = 2;
                    } else{
                        if (usuarioIntro.equals(u3Nombre)) {
                            idLogin = 3;
                        } else{
                            if (usuarioIntro.equals(u4Nombre)) {
                                idLogin = 4;
                            }
                        }
                    }
                }

                if (idLogin == 0) {
                    System.out.println("Usuario o contraseña incorrectos");
                } else {
                    String contReal = "";
                    boolean estaBloqueado = false;
                    if (idLogin == 1) {
                        contReal = u1Cont;
                    } else{
                        if (idLogin == 2) {
                            contReal = u2Cont;
                            estaBloqueado = u2Bloq;
                        } else{
                            if (idLogin == 3) {
                                contReal = u3Cont;
                                estaBloqueado = u3Bloq;
                            } else {
                                contReal = u4Cont;
                                estaBloqueado = u4Bloq;
                            }
                        }
                    }

                    if (estaBloqueado) {
                        System.out.println("Tu cuenta está bloqueada, contacta con el administrador para que la desbloquee");

                    } else if (contIntro.equals(contReal)) {
                        // Contraseña correcta: se reinician los fallos y se cargan los datos del usuario
                        // en las variables act... Se calculan también los booleanos de perfil.
                        idActual = idLogin;
                        if (idActual == 1) {
                            actNombre = u1Nombre;
                            actCont = u1Cont;
                            actSaldo = u1Saldo;
                            actAmigos = "";
                        } else{
                            if (idActual == 2) {
                                u2Fallos = 0;
                                actNombre = u2Nombre;
                                actCont = u2Cont;
                                actSaldo = u2Saldo;
                                actAmigos = "";
                            } else{
                                if (idActual == 3) {
                                    u3Fallos = 0;
                                    actNombre = u3Nombre;
                                    actCont = u3Cont;
                                    actSaldo = u3Saldo;
                                    actAmigos = u3Amigos;
                                } else {
                                    u4Fallos = 0;
                                    actNombre = u4Nombre;
                                    actCont = u4Cont;
                                    actSaldo = u4Saldo;
                                    actAmigos = u4Amigos;
                                }
                            }
                        }

                        boolean esAdmin = false;
                        boolean esEntrenador = false;
                        boolean esSocio = false;

                        if (idActual == 1){
                            esAdmin = true;
                        }

                        if (idActual == 2){
                            esEntrenador = true;
                        }

                        if (idActual >= 3){
                            esSocio = true;
                        }

                        String rolNombre = "";
                        if (esAdmin) {
                            rolNombre = "Administrador";
                        } else if (esEntrenador) {
                            rolNombre = "Entrenador";
                        } else {
                            rolNombre = "Socio";
                        }

                        System.out.println("\nBienvenido, " + actNombre + " (" + rolNombre + ")");

                        // ---------- SESIÓN ----------
                        // Bucle del menú del usuario. Se muestra el menú de su perfil, se traduce la opción
                        // numérica a una "accion" (así el resto del código no depende de la numeración)
                        // y se ejecuta la acción hasta que elige "Cerrar sesión".
                        boolean cerrarSesion = false;
                        while (!cerrarSesion) {
                            System.out.println("\n----- Menú " + rolNombre + " -----");
                            String accion = "";
                            if (esSocio) {
                                System.out.println("1. Mis clases");
                                System.out.println("2. Clases");
                                System.out.println("3. Cartera digital");
                                System.out.println("4. Invita a un amigo");
                                System.out.println("5. Configuración");
                                System.out.println("6. Cerrar sesión");
                            } else{
                                if (esEntrenador) {
                                    System.out.println("1. Mis clases");
                                    System.out.println("2. Cartera digital");
                                    System.out.println("3. Configuración");
                                    System.out.println("4. Cerrar sesión");
                                } else {
                                    System.out.println("1. Panel de control");
                                    System.out.println("2. Clases");
                                    System.out.println("3. Cartera digital");
                                    System.out.println("4. Configuración");
                                    System.out.println("5. Cerrar sesión");
                                }
                            }

                            System.out.print("Opción: ");
                            String opMenu = s.nextLine();

                            // Se traduce la opción numérica a una acción según el perfil (cada perfil
                            // tiene un menú distinto): socio, entrenador o administrador.
                            if (esSocio) {
                                switch (opMenu) {
                                    case "1":
                                        accion = "Mis_Clases";
                                        break;
                                    case "2":
                                        accion = "Clases";
                                        break;
                                    case "3":
                                        accion = "Cartera";
                                        break;
                                    case "4":
                                        accion = "Amigos";
                                        break;
                                    case "5":
                                        accion = "Config";
                                        break;
                                    case "6":
                                        accion = "Salir";
                                        break;
                                }
                            } else{
                                if (esEntrenador) {
                                    switch (opMenu) {
                                        case "1":
                                            accion = "Mis_Clases";
                                            break;
                                        case "2":
                                            accion = "Cartera";
                                            break;
                                        case "3":
                                            accion = "Config";
                                            break;
                                        case "4":
                                            accion = "Salir";
                                            break;
                                    }
                                } else {
                                    switch (opMenu) {
                                        case "1":
                                            accion = "Panel";
                                            break;
                                        case "2":
                                            accion = "Clases";
                                            break;
                                        case "3":
                                            accion = "Cartera";
                                            break;
                                        case "4":
                                            accion = "Config";
                                            break;
                                        case "5":
                                            accion = "Salir";
                                            break;
                                    }
                                }
                            }

                            if (accion.equals("")) {
                                System.out.println("No existe esta opción");

                            } else if (accion.equals("Salir")) {
                                // Cerrar sesión: se sale del bucle del menú y se vuelve al login.
                                cerrarSesion = true;

                            } else if (accion.equals("Panel")) {
                                // ===================== PANEL DE CONTROL (ADMIN) =====================
                                // Muestra el estado de entrenador y socios y permite bloquear o desbloquear
                                // a uno de ellos indicando su ID. Al desbloquear se reinician sus fallos.
                                boolean volverPanel = false;
                                while (!volverPanel) {
                                    System.out.println("\n--- Panel de control ---");
                                    String estado2 = "activo", estado3 = "activo", estado4 = "activo";
                                    if (u2Bloq) estado2 = "bloqueado";
                                    if (u3Bloq) estado3 = "bloqueado";
                                    if (u4Bloq) estado4 = "bloqueado";

                                    System.out.println("[2] " + u2Nombre + " (entrenador): " + estado2);
                                    System.out.println("[3] " + u3Nombre + " (socio): " + estado3);
                                    System.out.println("[4] " + u4Nombre + " (socio): " + estado4);
                                    System.out.println("1. Bloquear usuario");
                                    System.out.println("2. Desbloquear usuario");
                                    System.out.println("0. Volver");
                                    System.out.print("Opción: ");
                                    String opPanel = s.nextLine();

                                    if (opPanel.equals("0")) {
                                        volverPanel = true;
                                    } else if (opPanel.equals("1") || opPanel.equals("2")) {
                                        System.out.print("ID del usuario (2, 3 o 4): ");
                                        String idUsuarioPanel = s.nextLine();

                                        boolean bloquear = false;
                                        if (opPanel.equals("1")) {
                                            bloquear = true;
                                        }

                                        if (idUsuarioPanel.equals("2")) {
                                            u2Bloq = bloquear;
                                            u2Fallos = 0;
                                        } else{
                                            if (idUsuarioPanel.equals("3")) {
                                                u3Bloq = bloquear;
                                                u3Fallos = 0;
                                            } else if (idUsuarioPanel.equals("4")) {
                                                u4Bloq = bloquear;
                                                u4Fallos = 0;
                                            }
                                        }
                                        if (idUsuarioPanel.equals("2") || idUsuarioPanel.equals("3") || idUsuarioPanel.equals("4")) {
                                            if (bloquear) {
                                                System.out.println("Usuario bloqueado");
                                            } else {
                                                System.out.println("Usuario desbloqueado");
                                            }
                                        } else {
                                            System.out.println("ID de usuario no válido");
                                        }
                                    } else {
                                        System.out.println("No existe esta opción");
                                    }
                                }

                            } else if (accion.equals("Cartera")) {
                                // ===================== CARTERA DIGITAL =====================
                                System.out.println("Tu saldo actual es de: " + actSaldo + " euros");
                                System.out.println("1. Añadir saldo");
                                System.out.println("2. Retirar saldo");
                                System.out.println("0. Volver");
                                System.out.print("Opción: ");
                                String opCartera = s.nextLine();
                                if (opCartera.equals("1") || opCartera.equals("2")) {
                                    System.out.print("Cantidad: ");
                                    String textoCantidad = s.nextLine();
                                    double cantidad = 0;
                                    cantidad = Double.parseDouble(textoCantidad);
                                    if (cantidad <= 0) {
                                        System.out.println("Introduce una cantidad mayor a 0");
                                    } else if (opCartera.equals("1")) {
                                        actSaldo = actSaldo + cantidad;
                                        System.out.println("Tu nuevo saldo es de: " + actSaldo);
                                    } else if (cantidad > actSaldo) {
                                        System.out.println("No tienes saldo suficiente.");
                                    } else {
                                        actSaldo = actSaldo - cantidad;
                                        System.out.println("Tu nuevo saldo es de: " + actSaldo);
                                    }
                                } else if (!opCartera.equals("0")) {
                                    System.out.println("No existe esta opción");
                                }



                            } else if (accion.equals("Amigos")) {
                                // ===================== INVITA A UN AMIGO =====================
                                System.out.println("Tenemos estos correos: " + actAmigos);
                                System.out.print("Escribe el correo que quieres añadir (0 para volver): ");
                                String correoNuevo = s.nextLine().trim();
                                if (!correoNuevo.equals("0")) {
                                    boolean correoValido = correoNuevo.contains("@") && correoNuevo.contains(".");
                                    boolean correoRepetido = false;
                                    String amigosMinusculas = actAmigos.toLowerCase();
                                    if (amigosMinusculas.equals(correoNuevo.toLowerCase())
                                            || amigosMinusculas.startsWith(correoNuevo.toLowerCase() + ",")
                                            || amigosMinusculas.endsWith(", " + correoNuevo.toLowerCase())
                                            || amigosMinusculas.contains(", " + correoNuevo.toLowerCase() + ", ")) {
                                        correoRepetido = true;
                                    }
                                    if (!correoValido) {
                                        System.out.println("El correo no funciona");
                                    } else if (correoRepetido) {
                                        System.out.println("Ese correo ya estaba puesto");
                                    } else {
                                        if (actAmigos.equals("")) {
                                            actAmigos = correoNuevo;
                                        } else {
                                            actAmigos = actAmigos + ", " + correoNuevo;
                                        }
                                        System.out.println("Se ha añadido el correo");
                                    }
                                }



                            } else if (accion.equals("Config")) {
                                // ===================== CONFIGURACIÓN =====================
                                // Cambio de contraseña (pide antes la actual y confirmación de la nueva) y
                                // cambio de nombre de usuario (no vacío y no repetido con otro usuario).
                                boolean volverConfig = false;
                                while (!volverConfig) {
                                    System.out.println("\n--- Configuración ---");
                                    System.out.println("Usuario actual: " + actNombre);
                                    System.out.println("1. Cambiar contraseña");
                                    System.out.println("2. Cambiar nombre de usuario");
                                    System.out.println("0. Volver");
                                    System.out.print("Opción: ");
                                    String opConfig = s.nextLine();

                                    if (opConfig.equals("0")) {
                                        volverConfig = true;
                                    } else{
                                        if (opConfig.equals("1")) {
                                            System.out.print("Contraseña actual: ");
                                            String contActualIntro = s.nextLine();
                                            if (!contActualIntro.equals(actCont)) {
                                                System.out.println("Contraseña incorrecta");
                                            } else {
                                                System.out.print("Nueva contraseña (mínimo 4 caracteres): ");
                                                String contNueva = s.nextLine();
                                                if (contNueva.length() < 4) {
                                                    System.out.println("La contraseña debe tener al menos 4 caracteres");
                                                } else{
                                                    if (contNueva.equals(actCont)) {
                                                        System.out.println("La nueva contraseña no puede ser igual a la anterior");
                                                    } else {
                                                        System.out.print("Repite la nueva contraseña: ");
                                                        if (s.nextLine().equals(contNueva)) {
                                                            actCont = contNueva;
                                                            System.out.println("Se ha cambiado la contraseña");
                                                        } else {
                                                            System.out.println("Las contraseñas no coinciden");
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (opConfig.equals("2")) {
                                            System.out.print("Nuevo nombre de usuario: ");
                                            String nombreNuevo = s.nextLine();

                                            boolean nombreOcupado = false;
                                            if (idActual != 1 && nombreNuevo.equalsIgnoreCase(u1Nombre)) nombreOcupado = true;
                                            if (idActual != 2 && nombreNuevo.equalsIgnoreCase(u2Nombre)) nombreOcupado = true;
                                            if (idActual != 3 && nombreNuevo.equalsIgnoreCase(u3Nombre)) nombreOcupado = true;
                                            if (idActual != 4 && nombreNuevo.equalsIgnoreCase(u4Nombre)) nombreOcupado = true;

                                            if (nombreNuevo.isEmpty()) {
                                                System.out.println("El nombre de usuario no puede estar vacío");
                                            } else{
                                                if (nombreNuevo.equals("0")) {
                                                    System.out.println("Ese nombre de usuario no está permitido");
                                                } else{
                                                    if (nombreOcupado) {
                                                        System.out.println("Ese nombre de usuario ya se está usando");
                                                    } else {
                                                        actNombre = nombreNuevo;
                                                        System.out.println("Nombre de usuario cambiado correctamente");
                                                    }
                                                }
                                            }
                                        } else {
                                            System.out.println("No se puede usar esa opción");
                                        }
                                    }
                                }

                            } else {
                                // ===================== BLOQUE DE CLASES =====================
                                if (accion.equals("Mis_Clases") && esEntrenador) {
                                    System.out.println("Mis Clases");
                                    if (c1Existe && c1Creador == idActual) {
                                        System.out.println("1. " + c1Nombre);
                                    }
                                    if (c2Existe && c2Creador == idActual) {
                                        System.out.println("2. " + c2Nombre);
                                    }
                                    if (c3Existe && c3Creador == idActual) {
                                        System.out.println("3. " + c3Nombre);
                                    }
                                    System.out.println("4. Crear clase");
                                    System.out.println("5. Modificar clase");
                                    System.out.println("6. Eliminar clase");
                                    System.out.println("0. Volver");
                                    System.out.print("Opción: ");
                                    String opClase = s.nextLine();

                                    if (opClase.equals("4")) {
                                        int numeroLibre = 0;
                                        if (!c1Existe) {
                                            numeroLibre = 1;
                                        } else if (!c2Existe) {
                                            numeroLibre = 2;
                                        } else if (!c3Existe) {
                                            numeroLibre = 3;
                                        }

                                        if (numeroLibre == 0) {
                                            System.out.println("Ya hay 3 clases creadas");
                                        } else {
                                            System.out.print("Nombre de la clase: ");
                                            String nombreClase = s.nextLine();
                                            System.out.print("Descripción: ");
                                            String descripcionClase = s.nextLine();
                                            System.out.print("Categoría: ");
                                            String categoriaClase = s.nextLine();
                                            System.out.print("Fecha y hora: ");
                                            String fechaClase = s.nextLine();
                                            System.out.print("Sala: ");
                                            String salaClase = s.nextLine();
                                            System.out.print("Aforo total: ");
                                            String textoAforo = s.nextLine();
                                            int aforoClase = 0;
                                            aforoClase = Integer.parseInt(textoAforo);

                                            if (aforoClase <= 0) {
                                                System.out.println("El aforo tiene que ser más de 0");
                                            } else {
                                                System.out.print("Número de tipos de plaza (1-3): ");
                                                String textoTipos = s.nextLine();
                                                int numeroTipos = 0;
                                                numeroTipos = Integer.parseInt(textoTipos);

                                                if (numeroTipos < 1 || numeroTipos > 3) {
                                                    System.out.println("Número de tipos no válido");
                                                } else {
                                                    String tipo1 = "", tipo2 = "", tipo3 = "";
                                                    int plazas1 = 0, plazas2 = 0, plazas3 = 0;
                                                    double precio1 = 0, precio2 = 0, precio3 = 0;
                                                    int sumaPlazas = 0;
                                                    boolean tiposCorrectos = true;

                                                    System.out.print("Descripción tipo 1: ");
                                                    tipo1 = s.nextLine();
                                                    System.out.print("Plazas tipo 1: ");
                                                    String textoPlazas1 = s.nextLine();
                                                    plazas1 = Integer.parseInt(textoPlazas1);
                                                    System.out.print("Precio tipo 1: ");
                                                    String textoPrecio1 = s.nextLine();
                                                    precio1 = Double.parseDouble(textoPrecio1);
                                                    sumaPlazas = plazas1;

                                                    if (numeroTipos >= 2) {
                                                        System.out.print("Descripción tipo 2: ");
                                                        tipo2 = s.nextLine();
                                                        System.out.print("Plazas tipo 2: ");
                                                        String textoPlazas2 = s.nextLine();
                                                        plazas2 = Integer.parseInt(textoPlazas2);
                                                        System.out.print("Precio tipo 2: ");
                                                        String textoPrecio2 = s.nextLine();
                                                        precio2 = Double.parseDouble(textoPrecio2);
                                                        sumaPlazas = sumaPlazas + plazas2;
                                                    }
                                                    if (numeroTipos >= 3) {
                                                        System.out.print("Descripción tipo 3: ");
                                                        tipo3 = s.nextLine();
                                                        System.out.print("Plazas tipo 3: ");
                                                        String textoPlazas3 = s.nextLine();
                                                        plazas3 = Integer.parseInt(textoPlazas3);
                                                        System.out.print("Precio tipo 3: ");
                                                        String textoPrecio3 = s.nextLine();
                                                        precio3 = Double.parseDouble(textoPrecio3);
                                                        sumaPlazas = sumaPlazas + plazas3;
                                                    }

                                                    if (!tiposCorrectos || plazas1 <= 0 || (numeroTipos >= 2 && plazas2 <= 0)
                                                            || (numeroTipos >= 3 && plazas3 <= 0) || precio1 < 0
                                                            || (numeroTipos >= 2 && precio2 < 0) || (numeroTipos >= 3 && precio3 < 0)
                                                            || sumaPlazas > aforoClase) {
                                                        System.out.println("Revisa las plazas, precios y aforo");
                                                    } else if (numeroLibre == 1) {
                                                        c1Existe = true;
                                                        c1Nombre = nombreClase;
                                                        c1Descripcion = descripcionClase;
                                                        c1Categoria = categoriaClase;
                                                        c1Fecha = fechaClase;
                                                        c1Sala = salaClase;
                                                        c1Aforo = aforoClase;
                                                        c1Creador = idActual;
                                                        c1Tipos = numeroTipos;
                                                        c1Tipo1 = tipo1;
                                                        c1Tipo2 = tipo2;
                                                        c1Tipo3 = tipo3;
                                                        c1Plazas1 = plazas1;
                                                        c1Plazas2 = plazas2;
                                                        c1Plazas3 = plazas3;
                                                        c1Precio1 = precio1;
                                                        c1Precio2 = precio2;
                                                        c1Precio3 = precio3;
                                                        System.out.println("Se ha creado la clase");
                                                    } else if (numeroLibre == 2) {
                                                        c2Existe = true;
                                                        c2Nombre = nombreClase;
                                                        c2Descripcion = descripcionClase;
                                                        c2Categoria = categoriaClase;
                                                        c2Fecha = fechaClase;
                                                        c2Sala = salaClase;
                                                        c2Aforo = aforoClase;
                                                        c2Creador = idActual;
                                                        c2Tipos = numeroTipos;
                                                        c2Tipo1 = tipo1;
                                                        c2Tipo2 = tipo2;
                                                        c2Tipo3 = tipo3;
                                                        c2Plazas1 = plazas1;
                                                        c2Plazas2 = plazas2;
                                                        c2Plazas3 = plazas3;
                                                        c2Precio1 = precio1;
                                                        c2Precio2 = precio2;
                                                        c2Precio3 = precio3;
                                                        System.out.println("Se ha creado la clase");
                                                    } else {
                                                        c3Existe = true;
                                                        c3Nombre = nombreClase;
                                                        c3Descripcion = descripcionClase;
                                                        c3Categoria = categoriaClase;
                                                        c3Fecha = fechaClase;
                                                        c3Sala = salaClase;
                                                        c3Aforo = aforoClase;
                                                        c3Creador = idActual;
                                                        c3Tipos = numeroTipos;
                                                        c3Tipo1 = tipo1;
                                                        c3Tipo2 = tipo2;
                                                        c3Tipo3 = tipo3;
                                                        c3Plazas1 = plazas1;
                                                        c3Plazas2 = plazas2;
                                                        c3Plazas3 = plazas3;
                                                        c3Precio1 = precio1;
                                                        c3Precio2 = precio2;
                                                        c3Precio3 = precio3;
                                                        System.out.println("Se ha creado la clase");
                                                    }
                                                }
                                            }
                                        }
                                    } else if (opClase.equals("5") || opClase.equals("6")) {
                                        System.out.print("Número de clase (1-3): ");
                                        int numClase = 0;
                                        String textoNumclase = s.nextLine();
                                        numClase = Integer.parseInt(textoNumclase);
                                        boolean existeYEsMia = (numClase == 1 && c1Existe && c1Creador == idActual)
                                                || (numClase == 2 && c2Existe && c2Creador == idActual)
                                                || (numClase == 3 && c3Existe && c3Creador == idActual);
                                        if (!existeYEsMia) {
                                            System.out.println("La clase no existe o no la has creado tú");
                                        } else if (opClase.equals("6")) {
                                            int inscritos = 0;
                                            if (numClase == 1) {
                                                inscritos = c1Inscritos;
                                            } else if (numClase == 2) {
                                                inscritos = c2Inscritos;
                                            } else {
                                                inscritos = c3Inscritos;
                                            }
                                            if (inscritos > 0) {
                                                System.out.println("No se puede eliminar (porque hay socios inscritos)");
                                            } else {
                                                if (numClase == 1) {
                                                    c1Existe = false;
                                                } else if (numClase == 2) {
                                                    c2Existe = false;
                                                } else {
                                                    c3Existe = false;
                                                }
                                                System.out.println("Clase eliminada");
                                            }
                                        } else {
                                            System.out.println("Deja vacío lo que quieras mantener");
                                            System.out.print("Nuevo nombre: ");
                                            String nuevoDato = s.nextLine();
                                            if (!nuevoDato.equals("")) {
                                                if (numClase == 1) {
                                                    c1Nombre = nuevoDato;
                                                } else if (numClase == 2) {
                                                    c2Nombre = nuevoDato;
                                                } else {
                                                    c3Nombre = nuevoDato;
                                                }
                                            }
                                            System.out.print("Nueva descripción: ");
                                            nuevoDato = s.nextLine();
                                            if (!nuevoDato.equals("")) {
                                                if (numClase == 1) {
                                                    c1Descripcion = nuevoDato;
                                                } else if (numClase == 2) {
                                                    c2Descripcion = nuevoDato;
                                                } else {
                                                    c3Descripcion = nuevoDato;
                                                }
                                            }
                                            System.out.print("Nueva categoría: ");
                                            nuevoDato = s.nextLine();
                                            if (!nuevoDato.equals("")) {
                                                if (numClase == 1) {
                                                    c1Categoria = nuevoDato;
                                                } else if (numClase == 2) {
                                                    c2Categoria = nuevoDato;
                                                } else {
                                                    c3Categoria = nuevoDato;
                                                }
                                            }
                                            System.out.print("Nueva fecha y hora: ");
                                            nuevoDato = s.nextLine();
                                            if (!nuevoDato.equals("")) {
                                                if (numClase == 1) {
                                                    c1Fecha = nuevoDato;
                                                } else if (numClase == 2) {
                                                    c2Fecha = nuevoDato;
                                                } else {
                                                    c3Fecha = nuevoDato;
                                                }
                                            }
                                            System.out.print("Nueva sala: ");
                                            nuevoDato = s.nextLine();
                                            if (!nuevoDato.equals("")) {
                                                if (numClase == 1) {
                                                    c1Sala = nuevoDato;
                                                } else if (numClase == 2) {
                                                    c2Sala = nuevoDato;
                                                } else {
                                                    c3Sala = nuevoDato;
                                                }
                                            }
                                            System.out.println("Se ha modificado la clase");
                                        }
                                    }
                                } else {
                                    // Listado general de clases (socios y administrador).
                                    System.out.println("Clases disponibles");
                                    if (c1Existe) {
                                        System.out.println("1. " + c1Nombre + " | " + c1Categoria + " | " + c1Fecha + " | Aforo " + c1Aforo + " | Inscritos " + c1Inscritos);
                                    }
                                    if (c2Existe) {
                                        System.out.println("2. " + c2Nombre + " | " + c2Categoria + " | " + c2Fecha + " | Aforo " + c2Aforo + " | Inscritos " + c2Inscritos);
                                    }
                                    if (c3Existe) {
                                        System.out.println("3. " + c3Nombre + " | " + c3Categoria + " | " + c3Fecha + " | Aforo " + c3Aforo + " | Inscritos " + c3Inscritos);
                                    }
                                    if (!c1Existe && !c2Existe && !c3Existe) {
                                        System.out.println("Todavía no hay clases");
                                    }

                                    if (esAdmin) {
                                        System.out.println("1. Modificar clase");
                                        System.out.println("2. Eliminar clase");
                                        System.out.println("0. Volver");
                                        System.out.print("Opción: ");
                                        String opAdminClase = s.nextLine();
                                        if (opAdminClase.equals("1") || opAdminClase.equals("2")) {
                                            System.out.print("Número de clase: ");
                                            int numAdmin = 0;
                                            String textoNumadmin = s.nextLine();
                                            numAdmin = Integer.parseInt(textoNumadmin);
                                            boolean existeAdmin = false;
                                            if (numAdmin == 1 && c1Existe) {
                                                existeAdmin = true;
                                            } else if (numAdmin == 2 && c2Existe) {
                                                existeAdmin = true;
                                            } else if (numAdmin == 3 && c3Existe) {
                                                existeAdmin = true;
                                            }

                                            if (!existeAdmin) {
                                                System.out.println("La clase no existe");
                                            } else if (opAdminClase.equals("2")) {
                                                int ins = 0;
                                                if (numAdmin == 1) {
                                                    ins = c1Inscritos;
                                                } else if (numAdmin == 2) {
                                                    ins = c2Inscritos;
                                                } else {
                                                    ins = c3Inscritos;
                                                }

                                                if (ins > 0) {
                                                    System.out.println("No se puede eliminar (porque hay socios inscritos)");
                                                } else {
                                                    if (numAdmin == 1) {
                                                        c1Existe = false;
                                                    } else if (numAdmin == 2) {
                                                        c2Existe = false;
                                                    } else {
                                                        c3Existe = false;
                                                    }
                                                    System.out.println("Clase eliminada");
                                                }
                                            } else {
                                                System.out.println("Para modificar, introduce los nuevos datos dejando vacío lo que no quieras cambiar");
                                                System.out.print("Nuevo nombre: ");
                                                String v = s.nextLine();
                                                if (!v.equals("")) {
                                                    if (numAdmin == 1) {
                                                        c1Nombre = v;
                                                    } else if (numAdmin == 2) {
                                                        c2Nombre = v;
                                                    } else {
                                                        c3Nombre = v;
                                                    }
                                                }
                                                System.out.print("Nueva descripción: ");
                                                v = s.nextLine();
                                                if (!v.equals("")) {
                                                    if (numAdmin == 1) {
                                                        c1Descripcion = v;
                                                    } else if (numAdmin == 2) {
                                                        c2Descripcion = v;
                                                    } else {
                                                        c3Descripcion = v;
                                                    }
                                                }
                                                System.out.print("Nueva categoría: ");
                                                v = s.nextLine();
                                                if (!v.equals("")) {
                                                    if (numAdmin == 1) {
                                                        c1Categoria = v;
                                                    } else if (numAdmin == 2) {
                                                        c2Categoria = v;
                                                    } else {
                                                        c3Categoria = v;
                                                    }
                                                }
                                                System.out.print("Nueva fecha y hora: ");
                                                v = s.nextLine();
                                                if (!v.equals("")) {
                                                    if (numAdmin == 1) {
                                                        c1Fecha = v;
                                                    } else if (numAdmin == 2) {
                                                        c2Fecha = v;
                                                    } else {
                                                        c3Fecha = v;
                                                    }
                                                }
                                                System.out.print("Nueva sala: ");
                                                v = s.nextLine();
                                                if (!v.equals("")) {
                                                    if (numAdmin == 1) {
                                                        c1Sala = v;
                                                    } else if (numAdmin == 2) {
                                                        c2Sala = v;
                                                    } else {
                                                        c3Sala = v;
                                                    }
                                                }
                                                System.out.println("Se ha modificado la clase");
                                            }
                                        }
                                    } else if (esSocio) {
                                        System.out.print("Número de clase para ver detalle o inscribirte (0 para volver): ");
                                        int numSocio = 0;
                                        String textoNumsocio = s.nextLine();
                                        numSocio = Integer.parseInt(textoNumsocio);
                                        boolean existeSocio = false;
                                        if (numSocio == 1 && c1Existe) {
                                            existeSocio = true;
                                        } else if (numSocio == 2 && c2Existe) {
                                            existeSocio = true;
                                        } else if (numSocio == 3 && c3Existe) {
                                            existeSocio = true;
                                        }

                                        if (existeSocio) {
                                            String nom = "";
                                            String desc = "";
                                            String cat = "";
                                            String fec = "";
                                            String sala = "";
                                            int aforo = 0;
                                            int ins = 0;
                                            int tipos = 0;

                                            if (numSocio == 1) {
                                                nom = c1Nombre;
                                                desc = c1Descripcion;
                                                cat = c1Categoria;
                                                fec = c1Fecha;
                                                sala = c1Sala;
                                                aforo = c1Aforo;
                                                ins = c1Inscritos;
                                                tipos = c1Tipos;
                                            } else {
                                                if (numSocio == 2) {
                                                    nom = c2Nombre;
                                                    desc = c2Descripcion;
                                                    cat = c2Categoria;
                                                    fec = c2Fecha;
                                                    sala = c2Sala;
                                                    aforo = c2Aforo;
                                                    ins = c2Inscritos;
                                                    tipos = c2Tipos;
                                                } else {
                                                    nom = c3Nombre;
                                                    desc = c3Descripcion;
                                                    cat = c3Categoria;
                                                    fec = c3Fecha;
                                                    sala = c3Sala;
                                                    aforo = c3Aforo;
                                                    ins = c3Inscritos;
                                                    tipos = c3Tipos;
                                                }
                                            }
                                            System.out.println("Nombre: " + nom + " | Descripción: " + desc + " | Categoría: " + cat);
                                            System.out.println("Fecha: " + fec + " | Sala: " + sala + " | Aforo: " + aforo + " | Inscritos: " + ins);
                                            int porcentaje = ins * 100 / aforo;
                                            System.out.print("Ocupación: [");
                                            for (int b = 0; b < porcentaje / 5; b++) {
                                                System.out.print("#");
                                            }
                                            for (int b = porcentaje / 5; b < 20; b++) {
                                                System.out.print("-");
                                            }
                                            System.out.println("] " + porcentaje + "%");

                                            if (numSocio == 1) {
                                                if (c1Tipos >= 1) {
                                                    System.out.println("Tipo 1: " + c1Tipo1 + " | plazas " + c1Plazas1 + " | ocupadas " + c1Ocupadas1 + " | precio " + c1Precio1);
                                                }
                                                if (c1Tipos >= 2) {
                                                    System.out.println("Tipo 2: " + c1Tipo2 + " | plazas " + c1Plazas2 + " | ocupadas " + c1Ocupadas2 + " | precio " + c1Precio2);
                                                }
                                                if (c1Tipos >= 3) {
                                                    System.out.println("Tipo 3: " + c1Tipo3 + " | plazas " + c1Plazas3 + " | ocupadas " + c1Ocupadas3 + " | precio " + c1Precio3);
                                                }
                                            } else {
                                                if (numSocio == 2) {
                                                    if (c2Tipos >= 1) {
                                                        System.out.println("Tipo 1: " + c2Tipo1 + " | plazas " + c2Plazas1 + " | ocupadas " + c2Ocupadas1 + " | precio " + c2Precio1);
                                                    }
                                                    if (c2Tipos >= 2) {
                                                        System.out.println("Tipo 2: " + c2Tipo2 + " | plazas " + c2Plazas2 + " | ocupadas " + c2Ocupadas2 + " | precio " + c2Precio2);
                                                    }
                                                    if (c2Tipos >= 3) {
                                                        System.out.println("Tipo 3: " + c2Tipo3 + " | plazas " + c2Plazas3 + " | ocupadas " + c2Ocupadas3 + " | precio " + c2Precio3);
                                                    }
                                                } else {
                                                    if (c3Tipos >= 1) {
                                                        System.out.println("Tipo 1: " + c3Tipo1 + " | plazas " + c3Plazas1 + " | ocupadas " + c3Ocupadas1 + " | precio " + c3Precio1);
                                                    }
                                                    if (c3Tipos >= 2) {
                                                        System.out.println("Tipo 2: " + c3Tipo2 + " | plazas " + c3Plazas2 + " | ocupadas " + c3Ocupadas2 + " | precio " + c3Precio2);
                                                    }
                                                    if (c3Tipos >= 3) {
                                                        System.out.println("Tipo 3: " + c3Tipo3 + " | plazas " + c3Plazas3 + " | ocupadas " + c3Ocupadas3 + " | precio " + c3Precio3);
                                                    }
                                                }
                                            }

                                            System.out.print("¿Quieres inscribirte? (s/n): ");
                                            if (s.nextLine().equalsIgnoreCase("s")) {
                                                int tipoElegido = 0;
                                                System.out.print("Tipo de plaza (1-3): ");
                                                String textoTipoelegido = s.nextLine();
                                                tipoElegido = Integer.parseInt(textoTipoelegido);
                                                int plazasDisponibles = 0, ocupadas = 0;
                                                double precio = 0;
                                                if (numSocio == 1) {
                                                    if (tipoElegido == 1) {
                                                        plazasDisponibles = c1Plazas1;
                                                        ocupadas = c1Ocupadas1;
                                                        precio = c1Precio1;
                                                    } else if (tipoElegido == 2) {
                                                        plazasDisponibles = c1Plazas2;
                                                        ocupadas = c1Ocupadas2;
                                                        precio = c1Precio2;
                                                    } else if (tipoElegido == 3) {
                                                        plazasDisponibles = c1Plazas3;
                                                        ocupadas = c1Ocupadas3;
                                                        precio = c1Precio3;
                                                    }
                                                } else if (numSocio == 2) {
                                                    if (tipoElegido == 1) {
                                                        plazasDisponibles = c2Plazas1;
                                                        ocupadas = c2Ocupadas1;
                                                        precio = c2Precio1;
                                                    } else if (tipoElegido == 2) {
                                                        plazasDisponibles = c2Plazas2;
                                                        ocupadas = c2Ocupadas2;
                                                        precio = c2Precio2;
                                                    } else if (tipoElegido == 3) {
                                                        plazasDisponibles = c2Plazas3;
                                                        ocupadas = c2Ocupadas3;
                                                        precio = c2Precio3;
                                                    }
                                                } else {
                                                    if (tipoElegido == 1) {
                                                        plazasDisponibles = c3Plazas1;
                                                        ocupadas = c3Ocupadas1;
                                                        precio = c3Precio1;
                                                    } else if (tipoElegido == 2) {
                                                        plazasDisponibles = c3Plazas2;
                                                        ocupadas = c3Ocupadas2;
                                                        precio = c3Precio2;
                                                    } else if (tipoElegido == 3) {
                                                        plazasDisponibles = c3Plazas3;
                                                        ocupadas = c3Ocupadas3;
                                                        precio = c3Precio3;
                                                    }
                                                }

                                                int yaInscrito = 0;
                                                if (numSocio == 1) {
                                                    if (idActual == 3) {
                                                        yaInscrito = c1Socio3;
                                                    } else {
                                                        yaInscrito = c1Socio4;
                                                    }
                                                } else if (numSocio == 2) {
                                                    if (idActual == 3) {
                                                        yaInscrito = c2Socio3;
                                                    } else {
                                                        yaInscrito = c2Socio4;
                                                    }
                                                } else {
                                                    if (idActual == 3) {
                                                        yaInscrito = c3Socio3;
                                                    } else {
                                                        yaInscrito = c3Socio4;
                                                    }
                                                }

                                                if (yaInscrito != 0) {
                                                    System.out.println("Ya estás inscrito en esta clase");
                                                } else if (tipoElegido < 1 || tipoElegido > tipos) {
                                                    System.out.println("Este tipo no vale");
                                                } else if (ocupadas >= plazasDisponibles) {
                                                    System.out.println("Ese tipo no esta completo");
                                                } else if (ins >= aforo) {
                                                    System.out.println("La clase está completa");
                                                } else if (actSaldo < precio) {
                                                    System.out.println("No tienes saldo suficiente");
                                                } else {
                                                    actSaldo = actSaldo - precio;
                                                    u1Saldo = u1Saldo + precio * 0.10;
                                                    u2Saldo = u2Saldo + precio * 0.90;
                                                    if (numSocio == 1) {
                                                        if (tipoElegido == 1) {
                                                            c1Ocupadas1++;
                                                        } else if (tipoElegido == 2) {
                                                            c1Ocupadas2++;
                                                        } else {
                                                            c1Ocupadas3++;
                                                        }
                                                        c1Inscritos++;
                                                        if (idActual == 3) {
                                                            c1Socio3 = tipoElegido;
                                                            c1Pago3 = precio;
                                                        } else {
                                                            c1Socio4 = tipoElegido;
                                                            c1Pago4 = precio;
                                                        }
                                                    } else if (numSocio == 2) {
                                                        if (tipoElegido == 1) {
                                                            c2Ocupadas1++;
                                                        } else if (tipoElegido == 2) {
                                                            c2Ocupadas2++;
                                                        } else {
                                                            c2Ocupadas3++;
                                                        }
                                                        c2Inscritos++;
                                                        if (idActual == 3) {
                                                            c2Socio3 = tipoElegido;
                                                            c2Pago3 = precio;
                                                        } else {
                                                            c2Socio4 = tipoElegido;
                                                            c2Pago4 = precio;
                                                        }
                                                    } else {
                                                        if (tipoElegido == 1) {
                                                            c3Ocupadas1++;
                                                        } else if (tipoElegido == 2) {
                                                            c3Ocupadas2++;
                                                        } else {
                                                            c3Ocupadas3++;
                                                        }
                                                        c3Inscritos++;
                                                        if (idActual == 3) {
                                                            c3Socio3 = tipoElegido;
                                                            c3Pago3 = precio;
                                                        } else {
                                                            c3Socio4 = tipoElegido;
                                                            c3Pago4 = precio;
                                                        }
                                                    }
                                                    System.out.println("Se ha hecho la inscripción, se han cobrado " + precio + " euros");
                                                }
                                            }
                                        } else if (numSocio != 0) {
                                            System.out.println("No existe esa clase");
                                        }
                                    }
                                }
                            }
                        }

                        // ---------- FIN DE SESIÓN: se guardan los datos del usuario ----------
                        if (idActual == 1) {
                            u1Nombre = actNombre;
                            u1Cont = actCont;
                            u1Saldo = actSaldo;
                        } else{
                            if (idActual == 2) {
                                u2Nombre = actNombre;
                                u2Cont = actCont;
                                u2Saldo = actSaldo;
                            } else{
                                if (idActual == 3) {
                                    u3Nombre = actNombre;
                                    u3Cont = actCont;
                                    u3Saldo = actSaldo;
                                    u3Amigos = actAmigos;
                                } else {
                                    u4Nombre = actNombre;
                                    u4Cont = actCont;
                                    u4Saldo = actSaldo;
                                    u4Amigos = actAmigos;
                                }
                            }
                        }
                        idActual = 0;

                    } else {
                        // Contraseña incorrecta: se cuenta un fallo más. A los 3 fallos seguidos se bloquea
                        // al entrenador o al socio hasta que el administrador lo desbloquee (el admin no se bloquea).
                        if (idLogin == 1) {
                            System.out.println("Usuario o contraseña incorrectos");
                        } else {
                            int fallos = 0;
                            if (idLogin == 2) {
                                fallos = u2Fallos;
                            } else{
                                if (idLogin == 3) {
                                    fallos = u3Fallos;
                                } else {
                                    fallos = u4Fallos;
                                }
                            }
                            fallos++;

                            boolean ahoraBloqueado = false;
                            if (fallos >= 3) {
                                ahoraBloqueado = true;
                            }

                            if (idLogin == 2) {
                                u2Fallos = fallos; u2Bloq = ahoraBloqueado;
                            } else{
                                if (idLogin == 3) {
                                    u3Fallos = fallos; u3Bloq = ahoraBloqueado;
                                } else {
                                    u4Fallos = fallos; u4Bloq = ahoraBloqueado;
                                }
                            }

                            if (ahoraBloqueado) {
                                System.out.println("Has fallado 3 veces seguidas, tu cuenta ha sido bloqueada hasta que el administrador la desbloquee");
                            } else {
                                System.out.println("Usuario o contraseña incorrectos, tienes esta cantidad de intentos: " + (3 - fallos));
                            }
                        }
                    }
                }

            } else {
                System.out.println("No existe esta opción");
            }
        }
    }
}