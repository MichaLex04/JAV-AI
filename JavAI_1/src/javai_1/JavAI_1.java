package javai_1;

import java.util.HashMap;
import java.util.Map;

//---Recursividad con Memorizacion---
public class JavAI_1 {
	static HashMap<Integer,Integer> memoria=new HashMap<Integer, Integer>();
	static int sumarHasta(int n) {
		if (n==0) {
			return 0;
		}
		if(memoria.containsKey(n)) {
			return memoria.get(n);
		}
		int suma= n+ sumarHasta(n-1);
		return suma;
	}
	public static void main(String[] args) {
		System.out.println(sumarHasta(5)); //calculo sin memoria
		System.out.println("LLAMADA CON MEMORIA");
		System.out.println(sumarHasta(5));//las primeras 5 las llama desde la memoria, a partir de la 6, calcula
		System.out.println("MEMORIA");
		for (Map.Entry<Integer, Integer> memo:memoria.entrySet()) {
			System.out.println(memo.getKey()+" "+memo.getValue());
		}
	}
}