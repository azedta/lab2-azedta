package com.azedta.basic_calculator_v2

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam


@Controller
class WebController {
    @ModelAttribute
    fun addAttributes(model: Model) {
        model.addAttribute("error", "")
        model.addAttribute("firstNumber", "")
        model.addAttribute("secondNumber", "")
        model.addAttribute("result", "")
    }

    @RequestMapping("/")
    fun home(): String {
        return "home"
    }

    @GetMapping(value = ["/convert"])
    fun doConvert(
        @RequestParam(value = "firstNumber", required = false) firstNumber: String,
        @RequestParam(value = "secondNumber", required = false) secondNumber: String,
        @RequestParam(value = "result", required = false) result: String,
        @RequestParam(value = "operation", required = false) operation: String,
        model: Model
    ): String {
        var firstNumberVal: Double
        var secondNumberVal: Double
        var resultVal: Double
        when (operation) {
            "add" ->
                try {
                    firstNumberVal = firstNumber.toDouble()
                    secondNumberVal = secondNumber.toDouble()
                    resultVal = (firstNumberVal + secondNumberVal)
                    println("The result is $resultVal")
                    model.addAttribute("firstNumber", firstNumber)
                    model.addAttribute("secondNumber", secondNumber)
                    model.addAttribute("result", resultVal)

                } catch (exp: NumberFormatException) {

                    if((firstNumber.matches(Regex("[a-zA-Z]+")) && secondNumber.matches(Regex("[a-zA-Z]+"))) || (firstNumber.length == 0 && secondNumber.length == 0)  ) {
                        model.addAttribute("error", "BothFormatError")
                    }

                    else {
                        if (firstNumber.matches(Regex("[a-zA-Z]+")) || firstNumber.length == 0) {
                            model.addAttribute("error", "firstNumberError")
                        }

                        else if (secondNumber.matches(Regex("[a-zA-Z]+")) || secondNumber.length == 0) {
                            model.addAttribute("error", "secondNumberError")
                        }
                    }


                    model.addAttribute("firstNumber", firstNumber)
                    model.addAttribute("secondNumber", secondNumber)
                }
            "subtract" ->
                try {
                    firstNumberVal = firstNumber.toDouble()
                    secondNumberVal = secondNumber.toDouble()
                    resultVal = (firstNumberVal - secondNumberVal)
                    println("The result is $resultVal")
                    model.addAttribute("firstNumber", firstNumber)
                    model.addAttribute("secondNumber", secondNumber)
                    model.addAttribute("result", resultVal)

                } catch (exp: NumberFormatException) {

                    if((firstNumber.matches(Regex("[a-zA-Z]+")) && secondNumber.matches(Regex("[a-zA-Z]+"))) || (firstNumber.length == 0 && secondNumber.length == 0)  ) {
                        model.addAttribute("error", "BothFormatError")
                    }

                    else {
                        if (firstNumber.matches(Regex("[a-zA-Z]+")) || firstNumber.length == 0) {
                            model.addAttribute("error", "firstNumberError")
                        }

                        else if (secondNumber.matches(Regex("[a-zA-Z]+")) || secondNumber.length == 0) {
                            model.addAttribute("error", "secondNumberError")
                        }
                    }



                    model.addAttribute("firstNumber", firstNumber)
                    model.addAttribute("secondNumber", secondNumber)
                }
            "multiply" ->
                try {
                    firstNumberVal = firstNumber.toDouble()
                    secondNumberVal = secondNumber.toDouble()
                    resultVal = (firstNumberVal * secondNumberVal)
                    println("The result is $resultVal")
                    model.addAttribute("firstNumber", firstNumber)
                    model.addAttribute("secondNumber", secondNumber)
                    model.addAttribute("result", resultVal)
                } catch (exp: NumberFormatException) {

                    if((firstNumber.matches(Regex("[a-zA-Z]+")) && secondNumber.matches(Regex("[a-zA-Z]+"))) || (firstNumber.length == 0 && secondNumber.length == 0)  ) {
                        model.addAttribute("error", "BothFormatError")
                    }

                    else {
                        if (firstNumber.matches(Regex("[a-zA-Z]+")) || firstNumber.length == 0) {
                            model.addAttribute("error", "firstNumberError")
                        }

                        else if (secondNumber.matches(Regex("[a-zA-Z]+")) || secondNumber.length == 0) {
                            model.addAttribute("error", "secondNumberError")
                        }
                    }

                    model.addAttribute("firstNumber", firstNumber)
                    model.addAttribute("secondNumber", secondNumber)
                }
            "divide" ->
                try {
                    firstNumberVal = firstNumber.toDouble()
                    secondNumberVal = secondNumber.toDouble()
                    resultVal = (firstNumberVal / secondNumberVal)
                    println("the result is $resultVal")
                    model.addAttribute("firstNumber", firstNumber)
                    model.addAttribute("secondNumber", secondNumber)
                    model.addAttribute("result", resultVal)
                } catch (exp: NumberFormatException) {

                    if((firstNumber.matches(Regex("[a-zA-Z]+")) && secondNumber.matches(Regex("[a-zA-Z]+"))) || (firstNumber.length == 0 && secondNumber.length == 0)  ) {
                        model.addAttribute("error", "BothFormatError")
                    }

                    else {
                        if (firstNumber.matches(Regex("[a-zA-Z]+")) || firstNumber.length == 0) {
                            model.addAttribute("error", "firstNumberError")
                        }

                        else if (secondNumber.matches(Regex("[a-zA-Z]+")) || secondNumber.length == 0) {
                            model.addAttribute("error", "secondNumberError")
                        }
                    }

                    model.addAttribute("firstNumber", firstNumber)
                    model.addAttribute("secondNumber", secondNumber)
                }

        }
        return "home"
    }
}