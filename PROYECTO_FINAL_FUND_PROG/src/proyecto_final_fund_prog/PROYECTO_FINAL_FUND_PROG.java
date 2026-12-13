/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_final_fund_prog;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author Mauricio
 */
public class PROYECTO_FINAL_FUND_PROG {
    /**
     * @param args the command line arguments
     */
    static final int CONTRASEÑA = 76;
    static int intentos = 0;
    static boolean acceso = false;
    
    static double costo1 = 25, costo2 = 30, acum_total = 0, total_sesiones = 0, total_productos = 0;
    static String[] clientes = new String[50];
    static String[] fecha_pago = new String[50];
    
    static String[][] equipos = new String[4][11];

    static String[] productos_G = {"Botella de agua", "Gomitas", "Papas doritos"};
    static String[] productos_cafe = {"Cafe americano", "Moka", "Cafe sin azucar"};
    static int[] stock_G = {10, 20, 15};
    static double[] precios_G = new double[productos_G.length];
    static double[] precios_cafe = new double[productos_cafe.length];
    
    static FileWriter archivo;
    static PrintWriter escribir;
         
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner capture = new Scanner(System.in);
        String[] menu_ops = {"1. Costo de sesiones", "2. Inventario", "3. Clientes", "4. ADMIND" , "5. Historial", "6. Salir "};
        String[] costo_ops = {"1. Costo de sesiones", "2. Informacion de precios", "3. Modificar costo de sesiones", "4. Regresar al menu"};
        String[] inventario_ops = {"1. Productos registrados", "2. Informacion de precios", "3. Modificar productos", "4. Modificar cafe", "5. Comprar productos", "6. Salir al menu"};       
        String[] clientes_ops = {"1. Equipos disponibles", "2. Asignar equipos", "3. Salir"};
        String[] admind_ops = {"1. Resumen de ganancias", "2. Crear archivo de registro", "3. Salir"};
        
        precios_G = new double [] {20.0, 12.0, 20.0};
        precios_cafe = new double [] {75.0, 52.0, 50.0};
        
        int opcion, opcion2;
        boolean salir = true;
        boolean regresar;
        
        equipos[0][0] =  "              ";
         
        equipos[1][0] =  "Zona General  "; 
        equipos[2][0] =  "Zona General 2";
        equipos[3][0] =  "Zona de juego ";
        equipos[0][1] =  "Equipo 1      ";
        equipos[0][2] =  "Equipo 2      ";
        equipos[0][3] =  "Equipo 3      ";
        equipos[0][4] =  "Equipo 4      ";
        equipos[0][5] =  "Equipo 5      ";
        equipos[0][6] =  "Equipo 6      ";
        equipos[0][7] =  "Equipo 7      ";
        equipos[0][8] =  "Equipo 8      ";
        equipos[0][9] =  "Equipo 9      ";
        equipos[0][10] =  "Equipo 10     ";
        
        for (int i = 1; i < equipos.length; i++) {
            for (int j = 1; j < equipos[i].length; j++) {
                equipos[i][j] = "LIBRE         ";
            }
        }
        
        while(salir){
         opcion = mostrarMenus("MENU", capture, menu_ops);
         
         switch(opcion){
            case 1: 
                regresar = true;
                
                while(regresar){
                opcion2 = mostrarMenus("COSTOS DE SESIONES", capture, costo_ops);
                
                regresar  = costosSeseiones(opcion2, capture);
                }
            break;

            case 2:
                regresar = true;
                
                while(regresar){
                opcion2 = mostrarMenus("INVENTARIO", capture, inventario_ops);
                
                regresar  = inventario(opcion2, capture);
                }
            break;
            
            case 3:
                regresar = true;
                
                while(regresar){
                opcion2 =mostrarMenus("CLIENTES", capture, clientes_ops);
                
                regresar  = clientes(opcion2, capture);
                }
            break;
            
            case 4:
                regresar = false;
                int contraseña;
        
                while(intentos < 3 && acceso == false){
                    System.out.println("INGRESE CLAVE: ");
                    contraseña = capture.nextInt();
                    System.out.println();
                            
                     if(contraseña == CONTRASEÑA){
                        System.out.println("***ACCESO CONCEDIDO***");
                        System.out.println();
                        intentos = 0;
                        acceso = true;
                            
                    }else{
                    intentos += 1;
                    System.out.println("***CLAVE INCORRECTA***");
                    System.out.println();
                    }
                }
                if(acceso == false){
                    System.out.println("|||||||SE HA BLOQUEADO EL ACCESO||||||||");
                    System.out.println();
                    System.out.println();
                }
                    
                regresar = acceso;
                
                while(regresar){
                opcion2 = mostrarMenus("ADMIND", capture, admind_ops);
                
                regresar  = admin(opcion2, capture);
                }
                
            break;
            
            case 5:
                System.out.println();
                System.out.println("    ----------HISTORIAL----------");
                imprimirClientes();;
            break;

            case 6:
                salir = false;
            break;
            
            default:
                System.out.println("**OPCION INVALIDA**");
         }
        }
    }
    public static int mostrarMenus(String titulo, Scanner capture, String[] ops){
        
        System.out.println();
            System.out.println("=====================================================");
            System.out.println("                " + titulo + " - CIBERCAFe");
            System.out.println("=====================================================");
            
            for (int i = 0; i < ops.length; i++) {
                System.out.println("    " + ops[i]);
            }
            
            int cpcion = capture.nextInt();
            return cpcion; 
    }
    
    public static boolean costosSeseiones(int opcion2, Scanner capture){
        boolean regresar = true;
        
        switch(opcion2){
            case 1:
                int horario;
                double horas, total;
                
                System.out.println();
                System.out.println("    ----------COSTO DE SESIONES----------");
                System.out.print("Ingrese horas: ");
                     horas = capture.nextDouble();
            
                System.out.println("Ingrese horario: ");
                    System.out.println("  * 6:00 - 20:00 hrs ($" + costo1 + ") --> 1");
                    System.out.println("  * 20:00 - 6:00 hrs ($" + costo2 + ") --> 2");
                        horario = capture.nextInt();
                        capture.nextLine();
                                        
                    if(horario == 1){
                        total = horas * costo1;
                        acum_total += total;
                        total_sesiones += total;
                                            
                        System.out.println("Precio por sesion: $" + total);
                        System.out.println();
                                            
                        System.out.println("Ingrese nombre del cliente: ");
                             for (int i = 0; i < clientes.length; i++) {
                                if(clientes[i] == null){
                                    clientes[i] = capture.nextLine();
                                                        
                                    LocalDateTime fecha = LocalDateTime.now();
                                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                                    String fecha_final = fecha.format(formato);
                                                        
                                    fecha_pago[i] = fecha_final;
                                                        
                                     break;
                                }
                            }
                                                
                    }else if(horario == 2){
                        total = horas * costo2;
                        acum_total += total;
                        total_sesiones += total;

                        System.out.println("Precio por sesion: $" + total);
                            System.out.println();
                                            
                        System.out.println("Ingrese nombre del cliente: ");
                            for (int i = 0; i < clientes.length; i++) {
                                if(clientes[i] == null){
                                    clientes[i] = capture.nextLine();
                                                        
                                    LocalDateTime fecha = LocalDateTime.now();
                                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                                    String fecha_final = fecha.format(formato);
                                                        
                                    fecha_pago[i] = fecha_final;
                                                                
                                    break;
                                }
                            }
                                        
                        }else{
                            System.out.println("****OPCION INVALIDA****");
                            System.out.println();
                                            
                        }
                        System.out.println("TOTAL ACUMULADO: " + acum_total); 
            break;
            
            case 2:
                System.out.println();
                System.out.println("    ----------INFORMACION DE PRECIOS----------");
                    System.out.println("Costos por sesion: ");
                        System.out.println("    6:00 - 20:00 hrs - $" + costo1);
                        System.out.println("    20:00 - 6:00 hrs - $" + costo2);
                        System.out.println();
            break;
            
            case 3:
                System.out.println();
                    System.out.println("    ----------MODIFICAR COSTOTOS POR SESION----------");
                        System.out.print("Ingrese nuevo precio (6:00 - 20:00 hrs):");
                            costo1 = capture.nextDouble();
                        System.out.print("Ingrese nuevo precio (20:00 - 6:00 hrs):");
                            costo2 = capture.nextDouble();
                        System.out.println();
            break;
            
            case 4:
                regresar = false;
            break;
            
            default:
                System.out.println("++OPCION INVALIDA**");
            
        }
        return regresar;
    }
    
    public static boolean inventario(int opcion2, Scanner capture){
        boolean regresar = true;
        
        switch(opcion2){
            case 1:
                System.out.println();
                    System.out.println("    ----------PRODUCTOS Y CAFE REGISTRADOS----------");    
                        System.out.println("PRODUCTOS GENERALES: ");
                            for(int i = 0; i < productos_G.length; i++){
                                System.out.println("    " + productos_G[i] + " ------> En stock: " + stock_G[i]); 
                            }
                                    
                            System.out.println();
                                    
                        System.out.println("CAFES REGISTRADOS: ");
                            for(int i = 0; i < productos_cafe.length; i++){
                                System.out.println("    " + productos_cafe[i]);
                            }
                                    
                        System.out.println();
            break;
            
            case 2:
                System.out.println();
                    System.out.println("    ----------PRECIOS REGISTRADOS----------");
                        System.out.println("PRECIOS GENERALES: ");
                            for(int i = 0; i < productos_G.length; i++){
                                System.out.println(productos_G[i] + " $" + precios_G[i]); 
                            }
                                    
                            System.out.println();
                                    
                        System.out.println("PRECIOS DE CAFE: ");
                            for(int i = 0; i < productos_cafe.length; i++){
                                System.out.println(productos_cafe[i]+ " $" + precios_cafe[i]);
                            }
                                    
                        System.out.println();
            break;
            
            case 3:
                System.out.println();
                    System.out.println("    ----------MODIFICAR PRODUCTOS----------");
                        System.out.println("1. Modificar producto");
                        System.out.println("2. Modificar stock");
                                            
                int elec_producto = capture.nextInt(), stock_nuevo;   
                    capture.nextLine();
                    
                    if(elec_producto == 1){    
                        modificarProducto(capture, productos_G, precios_G, "PRODUCTOS");
                                            
                    }else if(elec_producto == 2){
                        boolean encontrar = false;
                        System.out.println("Ingrese el nombre del producto a modificar:");
                            String nombre_p = capture.nextLine(); 
                        
                        for (int i = 0; i < productos_G.length; i++) {
                            if(nombre_p.equalsIgnoreCase(productos_G[i])){
                                System.out.println("Ingrese nuevo stock:"); 
                                stock_nuevo = capture.nextInt();
                                capture.nextLine();
                                
                                if(stock_nuevo >= 0){
                                    stock_G[i] = stock_nuevo;
                                    
                                    System.out.println("****PRODUCTO MODIFICADO****");
                                    System.out.println();
                                }else{
                                    System.out.println("**STOCK INVALIDO**");
                                    System.out.println();
                                
                                }
                                
                                encontrar = true;
                            }
                        }
                        if(encontrar == false){
                            System.out.println("****PRODUCTO NO ENCONTRADO****");
                        }
                    }else{
                        System.out.println("**OPCION INVALIDA**");
                    }
            break;
            
            case 4:
                modificarProducto(capture, productos_cafe, precios_cafe, "CAFE");
            break;
            
            case 5:
                System.out.println();
                    System.out.println("    ----------COMPRA DE PRODUCTOS----------");
                        boolean fin = true;
                        double total_compra = 0, subtotal_compra, cambio, pago;
                        int resp, cantidad;
                do{
                    boolean encontrar = false;
                    System.out.println("Ingrese tipo de producto:");
                    System.out.println("    1. Producto general");
                    System.out.println("    2. Cafe");
                    System.out.println("    3. TERMINAR COMPRA");
                    resp = capture.nextInt();
                    capture.nextLine();
                    
                        if(resp == 1){
                            System.out.println("Ingrese el nombre del producto a comprar:");
                                String nombre_p = capture.nextLine(); 
                            System.out.println("Ingrese cantidad: ");
                                cantidad = capture.nextInt();
                                capture.nextLine();
                            
                            for (int i = 0; i < productos_G.length; i++) {
                                if(nombre_p.equalsIgnoreCase(productos_G[i])){
                                    if(cantidad <= stock_G[i] && cantidad > 0){
                                        subtotal_compra = precios_G[i] * cantidad;
                                        total_compra += subtotal_compra;

                                        stock_G[i] -= cantidad;
                                        System.out.println("DISPONIBILIDAD ACTUAL: " + stock_G[i]);
                                    }else{
                                        System.out.println("***EL PRODUCTO ELEGIDO ES INSUFICIENTE EN STOCK. DISPONIBILIDAD:  " + stock_G[i]);
                                    }
                                    encontrar = true;
                                }
                            }
                            if(encontrar == false){
                                System.out.println("****PRODUCTO NO ENCONTRADO****");
                            }
                            System.out.println();
                            
                        }else if(resp == 2){
                            System.out.println("Ingrese el nombre del cafe a comprar:");
                                String nombre_p = capture.nextLine(); 
                            System.out.println("Ingrese cantidad: ");
                                cantidad = capture.nextInt();  
                                capture.nextLine();
                                
                            for (int i = 0; i < productos_cafe.length; i++) {
                                if(nombre_p.equalsIgnoreCase(productos_cafe[i])){
                                    if(cantidad > 0){
                                        subtotal_compra = precios_cafe[i] * cantidad;
                                        total_compra += subtotal_compra;
                                        
                                    }else{
                                        System.out.println("**DATOS INGRESADOS INCORRECTOS**");
                                    } 
                                    encontrar = true;
                                }
                            }
                            if(encontrar == false){
                                System.out.println("****PRODUCTO NO ENCONTRADO****");
                            }
                            System.out.println();
                            
                        }else if(resp == 3){
                            System.out.println("Ingrese nombre del cliente: ");
                            for (int i = 0; i < clientes.length; i++) {
                                if(clientes[i] == null){
                                    clientes[i] = capture.nextLine();
                                                                    
                                    LocalDateTime fecha = LocalDateTime.now();
                                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                                    String fecha_final = fecha.format(formato);
                                                        
                                    fecha_pago[i] = fecha_final;
                                                                    
                                    break;
                                }
                            }
                            fin = false;
                        }else{
                            System.out.println("**OPCION INVALIDA**");
                            System.out.println();
                        
                        }
                        
                }while(fin);   
                System.out.println();
                    System.out.println("El total de la compra es de: $" + total_compra);
                        System.out.println();
                                            
                    System.out.println("Cantidad a pagar: ");
                        pago = capture.nextDouble();
                                                    
                    while(pago < total_compra){
                        System.out.println("**INSUFICIENTE**");
                        System.out.println();
                        System.out.println("Cantidad a pagar: ");
                            pago = capture.nextDouble();
                                                    
                    }
                    System.out.println();
                    cambio = pago - total_compra;
                                            
                    System.out.println("RESUMEN DE COMPRA");
                        System.out.println("    Total de compra = $" + total_compra);
                        System.out.println("    Pago = $" + pago);
                        System.out.println("    Cambio = $" + cambio);
                        System.out.println();
                                            
                        acum_total += total_compra;
                        total_productos += total_compra;
                        System.out.println("TOTAL ACUMULADO: " + acum_total);
                        System.out.println();
            break;
            
            case 6:
                regresar = false;
            break;
            
            default:
                System.out.println("**OPCION INVALIDA**");
        }
        
        return regresar;
    }
    public static void modificarProducto(Scanner capture, String[]nombre, double[]precios, String titulo){
        System.out.println();
            System.out.println("    ----------MODIFICAR " + titulo +"----------");
                System.out.println("INGRESE SELECCION:");
                    System.out.println("1. Modificar nombre");
                    System.out.println("2. Precios");
                
                    int selec = capture.nextInt();
                    capture.nextLine();
                    
                    boolean encontrar = false;

                if(selec == 1){
                    System.out.println("Ingrese el nombre del producto a modificar:");
                        String nombre_p = capture.nextLine(); 
                        
                    for (int i = 0; i < nombre.length; i++) {
                        if(nombre_p.equalsIgnoreCase(nombre[i])){
                            System.out.println("Ingrese nuevo nombre:"); 
                            nombre[i] = capture.nextLine();
                            System.out.println("****PRODUCTO MODIFICADO****");
                            System.out.println();
                            encontrar = true;
                        }
                    }
                    if(encontrar == false){
                        System.out.println("****PRODUCTO NO ENCONTRADO****");
                    }
                }else if(selec == 2){
                    System.out.println("Ingrese el nombre del producto a modificar:");
                        String nombre_p = capture.nextLine(); 
                        
                    for (int i = 0; i < nombre.length; i++) {
                        if(nombre_p.equalsIgnoreCase(nombre[i])){
                            System.out.println("Ingrese nuevo precio:"); 
                            precios[i] = capture.nextDouble();
                            System.out.println("****PRODUCTO MODIFICADO****");
                            System.out.println();
                            encontrar = true;
                        }
                    }
                    if(encontrar == false){
                        System.out.println("****PRODUCTO NO ENCONTRADO****");
                    }
                }else{
                    System.out.println("**OPCION INVALIDA**");
                
                }    
    }
    
    public static boolean clientes(int opcion2, Scanner capture){
    
        boolean regresar = true;
            switch(opcion2){
                case 1:
                    imprimirEquipos();
                break;
                
                case 2:
                    asignacionEquipos(equipos, capture);
                break;
                
                case 3:
                    regresar = false;
                break;
                
                default:
                    System.out.println("**OPCION INVALIDA**");
            }
        return regresar;
    }
    public static void imprimirEquipos(){
        System.out.println();
        for (int i = 0; i < equipos.length; i++) {
            for (int j = 0; j < equipos[i].length; j++) {
                System.out.print("[" + equipos[i][j] + "]");
            }
            System.out.println();
        }
    }
    
    public static void asignacionEquipos(String[][] equipos, Scanner capture){
        
        boolean regresar = true;
        while(regresar){
            System.out.println("=====================================================");
            System.out.println("           ASIGNAR EQUIPOS - CIBERCAFe");
            System.out.println("=====================================================");
                System.out.println("1. Asignar equipos");
                System.out.println("2. Modificar estado de equipos");
                System.out.println("3. Reiniciar estado de equipos");
                System.out.println("4. Salir");
                int op = capture.nextInt();

            if(op == 1){
                imprimirEquipos();
         
            System.out.println("Ingrese zona deseada:");
                System.out.println("    1 --> Zona General");
                System.out.println("    2 --> Zona General 2");
                System.out.println("    3 --> Zona de juego");
                int zona = capture.nextInt();
            
            System.out.println("Ingrese equipo a utilizar (1 - 10):");
                int equipo = capture.nextInt();
            
            if(equipo > 10 || equipo <= 0 || (zona != 1 && zona != 2 && zona != 3)){
                System.out.println("***Opcion Invalida***");
                regresar = true;
                
            }else{    
             if(equipos[zona][equipo].equals("LIBRE         ")){
                System.out.println("Equipo libre, asignara OCUPADO como nuevo estado");
                
                equipos[zona][equipo] = "OCUPADO       ";
        
             }else{
                System.out.println("Equipo ocupado, asignar otro equipo:");
                    System.out.println("    1. Si");
                    System.out.println("    2. No");
                    int opcion = capture.nextInt();
                    
                    if(opcion == 2){
                        regresar = false;
                    
                    }else if(opcion == 1){
                    regresar = true;
                    
                    }
                    else{
                    System.out.println("***Opcion Invalida***");
                    regresar = true;
                    }
             }  
            } 
            
           }else if(op == 2){
                System.out.println("Ingrese zona del equipo a modificar:");
                    System.out.println("    1 --> Zona General");
                    System.out.println("    2 --> Zona General 2");
                    System.out.println("    3 --> Zona de juego");
                    int zona = capture.nextInt();
                    
                    System.out.println("Ingrese equipo a modficar (1 - 10):");
                    int equipo = capture.nextInt();
                    
                    if(equipo > 10 || equipo <= 0 || (zona != 1 && zona != 2 && zona != 3)){
                        System.out.println("***Opcion Invalida***");
                        regresar = true;
                    }else{
                        if(equipos[zona][equipo].equals("LIBRE         ")){
                            equipos[zona][equipo] = "OCUPADO       ";
                            System.out.println("Equipo " + equipo + " marcado como OCUPADO");
                        }else{
                            equipos[zona][equipo] = "LIBRE         ";
                            System.out.println("Equipo " + equipo + " marcado como LIBRE");                        
                        }
                    }
           }else if(op == 3){
                System.out.println("<<<<SE REINICIARAN TODOS LOS EQUIPOS A SU ESTADO ORIGINAL (LIBRE)>>>>");
                System.out.println();
                
                for (int i = 1; i < equipos.length; i++) {
                    for (int j = 1; j < equipos[i].length; j++) {
                        equipos[i][j] = "LIBRE         ";
                    }
                }
                
           }else if(op == 4){
               regresar = false;
               
           }else{
            System.out.println("***Opcion Invalida***");
           
           }
          
        }
    }
    public static boolean admin(int opcion2, Scanner capture){
        
        boolean regresar = true;
        
        switch(opcion2){
            case 1: 
                System.out.println("     Ganancias por sesiones: $" + total_sesiones);
                System.out.println("    Ganancias por productos: $" + total_productos);
                System.out.println("TOTAL GENERAL DE GANANCIAS: $" + acum_total);
                System.out.println();
            break;
            
            case 2:
                try {
                    archivo = new FileWriter("guardado.txt", true);
                    escribir = new PrintWriter(archivo);
                                        
                    escribir.println("===========================================================");
                    escribir.println("<<<Historial de clientes>>>");
                                        
                    if(clientes[0] == null){
                        escribir.println("<<<NO SE REGISTRARON CLIENTES>>>");
                        System.out.println("<<<NO SE REGISTRARON CLIENTES, NO RESGISTRARAN>>>");
                        System.out.println();
                                    
                    }else{
                        for (int i = 0; i < clientes.length; i++) {
                            if(clientes[i] != null){
                                escribir.println("[No. " + i + "]" + "[" + clientes[i] + "]" + "[" + fecha_pago[i] + "]");
                            }
                        }                      
                    }
                    escribir.println();

                    escribir.println("<<<Resumen de ganancias>>>");
                        escribir.println("     Ganancias por sesiones: $" + total_sesiones);
                        escribir.println("    Ganancias por productos: $" + total_productos);
                        escribir.println("TOTAL GENERAL DE GANANCIAS: $" + acum_total);
                        escribir.println("===========================================================");
                        escribir.println();
                        escribir.println();
                                    
                        escribir.close();
                        System.out.println("<<<SE HA CREADO Y REGISTRADO INFORMACION ACTUAL EL ARCHIVO>>>");
                                    
                } catch (Exception e) {
                    System.out.println("Ha ocurrido un error: " + e.getMessage());
                }
            break;
         
            case 3:
                acceso = false;
                regresar = false;
            break;
            
            default:
                System.out.println("**OPCION INVALIDA**");
        }
        
        return regresar;
    }
    public  static void imprimirClientes(){
    
        if(clientes[0] == null){
            System.out.println("<<<NO HAY CLIENTES REGISTRADOS>>>");
            System.out.println();
                                    
        }else{
            for (int i = 0; i < clientes.length; i++) {
                if(clientes[i] != null){
                    System.out.println("[No. " + i + "]" + "[" + clientes[i] + "]" + "[" + fecha_pago[i] + "]");
                }
            }
        }
    }
}
