package dev.vaidilya.dagger_2retrofit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import dev.vaidilya.dagger_2retrofit.ui.theme.Dagger_2RetrofitTheme
import dev.vaidilya.dagger_2retrofit.viewmodels.MainViewModel
import dev.vaidilya.dagger_2retrofit.viewmodels.MainViewModelFactory
import javax.inject.Inject

class MainActivity : ComponentActivity() {

    lateinit var viewModel: MainViewModel

    @Inject
    lateinit var viewModelFactory: MainViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        (application as FakerApplication).applicationComponent.inject(this)

        viewModel= ViewModelProvider(this,viewModelFactory).get(MainViewModel::class.java)

        setContent {
            Dagger_2RetrofitTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val text= remember{ mutableStateOf("") }


                    Greeting(
                        name = text.value,
                        modifier = Modifier.padding(innerPadding)
                    )

                    viewModel.productsLiveData.observe(this){
                        text.value=it.joinToString { x-> x.title + "\n\n" }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Dagger_2RetrofitTheme {
        Greeting("Android")
    }
}