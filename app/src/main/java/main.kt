package com.example.exercice1




fun main() {

    //B
    val constantJusMenu = mapOf("L1info" to 350, "L2info" to 200, "L3info" to 100)
    println(constantJusMenu)
    //C
    val jusMenu: MutableMap<String, Int> = mutableMapOf("L1info" to 350, "L1info" to 200, "L1info" to 100)
    println(jusMenu)
    jusMenu ["M1info"] = 50
    println(jusMenu)
    jusMenu ["M2info"] = 35
    println(jusMenu)
    //D
    val etudiants: MutableList<String> = mutableListOf("L1info", "L2info", "L3info", "M1info", "M2info")
    val etudiants: MutableList<String> = mutableListOf("350", "200", "100", "50", "35")
    val etudiantsConstants: List<String> = etudiants
    //E
    val constantJustMenu = mapOf("L1info" to 350, "L2info" to 200, "L3info" to 100, "M1info" to 50, "M2info" to 35)
    println(constantJustMenu.keys)
    println(constantJustMenu.values)
    //F
    val constantJusMenu = mapOf("L1info" to 350, "L2info" to 200, "L3info" to 100, "M1info" to 50, "M2info" to 35)
    println("Cette map contient ${constantJusMenu.count()} paires de cle-valeur")
    //G
    println("Nombre d'éléments dans les clés : ${keyS.count()}")
    println("Nombre d'éléments dans les valeurs : ${values.count()}")
}