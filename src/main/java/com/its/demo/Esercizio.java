package com.its.demo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/esercizio/api")
public class Esercizio {

    @GetMapping("/add")
    public int add(@RequestParam int numero, @RequestParam int numero2)
    {
        return numero + numero2;
    }

    @GetMapping("/sot")
    public int sot(@RequestParam int numero, @RequestParam int numero2)
    {
        return numero - numero2;
    }

    @GetMapping("/molt")
    public int molt(@RequestParam int numero, @RequestParam int numero2)
    {
        return numero * numero2;
    }

    @GetMapping("/div")
    public double div(@RequestParam double numero, @RequestParam double numero2)
    {
        if (numero2 == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Impossibile dividere per zero");
        }
        return numero / numero2;
    }

}
