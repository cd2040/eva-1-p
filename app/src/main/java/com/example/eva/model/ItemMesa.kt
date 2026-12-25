package com.example.eva.model

// asocia un plato de la carta con la cantidad pedida en la mesa
data class ItemMesa(
    val itemMenu: ItemMenu, // plato seleccionado
    var cantidad: Int       // cantidad mutable para actualizar al cambiar el EditText
) {
    // calcula el subtotal multiplicando precio unitario por cantidad
    fun calcularSubtotal(): Int = itemMenu.precio * cantidad
}