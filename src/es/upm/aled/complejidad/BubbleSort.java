package es.upm.aled.complejidad;

public class BubbleSort {
	private static int[] bubbleSort(int[] array) {
		boolean intercambio = true;
		while(intercambio) {
			int valorMayor = array[0];
			intercambio = false;
			for (int j = 1; j<array.length; j++) {
				if (valorMayor<array[j]) {
					valorMayor = array[j];
				}
				else {
					int temp = array[j-1];
					array[j-1] = array[j];
					array[j] = temp;
					intercambio = true;
				}
			}
		}
	return array;
	}
	public static void main(String[] args) {
		// Array ORDENADO
		int[] list = { 10, 25, 7, 2, 9, 1, 28, 5, 8, 3, 6, 4, 30, 11 };
		bubbleSort(list);
		System.out.print("[");
		for (int i = 0; i<list.length; i++)
			System.out.print(" " + list[i]);
		System.out.print("]");
	}
}
