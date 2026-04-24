package dam_A15046.coolweatherapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.net.URL
import java.io.InputStreamReader
import com.google.gson.Gson
import kotlin.jvm.java


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
private fun WeatherAPI_Call(lat: Float, long : Float ) : WeatherData {
    val reqString = buildString {
        append ("https://api.open-meteo.com/v1/forecast?")
                append ("latitude=${lat}& longitude=${long}&")
                append ("current_weather = true &")
                append ("hourly = temperature_2m, weathercode, pressure_msl, windspeed_10m")
    }
    val str = reqString.toString()
    val url = URL( reqString.toString() ) ;
    url.openStream().use {
        val request = Gson().fromJson(InputStreamReader(it,"UTF-8") ,WeatherData::class.java )
        return request
    }
}
