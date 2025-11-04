package com.example.week4day3challange;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping()
    public String menu(){
        return "Welcome to calculator: ( Just for 2 fixed numbers :) )        try these:      " +
                "/myName , " +
                "/firstNumber,     " +
                "/secondNumber,     " +
                "/addition,     " +
                "/Subtraction,     " +
                "/swipeSubtraction,     " +
                "/multiplication,     " +
                "/dividing,     " +
                "/swipeDividing,     " +
                "/reminder,     " +
                "/swipeReminder,     ";
    }

    @GetMapping("/myName")
    public String myName(){
        return "Mohannad Mannan";
    }

    @GetMapping("/firstNumber")
    public int firstNumber(){
        return 3;
    }

    @GetMapping("/secondNumber")
    public int secondNumber(){
        return 7;
    }

    @GetMapping("/addition")
    public int addition(){
        return firstNumber() + secondNumber();
    }

    @GetMapping("/subtraction")
    public int subtraction(){
        return firstNumber() - secondNumber();
    }

    @GetMapping("/swipeSubtraction")
    public int flipSubtraction(){
        return secondNumber() -  firstNumber();
    }

    @GetMapping("/multiplication")
    public int multiplication(){
        return firstNumber() * secondNumber();
    }

    @GetMapping("/dividing")
    public double dividing(){
        return (double)firstNumber() / secondNumber();
    }

    @GetMapping("/swipeDividing")
    public double swipeDividing(){
        return (double) secondNumber() / firstNumber();
    }

    @GetMapping("/reminder")
    public double reminder(){
        return firstNumber() % secondNumber();
    }

    @GetMapping("/swipeReminder")
    public double swipeReminder(){
        return secondNumber() % firstNumber();
    }

}
