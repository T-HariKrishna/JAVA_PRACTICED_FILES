





import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Scanner;

public class FileHandlingPractice {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		String path="D:\\FileHandlingPracticeFiles";
		File file=new File(path);
//		System.out.println(file.canExecute());
//		System.out.println(file.canRead());
//		System.out.println(file.canWrite());
//		System.out.println(file.getAbsolutePath());
//		System.out.println(file.getParent());
		
		
//		String[] ar=file.list();
//		for (String files : ar) {
//			System.out.println(files);	
//		}
//
//		System.out.println(file.delete());

//		// file.mkdir();
		try {
			System.out.println(file.createNewFile());
		} catch (IOException e) {
			e.printStackTrace();
		}
//
//		// File Writer
//		FileWriter writer=null;
//		try {
//			 writer= new FileWriter(file,true);
//			 writer.write(scan.next());
//			 writer.write(scan.next());
//			 writer.flush();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//		finally {
//			scan.close();
//			try {
//				writer.close();
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
//		}
//
//		// File Reader
//		FileReader reader =null;
//		char ar[]=new char[9*3]; 
//		try {
//			 reader=new FileReader(file);
//			System.out.println(reader.read(ar));//return integer that it read from file a/c to size of the array
//			System.out.println(ar);//print all characters
//		} catch (FileNotFoundException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//		finally {
//			try {
//				reader.close();
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
//		}
//
//		// 4.creating loop to print all characters
//		String path1="D:\\FileHandlingPracticeFiles\\names.txt";
////		String path2="D:\\FileHandlingPracticeFiles\\phonebook.txt";
//		File file1=new File(path1);
////		File file2=new File(path2);
//		FileReader reader=null;
//		try {
//			reader=new FileReader(file1);
//			int c=reader.read();
//			
//			while(c!=-1) {
//				System.out.print((char)c);
//				c=reader.read();
//			}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//
//		// iv.creating loop to print all characters
//		String path1 = "D:\\FileHandlingPracticeFiles\\names.txt";
//				String path2="D:\\FileHandlingPracticeFiles\\namescopy.txt";
//		File file1 = new File(path1);
//				File file2=new File(path2);
//		FileReader reader = null;
//		FileWriter writer = null;
//		try {
//			reader = new FileReader(file1);
//			writer = new FileWriter(file2);
//			
//			int c = reader.read();
//
//			while (c != -1) {	
//				writer.write(c);
//				
//				c = reader.read();
//			}
//			writer.flush();
//			
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		
//		
//		
//		// 5 & 6.BufferReader
//
//		String path1 = "D:\\FileHandlingPracticeFiles\\names.txt";
//		String path2 = "D:\\FileHandlingPracticeFiles\\phonebook.txt";
//		String path3 = "D:\\FileHandlingPracticeFiles\\names&phonebook.txt";
//
//		BufferedReader reader1 = null;
//		BufferedReader reader2 = null;
//		try {
//			FileReader fileReader1 = new FileReader(path1);
//			reader1 = new BufferedReader(fileReader1);
//			
//			FileReader fileReader2 = new FileReader(path2);
//			reader2 = new BufferedReader(fileReader2);
//			
//			String name = reader1.readLine();
//			String phoneNumber = reader2.readLine();
//
//			FileWriter writer=new FileWriter(path3);
//			BufferedWriter bufferedWriter = new BufferedWriter(writer);
//			
//			while (name != null && phoneNumber!=null) {
////				bufferedWriter.write(name+" : "+phoneNumber+"\n");
//				writer.write(name+" : "+phoneNumber+"\n");
//				name=reader1.readLine();
//				phoneNumber=reader2.readLine();
//			}
////			bufferedWriter.flush();
//			writer.flush();
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		// file writer && buffered writer
//		String path="D:\\FileHandlingPracticeFiles\\example.txt";
//		try {
//			FileWriter fileWriter = new FileWriter(path);
//			BufferedWriter writer = new BufferedWriter(fileWriter);
//			writer.write(66);
//			writer.flush();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}

	}
}









//word frequency counter



/*


import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class FileHandlingPractice {
    public static void main(String[] args) {
        // Create a scanner to get input from the user
        Scanner scanner = new Scanner(System.in);

        // Ask for the file paths
        System.out.print("Enter the input file path: ");
        String inputFilePath = scanner.nextLine();  // Read input file path

        System.out.print("Enter the output file path: ");
        String outputFilePath = scanner.nextLine();  // Read output file path

        // Close the scanner as we don't need it anymore
        scanner.close();

        // Count the frequency of words in the input file
        Map<String, Integer> wordCount = countWordFrequency(inputFilePath);

        // If there was an error reading the file, show a message and stop
        if (wordCount == null) {
            System.out.println("Error processing the file.");
            return;
        }

        // Write the word frequencies to the output file
        boolean success = writeWordFrequenciesToFile(wordCount, outputFilePath);

        // Show a success or error message based on whether the writing succeeded
        if (success) {
            System.out.println("Word frequency data successfully written to " + outputFilePath);
        } else {
            System.out.println("Failed to write the word frequencies.");
        }
    }

    // Method to count the frequency of each word in the input file
    private static Map<String, Integer> countWordFrequency(String filePath) {
        // This will store the word count (word -> frequency)
        Map<String, Integer> wordCount = new HashMap<>();

        try {
            // Read all lines from the file
            List<String> lines = Files.readAllLines(Paths.get(filePath));

            // Process each line
            for (String line : lines) {
                // Convert the line to lowercase and remove any non-alphabet characters
                String cleanedLine = line.toLowerCase().replaceAll("[^a-z\\s]", "");

                // Split the cleaned line into words using spaces
                String[] words = cleanedLine.split("\\s+");

                // Count each word's frequency
                for (String word : words) {
                    if (!word.isEmpty()) {  // Ignore empty words
                        wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            // If there's an error reading the file, print the error and return null
            System.out.println("Error reading the file: " + e.getMessage());
            return null;
        }

        // Return the map with word frequencies
        return wordCount;
    }

    // Method to write the word frequencies to an output file
    private static boolean writeWordFrequenciesToFile(Map<String, Integer> wordCount, String outputPath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            // Write a header line
            writer.write("Word Frequencies:\n");

            // Sort the words alphabetically and write them to the file
            for (String word : wordCount.keySet()) {
                writer.write(word + ": " + wordCount.get(word) + "\n");
            }

            // Write the total number of unique words
            writer.write("\nTotal Unique Words: " + wordCount.size());

            // Return true if writing was successful
            return true;
        } catch (IOException e) {
            // If there's an error writing to the file, show the error and return false
            System.out.println("Error writing to file: " + e.getMessage());
            return false;
        }
    }
}


*/



/*

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class FileHandlingPractice{
	 public static void main(String[] args) {
		 Scanner scan = new Scanner(System.in);
		 System.out.println("Enter input file Path");
		 String inputPath=scan.next();
		System.out.println("Enter output file Path");
		String outputPath=scan.next();
		
		Map<String,Integer> words=wordCountInsideFile(inputPath);
		
		System.out.println(words);
		
		boolean success=putLinesInsideFile(outputPath,words);
		
		if (success) {
			System.out.println("Success in placing words inside file");
		} else {
			System.out.println("Failed");
		}
		
	}

	private static boolean putLinesInsideFile(String outputPath, Map<String, Integer> words) {
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath));) {
			
			
			Set<String> wordset = words.keySet();
			
			writer.write("word Frquency\n");
			for (String word : wordset) {
				writer.write(word+" : "+words.get(word)+"\n");
				System.out.println(word+" : "+words.get(word)+"\n");
			}
			
//			writer.flush();//no need of using this statement if if you use try with resources
			writer.write("total words"+words.size());
			System.out.println("total words : "+words.size());
			
			return true;
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		return false;
	}

	private static Map<String, Integer> wordCountInsideFile(String inputPath) {
		Map<String, Integer> wordsCount = new HashMap<String,Integer>();
		
		try {
			List<String> lines=Files.readAllLines(Paths.get(inputPath));
			
			for (String line : lines) {
				String lineWithoutSpecialCharacter=line.toLowerCase().replaceAll("[^a-z\\s]", "");
				
				String[] words = lineWithoutSpecialCharacter.split("\\s+");
				
				for (String word : words) {
					wordsCount.put(word,wordsCount.getOrDefault(word, 0)+1);
				}
			}
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return wordsCount;
	}
 }

*/