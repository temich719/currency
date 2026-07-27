package com.example.currency.generator

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CurrencyGeneratorApplication

fun main(args: Array<String>) {
    runApplication<CurrencyGeneratorApplication>(*args)
}
