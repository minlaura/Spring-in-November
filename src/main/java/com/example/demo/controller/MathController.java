package com.example.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum(
            @PathVariable("numberOne") double numberOne,
            @PathVariable("numberTwo") double numberTwo) {
        return numberOne + numberTwo;
    }

    @RequestMapping("/subtraction/{numberOne}/{numberTwo}")
    public Double subtraction(
            @PathVariable("numberOne") double numberOne,
            @PathVariable("numberTwo") double numberTwo) {
        return numberOne - numberTwo;

    }
     @RequestMapping("/multiplication/{numberOne}/{numberTwo}")
         public Double multiplication (
                 @PathVariable("numberOne") double numberOne,
                 @PathVariable("numberTwo") double numberTwo){
                     return numberOne * numberTwo;
        }

      @RequestMapping ("/division/{numberOne}/{numberTwo}")
         public Double division (
                 @PathVariable("numberOne") double numberOne,
                 @PathVariable ("numberTwo") double numberTwo){
                    return numberOne / numberTwo;

      }


    }



