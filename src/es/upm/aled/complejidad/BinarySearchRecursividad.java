package es.upm.aled.complejidad;

public class BinarySearchRecursividad {
	
	public static int binarySearchRecursividad (int[] list, int lo, int hi, int value) {
		//caso general
		int me = (int) Math.floor(lo + (hi-lo)/2);
		//caso base
		if(list[me] == value ) {
			return me;
		}
		
		//paso recursivo
		if(list[me]<value) {
			int lo2 = me;
			return binarySearchRecursividad(list , lo2, hi, value);
		}
		else{
			int hi2 = me +1;
			return binarySearchRecursividad(list, lo, hi2, value);
			}
	}
	
	// Método facade
	public static int binarySearchRecursividad(int[] list, int value) {
		return binarySearchRecursividad(list, 0, list.length, value);
	}
	
	public static void main(String[] args) {
		int[] list = { 1,3,5,7,9,11,13,15,17,19,21,23,25,27,29,31 };
		int value = 19;
		int posicion = binarySearchRecursividad(list, value);
		System.out.println("Posición: " + posicion);
	}
	
}
