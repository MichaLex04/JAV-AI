package javai_1;

import java.util.HashMap;
import java.util.Map;

//---Recursividad con Memorizacion---
public class JavAI_3 {
    static HashMap<Integer, String> memoria = new HashMap<Integer, String>();
    
    static String tablaDel5(int n) {
        if (n == 0) {
            return "";
        }
        if (memoria.containsKey(n)) {
            return memoria.get(n);
        }
        // Genera la línea de la tabla: "5 x n = resultado"
        String linea = "5 x " + n + " = " + (5 * n) + "\n";
        String tabla = tablaDel5(n - 1) + linea;
        memoria.put(n, tabla);
        return tabla;
    }
    
    public static void main(String[] args) {
        System.out.println("LLAMADA CON MEMORIA:");
        System.out.println(tablaDel5(12)); // usa la memoria
        
        System.out.println("MEMORIA:");
        for (Map.Entry<Integer, String> memo : memoria.entrySet()) {
            System.out.println("Clave: " + memo.getKey());
            System.out.println("Valor almacenado:\n" + memo.getValue());
        }
    }
}