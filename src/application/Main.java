package application;

import entities.Product;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter full file path: ");
        String path = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(path))){

            List<Product> list = new ArrayList<>();

            String line = br.readLine();
            while (line != null){
                String[] fields =  line.split(",");
                list.add(new Product(fields[0], Double.parseDouble(fields[1])));
                line = br.readLine();
            }
            //Média dos produtos
            double avg = list.stream()
                            .map(p -> p.getPrice())
                            .reduce(0.0, (x,y) -> x + y) / list.size();

            System.out.println("Average price: " + String.format("%.2f", avg));

            //nome dos produtos que possuem o valor abaixo da media
            Comparator<String> comp = (s1, s2) -> s1.toUpperCase().compareTo(s2.toUpperCase());

            List<String> namesAvg = list.stream()
                    .filter(p ->p.getPrice() < avg)
                    .map(p ->p.getName())
                    .sorted(comp.reversed())
                    .collect(Collectors.toList());
            namesAvg.forEach(System.out::println);

        }
        catch (Exception e){
        System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}