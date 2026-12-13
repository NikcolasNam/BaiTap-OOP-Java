package BT;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Until {
	public static void main(String[] args) throws FileNotFoundException {
		Scanner input = new Scanner(new File("data/hamlet.txt"));

		while (input.hasNext()) {
			String word = input.next();
			System.out.println(word);
		}
		input.close();
	}
}
