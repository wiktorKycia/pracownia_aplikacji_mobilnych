package com.example.poczta_;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final RadioButton pocztowkaRadio = findViewById(R.id.PocztowkaRadio);
        final RadioButton listRadio = findViewById(R.id.ListRadio);
        final RadioButton paczkaRadio = findViewById(R.id.PaczkaRadio);
        final Button cenaButton = findViewById(R.id.SprawdzCeneButton);
        final TextView cenaOutput = findViewById(R.id.CenaOutput);
        final ImageView image = findViewById(R.id.obrazek);

        cenaButton.setOnClickListener(v->{
            if(pocztowkaRadio.isChecked())
            {
                cenaOutput.setText(String.format("Cena: %s zł", 1));
                image.setImageDrawable(AppCompatResources.getDrawable(this, R.drawable.pocztowka));
            }
            else if (listRadio.isChecked())
            {
                cenaOutput.setText(String.format("Cena: %s zł", 1.5));
                image.setImageDrawable(AppCompatResources.getDrawable(this, R.drawable.list));
            }
            else if (paczkaRadio.isChecked())
            {
                cenaOutput.setText(String.format("Cena: %s zł", 10));
                image.setImageDrawable(AppCompatResources.getDrawable(this, R.drawable.paczka));
            }
        });

        final EditText kodInput = findViewById(R.id.KodPocztowyInput);
        final Button zatwierdzButton = findViewById(R.id.ZatwierdzButton);

        zatwierdzButton.setOnClickListener(v -> {
            String kod = kodInput.getText().toString();
            String komunikat = "";

            if (!isOnlyDigits(kod)) {
                komunikat = "Kod pocztowy powinien składać się z samych cyfr";
            } else if (kod.length() != 5) {
                komunikat = "Nieprawidłowa liczba cyfr w kodzie pocztowym";
            } else {
                komunikat = "Dane przesyłki zostały wprowadzone";
            }

            new AlertDialog.Builder(this)
                    .setTitle("Informacja")
                    .setMessage(komunikat)
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    private boolean isOnlyDigits(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}