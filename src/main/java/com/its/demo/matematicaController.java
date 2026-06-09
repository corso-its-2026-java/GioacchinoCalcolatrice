package com.its.demo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("api/controller")
public class matematicaController {


        @GetMapping("/calc/{scelta}")
        public int cal
                (
                @PathVariable int scelta,
                @RequestParam int numero,
                @RequestParam int numero2 )
        {
           switch (scelta)
           {
               case 0: return numero + numero2;
               case 1: return numero - numero2;
               case 2: return numero *= numero2;
               case 3: return numero /= numero2;
               default:
                   throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Impossibile dividere per zero");
           }

        }
}
