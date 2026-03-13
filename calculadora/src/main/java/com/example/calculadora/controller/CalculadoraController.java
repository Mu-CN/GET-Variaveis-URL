package com.example.calculadora.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

    // 1) Soma
    @GetMapping("/soma/{a}/{b}")
    public int soma(@PathVariable int a, @PathVariable int b) {
        return a + b;
    }

    // 2) Subtração
    @GetMapping("/subtrair")
    public int subtrair(@RequestParam int a, @RequestParam int b) {
        return a - b;
    }

    // 3) Multiplicação
    @GetMapping("/multiplicar/{a}/{b}")
    public int multiplicar(@PathVariable int a, @PathVariable int b) {
        return a * b;
    }

    // 4) Divisão
    @GetMapping("/dividir")
    public double dividir(@RequestParam double a, @RequestParam double b) {
        return a / b;
    }

    // 5) Quadrado
    @GetMapping("/quadrado/{numero}")
    public int quadrado(@PathVariable int numero) {
        return numero * numero;
    }

    // 6) Celsius → Fahrenheit
    @GetMapping("/temperatura")
    public double converter(@RequestParam double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    // 7) IMC
    @GetMapping("/imc")
    public double imc(@RequestParam double peso, @RequestParam double altura) {
        return peso / (altura * altura);
    }

    // 8) Antecessor e sucessor
    @GetMapping("/vizinho/{numero}")
    public Map<String, Integer> vizinho(@PathVariable int numero) {

        Map<String, Integer> resultado = new HashMap<>();

        resultado.put("antecessor", numero - 1);
        resultado.put("sucessor", numero + 1);

        return resultado;
    }

    // 9) Desconto
    @GetMapping("/desconto")
    public double desconto(@RequestParam double valor, @RequestParam double percentual) {
        return valor - (valor * percentual / 100);
    }

    // 10) Tabuada
    @GetMapping("/tabuada/{numero}")
    public List<String> tabuada(@PathVariable int numero) {

        List<String> lista = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            lista.add(numero + " x " + i + " = " + (numero * i));
        }

        return lista;
    }
}