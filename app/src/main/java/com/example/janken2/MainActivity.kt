package com.example.janken2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.runtime.*
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import com.example.janken2.ui.theme.Janken2Theme
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Button
import android.util.Log
import kotlin.random.Random


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Janken2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

    var pHand_view by remember { mutableStateOf("出す手を選んでください") }
    var cpuHand_view by remember { mutableStateOf("") }
    var result_view by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        //上部テキスト
        Text(
            text = "出した手：$pHand_view",
            modifier = Modifier.padding(top = 100.dp)
        )
        Text(
            text = "相手の手：$cpuHand_view",
            modifier = Modifier.padding(top = 120.dp)
        )
        Text(
            text = "結果：$result_view",
            modifier = Modifier.padding(top = 140.dp)
        )
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ){
            //グーボタン
            Button(
                onClick = {
                    val cpuHand = getCpuHand()
                    val result = getResult("✊",cpuHand)
                    pHand_view = "グー"
                    cpuHand_view = cpuHand
                    result_view = result
                    Log.d("Janken", "グーが押されました！")
                }
            ) {
                Text("グー")
            }

            //チョキボタン
            Button(
                onClick = {
                    val cpuHand = getCpuHand()
                    val result = getResult("チョキ",cpuHand)
                    pHand_view = "チョキ"
                    cpuHand_view = cpuHand
                    result_view = result
                    Log.d("Janken", "チョキが押されました！")
                }
            ) {
                Text("チョキ")
            }

            //パーボタン
            Button(
                onClick = {
                    val cpuHand = getCpuHand()
                    val result = getResult("パー",cpuHand)
                    pHand_view = "パー"
                    cpuHand_view = cpuHand
                    result_view = result
                    Log.d("Janken", "パーが押されました！")
                }
            ) {
                Text("パー")
            }

        }
//        Text(
//            text = "Hello $name!!\n",
//            modifier = modifier
//        )
    }
}

//相手が出す手の関数
fun getCpuHand(): String {
    val cpuNumber = Random.nextInt(3)
    val cpuHand = when(cpuNumber) {
        0 -> "グー"
        1 -> "チョキ"
        2 -> "パー"
        else -> "エラー"
    }
    return cpuHand
}

fun getResult(phand:String,chand:String):String{

    if(phand=="グー"){
        if(chand=="グー"){
            return "あいこ"
        }else if(chand=="チョキ"){
            return "勝ち"
        }else if(chand=="パー"){
            return "負け"
        }
    }

    return "結果無し"
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Janken2Theme {
        Greeting("Android")
    }
}