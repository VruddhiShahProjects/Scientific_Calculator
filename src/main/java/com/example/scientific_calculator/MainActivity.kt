import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.scientific_calculator.R
import kotlin.math.*

class MainActivity : AppCompatActivity() {

    lateinit var tvSec: TextView
    lateinit var tvMain: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvSec = findViewById(R.id.idTVSecondary)
        tvMain = findViewById(R.id.idTVprimary)

        val buttons = mapOf(
            R.id.b1 to "1", R.id.b2 to "2", R.id.b3 to "3", R.id.b4 to "4", R.id.b5 to "5",
            R.id.b6 to "6", R.id.b7 to "7", R.id.b8 to "8", R.id.b9 to "9", R.id.b0 to "0",
            R.id.bdot to ".", R.id.bplus to "+", R.id.bdiv to "/", R.id.bbrac1 to "(", R.id.bbrac2 to ")",
            R.id.bsin to "sin", R.id.bcos to "cos", R.id.btan to "tan", R.id.blog to "log", R.id.bln to "ln",
            R.id.bfact to "!", R.id.bsquare to "^2", R.id.bsqrt to "sqrt", R.id.binv to "^(-1)",
            R.id.bpi to "π", R.id.bmul to "*", R.id.bminus to "-", R.id.bequal to "=", R.id.bac to "AC", R.id.bc to "C"
        )

        buttons.forEach { (buttonId, value) ->
            findViewById<Button>(buttonId).setOnClickListener {
                handleButtonClick(value)
            }
        }
    }

    private fun handleButtonClick(value: String) {
        when (value) {
            "AC" -> clearAll()
            "C" -> clearLast()
            "=" -> evaluateExpression()
            else -> appendToTextView(value)
        }
    }

    private fun clearAll() {
        tvMain.text = ""
        tvSec.text = ""
    }

    private fun clearLast() {
        var str: String = tvMain.text.toString()
        if (str.isNotEmpty()) {
            str = str.substring(0, str.length - 1)
            tvMain.text = str
        }
    }

    private fun appendToTextView(value: String) {
        tvMain.text = "${tvMain.text}$value"
    }

    private fun evaluateExpression() {
        val expression = tvMain.text.toString()
        try {
            val result = evaluate(expression)
            tvMain.text = result.toString()
            tvSec.text = expression
        } catch (e: RuntimeException) {
            Toast.makeText(this, "Error in expression", Toast.LENGTH_SHORT).show()
        }
    }

    private fun evaluate(expression: String): Double {
        // Your existing evaluation logic
        // ...
        // Just a placeholder for demonstration
        return expression.length.toDouble()
    }
}
