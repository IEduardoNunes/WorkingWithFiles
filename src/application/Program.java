package application;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Product;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter with file path: ");
		String file = sc.nextLine();
		File fileIn = new File(file);
		String directory = fileIn.getParent();
		boolean fileOut = new File(directory + "\\out").mkdir();
		List<Product> allItems = new ArrayList<>();
		
		
		try (BufferedReader br = new BufferedReader(new FileReader(fileIn))) {
			
			String bReader = br.readLine();
			
			while (bReader != null) {
				
			String[] vect = bReader.split(", ");
			String name = vect[0];
			Double price = Double.parseDouble(vect[1]);
			Integer quantity = Integer.parseInt(vect[2]);
			
			allItems.add(new Product(name, price, quantity));
			
			bReader = br.readLine();
			}
			
			try(BufferedWriter bw = new BufferedWriter(new FileWriter(directory + "\\out\\summary.txt"))) {
				
				for (Product items : allItems) {
					bw.write(items.getName() + ", " + String.format("%.2f", items.total()));
					bw.newLine();
				}
				
			}catch (IOException e) {
				System.out.println("Error: " + e.getMessage());
			}
			
		}catch(IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		sc.close();
		
	}

}
