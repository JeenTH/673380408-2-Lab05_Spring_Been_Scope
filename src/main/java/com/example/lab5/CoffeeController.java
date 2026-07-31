package com.example.lab5;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class CoffeeController {

    @Autowired
    private CoffeeService Service;

    public CoffeeController(CoffeeService service) {
        this.Service = service;
    }

    @GetMapping("/coffees")
    public List<Coffee> getCoffees(){
        return Service.getCoffees();
    }
    @GetMapping("/coffees/{id}")
    public Coffee getCoffeeById(@PathVariable long id){
        return Service.getCoffeeById(id);
    }
    @PostMapping("/coffees")
    public Coffee addCoffee(@RequestBody Coffee coffee){
        return Service.addCoffee(coffee);
    }
    @PutMapping("/coffees/{id}")
    public Coffee editCoffee(@PathVariable long id, @RequestBody Coffee edit){
        return Service.editCoffee(id, edit);
    }
    @DeleteMapping("/coffees/{id}")
    public Boolean delCoffee(@PathVariable long id){
        return Service.delCoffee(id);
    }

}
