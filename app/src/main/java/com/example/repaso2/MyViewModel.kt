package com.example.repaso2

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

object MyViewModel: ViewModel() {

    val numeroCuentaAtras = MutableStateFlow<Int>(10)
    val textoEnviar = MutableStateFlow<String>("")
    val estadoActual = MutableStateFlow<Estados>(Estados.ESTADO1)
    val textoEnviar2 = MutableStateFlow<String>("")

    private var numeroGenerado = 0

    fun generarRandom(){
        numeroGenerado = (1..5).random()
        cuentaAtras(numeroGenerado)
    }

    fun cuentaAtras(numeroRandom:Int){
        Log.d("cuentaAtras","Numero random generado: $numeroRandom")
        viewModelScope.launch {
            while (numeroCuentaAtras.value > 0){
                numeroCuentaAtras.value -= 1
                delay(500*numeroRandom.toLong())
            }
            recargarCuentaAtras()
        }
    }

    private fun recargarCuentaAtras(){
        numeroCuentaAtras.value = 10
    }

    fun enviarTexto(){
        viewModelScope.launch {
            textoEnviar.value = " Texto que se envio del ViewModel"
            delay(5000)
            recargarValorTexto()
        }
    }

    private fun recargarValorTexto(){
        textoEnviar.value = ""
    }


    fun mostarTextoDesactvar(){
        if (estadoActual.value == Estados.ESTADO3){
            textoEnviar2.value = "Activado"
        }else if(estadoActual.value == Estados.ESTADO1 || estadoActual.value == Estados.ESTADO2){
            textoEnviar2.value = "Desactivado"
        }
    }


    fun cambiarEstado(){
        if(estadoActual.value == Estados.ESTADO1){
            estadoActual.value = Estados.ESTADO2
        }else if(estadoActual.value == Estados.ESTADO2)
            estadoActual.value = Estados.ESTADO3
        else if(estadoActual.value == Estados.ESTADO3){
            estadoActual.value = Estados.ESTADO1
        }
    }

}