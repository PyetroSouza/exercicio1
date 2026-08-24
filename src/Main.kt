fun main() {
    println("*****************\nExercício 1\n**********************")
    fun parOuImpar(numero: Int) {
        if (numero % 2 == 0) {
            println("É par")
        } else {
            println("É ímpar")
        }
    }
    parOuImpar(2)

    println("*****************\nExercício 2\n**********************")

    fun positivoOuNegativo(paridade: Int) {
        if (paridade < 0) {
            println("negativo")
        } else if (paridade > 1) {
            println("Positivo")
        } else {
            println("É 0")
        }
    }
    positivoOuNegativo(2)

    println("*****************\nExercício 3\n**********************")
    fun menorOuMaior(idade: Int) {
        if (idade < 12) {
            println("Criança")
        } else if (idade in 12..17) {
            println("Adolescente")
        } else if (idade in 18..59) {
            println("Adulto")
        } else {
            println("Idoso")
        }
    }
    menorOuMaior(40)

    println("*****************\nExercício 4\n**********************")
    fun tabuada(mulplicando: Int): Int {
        for (i in 1..10) {
            println("$mulplicando x ${i} = ${mulplicando * i}")
        }
        return mulplicando
    }
    println(tabuada(2))

    println("*****************\nExercício 5\n**********************")
    fun somaArray(): Int {
        val caixaNumeros = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
        var somatoria = 0
        for (numeros in caixaNumeros) {
            somatoria += numeros
        }
        return somatoria
    }
    println(somaArray())

    println("*****************\nExercício 6\n**********************")

    fun maiorArray(): Int {
        val caixaDeNumeros = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
        var maiorNumero = caixaDeNumeros[0]
        for (numero in caixaDeNumeros) {
            if (numero > maiorNumero) {
                maiorNumero = numero
            }
        }
        return maiorNumero
    }
    println(maiorArray())

    println("*****************\nExercício 7\n**********************")

    fun contagem(): Int {
        var contagem = 5
        while (contagem >= 0) {
            println(contagem)
            contagem--
        }
        return (contagem)
    }
    println(contagem())

    println("*****************\nExercício 8\n**********************")

    fun somarPares(): Int {
        val caixa = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
        var somaPares = 0
        for (numero in caixa) {
            if (numero % 2 == 0) {
                somaPares += numero
            }
        }
        return somaPares
    }
    println(somarPares())

    println("*****************\nExercício 9\n**********************")

    fun dobrarNumero(dobrado: Int): Int {
        return dobrado * 2
    }
    println(dobrarNumero(2))

    println("*****************\nExercício 10\n**********************")

    fun mediaAluno(nota1: Int, nota2: Int, nota3: Int): Int {
        var media = (nota1 + nota2 + nota3) / 3
        return media
    }
    println(mediaAluno(9, 8, 6))

    println("*****************\nExercício 11\n**********************")

    fun celsiusParaFahrenheit(C: Double): Double {
        var conversão = C * 1.8 + 32
        return conversão
    }
    println(celsiusParaFahrenheit(32.4))
}


