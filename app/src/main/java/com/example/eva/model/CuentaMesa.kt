package com.example.eva.model

// administra el consumo de una mesa y el calculo de totales con o sin propina
class CuentaMesa(
    var aceptaPropina: Boolean = true // undica si se aplica el 10% de propina opcional
) {
    // lista interna mutable, se expone como solo lectura hacia afuera
    private val _items: MutableList<ItemMesa> = mutableListOf()

    // agrega un plato nuevo o reemplaza su cantidad si ya estaba en la cuenta
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val existente = _items.find { it.itemMenu.nombre == itemMenu.nombre }
        if (existente != null) {
            existente.cantidad = cantidad
        } else {
            _items.add(ItemMesa(itemMenu, cantidad))
        }
    }

    // actualiza la cantidad evitando valores negativos
    fun actualizarCantidad(nombrePlato: String, nuevaCantidad: Int) {
        _items.find { it.itemMenu.nombre == nombrePlato }?.cantidad = nuevaCantidad.coerceAtLeast(0)
    }

    // suma de subtotales de todos los platos
    fun calcularTotalSinPropina(): Int = _items.sumOf { it.calcularSubtotal() }

    // propina opcional del 10% sobre el total de comida
    fun calcularPropina(): Int =
        if (aceptaPropina) (calcularTotalSinPropina() * 0.10).toInt() else 0

    // monto final a pagar incluyendo propina si corresponde
    fun calcularTotalConPropina(): Int = calcularTotalSinPropina() + calcularPropina()
}