package ejemplos;

import java.util.Scanner;

// Como puedes ver, use la IA para describir el codigo, la usa para corregor cosas que no conseguia que funcionara, cambia lo que quieras que pienses que sea raro o demasiado maquina

/**
 * FernanGym - Tema 2 -> PARTE DEL COMPAÑERO A (usuarios, acceso y menús).
 *
 *  - Esta parte (hecha): usuarios, login con bloqueo, los 3 menús, panel de control del
 *    administrador, configuración y cerrar sesión.
 *  - Parte pendiente (marcada con "TODO-B"): variables de las clases,
 *    cartera digital, "Invita a un amigo" y todo el bloque de clases (listado, detalle,
 *    crear, modificar, eliminar, inscripción y cancelación).
 *
 *
 * IDENTIFICADORES DE USUARIO (idActual): 1 = administrador, 2 = entrenador, 3 y 4 = socios.
 *
 * VARIABLES COMPARTIDAS (las que la parte B puede usar sin crear nada nuevo):
 *  - idActual ........ id del usuario con la sesión iniciada.
 *  - esAdmin, esEntrenador, esSocio ... perfil del usuario actual.
 *  - actNombre, actCont, actSaldo, actAmigos ... copia de trabajo del usuario actual
 *    (se vuelca a u1..u4 al cerrar sesión).
 *  - u1Saldo, u2Saldo, u3Saldo, u4Saldo ... saldos de cada usuario. Cuando un socio se inscribe,
 *    el 10 % va a u1Saldo (admin) y el 90 % a u2Saldo (entrenador). OJO: el saldo del usuario
 *    que tiene la sesión iniciada está en actSaldo, no en u?Saldo.
 *  - accion .......... lo que ha elegido el usuario en el menú: "MIS_CLASES", "CLASES", "CARTERA"
 *    y "AMIGOS" son las que debe gestionar la parte B.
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

        // ===================== TODO-B: DATOS DE LAS CLASES =====================
        // TODO-B: declarar aquí las variables de las 3 clases (c1..., c2..., c3...) y las
        //         variables de trabajo (k...): existe, nombre, descripción, categoría,
        //         fecha y hora, sala, aforo, inscritos, entrenador creador, número de tipos
        //         de plaza (1-3) y, por cada tipo, descripción, plazas, precio y ocupadas.
        //         Además, para cada clase, qué tipo de plaza tiene cada socio (0 = no inscrito).
        // TODO-B: resolver cómo guardar y comparar fechas (aquí solo se usa java.util.Scanner).

        // ===================== PROGRAMA PRINCIPAL =====================
        // Bucle principal: pantalla de inicio (iniciar sesión / salir). Se repite hasta que se elige salir.
        boolean salirApp = false;
        while (!salirApp) {
            System.out.println("\n========== FERNANGYM ==========");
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
                    System.out.println("Usuario o contraseña incorrectos.");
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
                        System.out.println("Tu cuenta está bloqueada. Contacta con el administrador para que la desbloquee.");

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
                                        accion = "MIS_CLASES";
                                        break;
                                    case "2":
                                        accion = "CLASES";
                                        break;
                                    case "3":
                                        accion = "CARTERA";
                                        break;
                                    case "4":
                                        accion = "AMIGOS";
                                        break;
                                    case "5":
                                        accion = "CONFIG";
                                        break;
                                    case "6":
                                        accion = "SALIR";
                                        break;
                                }
                            } else{
                                if (esEntrenador) {
                                    switch (opMenu) {
                                        case "1":
                                            accion = "MIS_CLASES";
                                            break;
                                        case "2":
                                            accion = "CARTERA";
                                            break;
                                        case "3":
                                            accion = "CONFIG";
                                            break;
                                        case "4":
                                            accion = "SALIR";
                                            break;
                                    }
                                } else {
                                    switch (opMenu) {
                                        case "1":
                                            accion = "PANEL";
                                            break;
                                        case "2":
                                            accion = "CLASES";
                                            break;
                                        case "3":
                                            accion = "CARTERA";
                                            break;
                                        case "4":
                                            accion = "CONFIG";
                                            break;
                                        case "5":
                                            accion = "SALIR";
                                            break;
                                    }
                                }
                            }

                            if (accion.equals("")) {
                                System.out.println("Opción no válida.");

                            } else if (accion.equals("SALIR")) {
                                // Cerrar sesión: se sale del bucle del menú y se vuelve al login.
                                cerrarSesion = true;

                            } else if (accion.equals("PANEL")) {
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
                                                System.out.println("Usuario bloqueado.");
                                            } else {
                                                System.out.println("Usuario desbloqueado.");
                                            }
                                        } else {
                                            System.out.println("ID de usuario no válido.");
                                        }
                                    } else {
                                        System.out.println("Opción no válida.");
                                    }
                                }

                            } else if (accion.equals("CARTERA")) {
                                // TODO-B: CARTERA DIGITAL (la comparten los 3 perfiles).
                                // Debe mostrar el saldo (actSaldo) y permitir añadir o retirar saldo
                                // pidiendo la cantidad por consola, validando que sea un número
                                // positivo y que no se retire más de lo que hay.
                                System.out.println("Cartera digital");

                            } else if (accion.equals("AMIGOS")) {
                                // TODO-B: INVITA A UN AMIGO (solo socios).
                                // Debe mostrar la cadena de amigos referidos (actAmigos) y permitir añadir
                                // correos electrónicos, concatenándolos a esa cadena (por ejemplo separados
                                // por coma). Conviene validar que el correo tenga un formato correcto y que
                                // no esté repetido. Al cerrar sesión, actAmigos ya se vuelca a u3Amigos / u4Amigos.
                                System.out.println("Invita a un amigo");

                            } else if (accion.equals("CONFIG")) {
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
                                                System.out.println("La contraseña actual no es correcta.");
                                            } else {
                                                System.out.print("Nueva contraseña (mínimo 4 caracteres): ");
                                                String contNueva = s.nextLine();
                                                if (contNueva.length() < 4) {
                                                    System.out.println("La contraseña debe tener al menos 4 caracteres.");
                                                } else{
                                                    if (contNueva.equals(actCont)) {
                                                        System.out.println("La nueva contraseña no puede ser igual a la actual.");
                                                    } else {
                                                        System.out.print("Repite la nueva contraseña: ");
                                                        if (s.nextLine().equals(contNueva)) {
                                                            actCont = contNueva;
                                                            System.out.println("Contraseña cambiada correctamente.");
                                                        } else {
                                                            System.out.println("Las contraseñas no coinciden.");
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
                                                System.out.println("El nombre de usuario no puede estar vacío.");
                                            } else{
                                                if (nombreNuevo.equals("0")) {
                                                    System.out.println("Ese nombre de usuario no está permitido.");
                                                } else{
                                                    if (nombreOcupado) {
                                                        System.out.println("Ese nombre de usuario ya está en uso.");
                                                    } else {
                                                        actNombre = nombreNuevo;
                                                        System.out.println("Nombre de usuario cambiado correctamente.");
                                                    }
                                                }
                                            }
                                        } else {
                                            System.out.println("Opción no válida.");
                                        }
                                    }
                                }

                            } else {
                                // TODO-B: BLOQUE DE CLASES. Se entra aquí cuando accion es "MIS_CLASES" o "CLASES":
                                //  - Socio "Mis clases": listado de sus clases (nombre, categoría, fecha) y detalle
                                //    con cancelación de inscripción (devolución del importe si faltan >= 2 horas).
                                //  - Socio "Clases": listado de todas (nombre, categoría, fecha, aforo, inscritos)
                                //    y detalle con inscripción eligiendo tipo de plaza.
                                //  - Entrenador "Mis clases": solo las suyas; crear (máx. 3 clases en total),
                                //    modificar y eliminar. Solo puede tocar las que ha creado él (idActual).
                                //  - Administrador "Clases": todas; modificar y eliminar cualquiera.
                                //  - Vista detallada: todos los datos, tipos de plaza y gráfico de barras
                                //    de ocupación (0-100 %).
                                //  - Inscripción: descontar el precio a actSaldo, 10 % a u1Saldo y 90 % a u2Saldo.
                                //    No permitirla sin saldo, con clase o tipo completos, si ya está inscrito
                                //    o si la clase ya ha pasado.
                                System.out.println("Gestión de clases: pendiente de implementar (compañero B).");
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
                            System.out.println("Usuario o contraseña incorrectos.");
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
                                System.out.println("Has fallado 3 veces seguidas. Tu cuenta ha sido bloqueada hasta que el administrador la desbloquee.");
                            } else {
                                System.out.println("Usuario o contraseña incorrectos. Intentos restantes: " + (3 - fallos));
                            }
                        }
                    }
                }

            } else {
                System.out.println("Opción no válida.");
            }
        }
    }
}
