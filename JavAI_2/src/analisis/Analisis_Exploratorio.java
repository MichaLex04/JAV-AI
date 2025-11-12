package analisis;

import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class Analisis_Exploratorio {
	public static void main(String[] args) {
		//Analisis Exploratorio de Iris con WEKA
		try {
			Instances iris= DataSource.read("iris.arff");
			int nInstances= iris.numInstances();
			int nAttributes= iris.numAttributes();
			System.out.println("Cantidad de muestras: "+nInstances);
			System.out.println("Cantidad de muestras: "+(nAttributes-1));
			System.out.println("---Atributos---");
			for (int i = 0 ; i < iris.numAttributes(); i++) {
				System.out.println(iris.attribute(i).name());
			}
			System.out.println("---Instancias---");
			for (int i = 0 ; i < iris.numInstances(); i++) {
				System.out.println(iris.instance(i));
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}