package com.example.repaso2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun UI(viewModel:MyViewModel){
    Menu(viewModel)
}

@Composable
fun Menu(viewModel: MyViewModel){

    val estadoActual = viewModel.estadoActual.collectAsState().value

    val contador = viewModel.numeroCuentaAtras.collectAsState().value
    val texto = viewModel.textoEnviar.collectAsState().value


    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Column(Modifier.padding(16.dp)) {
            Row {
                BotonEstados(viewModel)
            }
            Row {
                BotonFunciones(estadoActual)
                Text(text = "$contador" + "   $texto")

            }
            Row {
                BotonActivo(viewModel,estadoActual)
            }

        }
    }
}

@Composable
fun BotonEstados(viewModel: MyViewModel){
    var estado = viewModel.estadoActual.collectAsState().value
    Button(
        onClick = {MyViewModel.cambiarEstado()}
    ) { Text(text = "Estados") }
    Text(text = "$estado")

}



@Composable
fun BotonFunciones(estado:Estados){
    val funcionRecogida = estado.funciones
    Button(
        onClick = funcionRecogida
    ) { Text(text = "Funciones") }
}


@Composable
fun BotonActivo(viewModel: MyViewModel,estado: Estados){
    val activo = estado.activo
    val funcion = estado.funciones
    val texto2 = viewModel.textoEnviar2.collectAsState().value


    Button(
        enabled = activo,
        onClick = funcion
    ) {
        Text(text= "Boton: $texto2")
    }
}




@Preview(showBackground = true)
@Composable
fun UIPreview(){
    UI(MyViewModel)
}