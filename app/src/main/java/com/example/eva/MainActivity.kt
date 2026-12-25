package com.example.eva

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.eva.model.CuentaMesa
import com.example.eva.model.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // formato de moneda para pesos chilenos sin decimales
    private val formatoCLP: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL")).apply {
        maximumFractionDigits = 0
    }

    // platos definidos en la carta segun las instrucciones del taller
    private val pastelDeChoclo = ItemMenu("Pastel de Choclo", 12000)
    private val cazuela = ItemMenu("Cazuela", 10000)

    // cuenta de la unica mesa del restaurante
    private val cuentaMesa = CuentaMesa(aceptaPropina = true)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // referencias a las vistas del XML
        val etCantPastel = findViewById<EditText>(R.id.etCantPastel)
        val etCantCazuela = findViewById<EditText>(R.id.etCantCazuela)
        val tvSubtotalPastel = findViewById<TextView>(R.id.tvSubtotalPastel)
        val tvSubtotalCazuela = findViewById<TextView>(R.id.tvSubtotalCazuela)
        val swPropina = findViewById<Switch>(R.id.swPropina)
        val tvTotalComida = findViewById<TextView>(R.id.tvTotalComida)
        val tvMontoPropina = findViewById<TextView>(R.id.tvMontoPropina)
        val tvTotalFinal = findViewById<TextView>(R.id.tvTotalFinal)

        // inicializa ambos platos en la cuenta con cantidad 0
        cuentaMesa.agregarItem(pastelDeChoclo, 0)
        cuentaMesa.agregarItem(cazuela, 0)

        // recalcula subtotales, propina y total cada vez que cambia algo
        fun actualizarPantalla() {
            val cantPastel = etCantPastel.text.toString().toIntOrNull() ?: 0
            val cantCazuela = etCantCazuela.text.toString().toIntOrNull() ?: 0

            cuentaMesa.actualizarCantidad(pastelDeChoclo.nombre, cantPastel)
            cuentaMesa.actualizarCantidad(cazuela.nombre, cantCazuela)
            cuentaMesa.aceptaPropina = swPropina.isChecked

            tvSubtotalPastel.text = formatoCLP.format(cantPastel * pastelDeChoclo.precio)
            tvSubtotalCazuela.text = formatoCLP.format(cantCazuela * cazuela.precio)
            tvTotalComida.text = formatoCLP.format(cuentaMesa.calcularTotalSinPropina())
            tvMontoPropina.text = formatoCLP.format(cuentaMesa.calcularPropina())
            tvTotalFinal.text = formatoCLP.format(cuentaMesa.calcularTotalConPropina())
        }

        // evento TextChanged: actualiza en tiempo real al escribir o borrar cantidades
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarPantalla()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        }

        etCantPastel.addTextChangedListener(watcher)
        etCantCazuela.addTextChangedListener(watcher)

        // evento CheckedChange, activa o desactiva la propina opcional del 10%
        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarPantalla()
        }

        // muestra los montos iniciales $0 al abrir la pantalla
        actualizarPantalla()
    }
}