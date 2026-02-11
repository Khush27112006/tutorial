import java.util.*;
class City implements Comparable <City>{
    String name;
    int population;

     public Employee(String name,int population) {
        this.name = name;
        this.population = population;
    }
    
    public int compareTo(City c){
    	return c.population-this.population;
    }
    
    List<City>list = new ArrayList<>();
    
    list.add("Morbi",1000000);
    list.add("Nadiad",50000);
    list.add("Ahemdabad",500000000);
    list.add("Gandhinagar",300000000);
    
    Collections.sort(list);
    System.out.println("population wise sorting in descending order : ");
    for(City c : list){
    	System.out.println(c.name + " " + c.population);
    }
}


