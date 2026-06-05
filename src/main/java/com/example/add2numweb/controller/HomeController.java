package com.example.add2numweb.controller;

import com.example.MyBigNumber;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/sum")
    public String sum(
            @RequestParam String number1,
            @RequestParam String number2,
            Model model
    ) {

        MyBigNumber myBigNumber = new MyBigNumber();

        String result = myBigNumber.sum(number1, number2);

        model.addAttribute("result", result);
        model.addAttribute("steps", myBigNumber.getSteps());

        return "index";
    }
}