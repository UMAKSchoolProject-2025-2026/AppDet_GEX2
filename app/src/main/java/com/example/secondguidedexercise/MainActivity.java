package com.example.secondguidedexercise;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    EditText name;
    Button click;
    Snackbar snackbar;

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

        name = findViewById(R.id.etNameGE2);
        click = findViewById(R.id.btnClickGE2);
        showResult();
    }

    public void showResult(){
        click.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               Toast.makeText(getApplicationContext(),
                       "Hello " + name.getText().toString() + "! \nWelcome to Android Development!",
                       Toast.LENGTH_SHORT).show();

               /*

               view = toast.getView();                                          // removed
               view.getBackground().setColorFilter(Color.GREEN, PorterDuff.Mode.SRC_IN); // removed
               toast.setGravity(Gravity.CENTER, 0, 0);                         // removed



               Unfortunately, Microsoft removed or restricted most customization with toast due to abuse.
               I remember back then when I was a kid I'd install a sketchy app and the following minutes, hours, or days
               Popups will appear, saying I have a virus or showing 18+ content. back then I just summed it up as I have virus
               Now seeing the behind the scenes of App Development, and learning the history, It turns out it was an app running in the background
               Showing Toasts customized to look like official notification
               Thus, Microsoft removed the customization features
               And I cant complete the complete guided exercise because of it.
               */
           }
        });
    }
}