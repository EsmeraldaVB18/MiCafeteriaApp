package com.example.cafe.Modelo

class RepositorioCafe {

    private val listaCafes = listOf(
        Cafe(1, "Espresso Americano", "Café clásico americano, suave y aromático.", 2.50, 100),
        Cafe(2, "Latte Macchiato", "Leche manchada con un toque de espresso.", 3.50, 80),
        Cafe(3, "Mocha", "Mezcla de espresso, chocolate y leche vaporizada.", 4.00, 60),
        Cafe(4, "Cappuccino", "Espresso con leche vaporizada y espuma abundante.", 3.25, 75),
        Cafe(5, "Cold Brew", "Café infusionado en frío durante 12 horas, intenso y suave.", 4.50, 50),
        Cafe(6, "Caramel Frappé", "Bebida helada con café, leche, hielo y caramelo.", 5.00, 40),
        Cafe(7, "Geisha de Panamá", "Variedad exótica con notas florales y afrutadas.", 8.00, 15),
        Cafe(8, "Bourbon Rojo", "Café de cuerpo medio con notas a frutos rojos.", 5.50, 30),
        Cafe(9, "Kopi Luwak", "Café exótico de Indonesia, procesado por civetas.", 15.00, 10),
        Cafe(10, "Ristretto", "Espresso corto, muy concentrado y de sabor intenso.", 2.25, 90)
    )

    fun obtenerVariedades(): List<Cafe> = listaCafes

    fun obtenerCafePorId(id: Int): Cafe? = listaCafes.find { it.id == id }
}
