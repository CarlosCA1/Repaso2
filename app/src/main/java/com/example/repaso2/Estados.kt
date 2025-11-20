package com.example.repaso2

enum class Estados(val funciones:()->Unit, val activo:Boolean){
    ESTADO1 ({MyViewModel.generarRandom()},activo = false),
    ESTADO2 ({MyViewModel.enviarTexto()}, activo = false),
    ESTADO3 ({MyViewModel.mostarTextoDesactvar()},activo = true)  // <- RETURN TRUE O FALSE
}