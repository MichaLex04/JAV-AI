package javai_1;

import java.util.HashMap;
import java.util.Map;

//---Recursividad con Memorizacion---
public class JavAI_2 {
	static HashMap<Integer,String> memoria=new HashMap<Integer, String>();
	static String sumarHasta(int n) {
		if (n==0) {
			return "";
		}
		if(memoria.containsKey(n)) {
			return memoria.get(n);
		}
		String suma= sumarHasta(n-1) + "*";
		memoria.put(n,suma);
		return suma;
	}
	public static void main(String[] args) {
		System.out.println(sumarHasta(5)); //calculo sin memoria
		System.out.println("LLAMADA CON MEMORIA");
		System.out.println(sumarHasta(5));//las primeras 5 las llama desde la memoria, a partir de la 6, calcula
		System.out.println("MEMORIA");
		for (Map.Entry<Integer, String> memo:memoria.entrySet()) {
			System.out.println(memo.getKey()+" "+memo.getValue());
		}
	}
}