package analisis;

import weka.classifiers.lazy.IBk;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class Analisis_Exploratorio2 {
	public static void main(String[] args) {
		try {
			Instances iris= DataSource.read("iris.arff"); //carga del dataset
			int nInstances= iris.numInstances(); //cantidad de columnas
			int nAttributes= iris.numAttributes(); //cantidad de filas
			iris.setClassIndex(nAttributes-1);
			
			IBk model=new IBk(); //Definimos nuestro modelo (K VECINOS)
			model.setKNN(3); //Establecemos nuestro hiperparametro (3 vecinos)
			model.buildClassifier(iris); //Compilamos el modelo (Construccion)
			
			//6.9, 3.1, 5.4, 2.1, Iris-Virginica
			//Definimos una muestra para la clasificacion (Prediccion)
			Instance florNueva= new DenseInstance(iris.numAttributes());
			florNueva.setValue(0, 6.9);
			florNueva.setValue(1, 3.1);
			florNueva.setValue(2, 5.4);
			florNueva.setValue(3, 2.1);
			florNueva.setDataset(iris);
			
			//Ejecutamos el modelo (predict)
			double index= model.classifyInstance(florNueva); //Obtenemos el indice de la probabilidad máaxima
			String clase= iris.classAttribute().value((int) index); //Obtenemos la clase en dicho indice
			System.out.println(index);
			System.out.println(clase);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}