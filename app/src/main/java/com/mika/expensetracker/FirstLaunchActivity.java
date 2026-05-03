package com.mika.expensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mika.expensetracker.controller.UserController;
import com.mika.expensetracker.utility.Misc;

public class FirstLaunchActivity extends AppCompatActivity {

    Button enterUsernameBtn;
    EditText inputUsername;
    UserController userController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_first_launch);

        enterUsernameBtn = findViewById(R.id.enter_username);
        this.userController = new UserController(this);
        this.inputUsername = findViewById(R.id.input_username);

        if (userController.userExists()){
            startMain();
            Misc.alertUser("Welcome !", this);
            finish();
        }

        enterUsernameBtn.setOnClickListener(v -> {
            String username = inputUsername.getText().toString();
            if (!userController.newUser(username)){
                Misc.alertUser("Err can't add user", this);
                return;
            }
            startMain();
            finish();
        });
    }

    private void startMain(){
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
    private void alertUser(String string){
        Toast.makeText(this, string, Toast.LENGTH_SHORT).show();
    }

}