package com.example.lab5;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CoffeeService {

    private List<Coffee> coffees = new ArrayList<>();
    
    public CoffeeService() {
        coffees.add(new Coffee(1, "Espresso", 45.0));
        coffees.add(new Coffee(2, "Latte", 55.0));
    }

    public List<Coffee> getCoffees(){
        return coffees;
    }
    public Coffee getCoffeeById(long id){
        for (Coffee coffee: coffees){
            if (coffee.getId() == id){
                return coffee;
            }
        }

        return null;

    }
    public Coffee addCoffee(Coffee coffee){
        coffees.add(coffee);
        return coffee;
    }
    public Coffee editCoffee(long id, Coffee edit){
        for (Coffee coffee: coffees){
            if (coffee.getId() == id){
                coffee.setName(edit.getName());
                coffee.setPrice(edit.getPrice());
                return coffee;
            }
        }

    return null; 

    }
    public boolean delCoffee(long id){
        for (Coffee coffee: coffees){
            if(coffee.getId() == id){
                coffees.remove(coffee);
                return true;
            }
        }

    return false;

    }

    
}