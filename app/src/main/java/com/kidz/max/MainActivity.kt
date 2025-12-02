package com.kidz.max



import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import kotlinx.coroutines.delay
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        fakeLoadingAndShowWarning("Похоже что возникла ошибка при загрузке приложения. Попробуйте перезапустить его. Если проблема не исчезнет, обратитесь в поддержку.")
    }

    private fun fakeLoadingAndShowWarning(message: String) {
        CoroutineScope(Dispatchers.Main).launch {
            delay(7500)
            showWarning(message)
        }
    }


    private fun showWarning(message: String) {

        AlertDialog.Builder(this)
            .setTitle("Что-то пошло не так")
            .setMessage(message)
            .setPositiveButton("Написать в поддержку") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}