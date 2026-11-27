# Android-Addition-App
Application: Addition of Two Numbers


Objective: To develop an Android application that accepts two numbers, adds them, and displays the summation in
a result text box.


Software Requirements
• Android Studio
• Java programming language
• XML layout
• Android Emulator or Android phone


Procedure
1. Open Android Studio and create a new Empty Views Activity project.
2. Select Java as the language.
3. Open app/src/main/res/layout/activity_main.xml and replace its contents with the XML code below.
4. Open MainActivity.java and replace its contents with the Java code below.
5. If your package name is different, change the first line of MainActivity.java to match your package.

Code:
activity_main.xml
```
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
 android:layout_width="match_parent"
 android:layout_height="match_parent"
 android:orientation="vertical"
 android:gravity="center"
 android:padding="24dp">
 <TextView
 android:layout_width="wrap_content"
 android:layout_height="wrap_content"
 android:text="Addition of Two Numbers"
 android:textSize="24sp"
 android:textStyle="bold"
 android:layout_marginBottom="24dp" />
 <EditText
 android:id="@+id/number1"
 android:layout_width="match_parent"
 android:layout_height="wrap_content"
 android:hint="Enter first number"
 android:inputType="numberDecimal|numberSigned" />
 <EditText
 android:id="@+id/number2"
 android:layout_width="match_parent"
 android:layout_height="wrap_content"
 android:hint="Enter second number"
 android:inputType="numberDecimal|numberSigned" />
 <Button
 android:id="@+id/addButton"
 android:layout_width="match_parent"
 android:layout_height="wrap_content"
 android:text="ADD"
 android:layout_marginTop="16dp" />
 <EditText
 android:id="@+id/result"
 android:layout_width="match_parent"
 android:layout_height="wrap_content"
 android:hint="Summation result"
 android:focusable="false"
 android:clickable="false"
 android:inputType="none"
 android:layout_marginTop="16dp" />
</LinearLayout>
```
MainActivity.java
```
package com.example.additionapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText number1, number2, result;
    Button addButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        result = findViewById(R.id.result);
        addButton = findViewById(R.id.addButton);

        addButton.setOnClickListener(v -> {
            String a = number1.getText().toString();
            String b = number2.getText().toString();

            if (a.isEmpty() || b.isEmpty()) {
                Toast.makeText(this, "Enter both numbers",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            double sum = Double.parseDouble(a) +
                         Double.parseDouble(b);

            result.setText(String.valueOf(sum));
        });
    }
}
```


Sample Output
Input 1: 25
Input 2: 15
After clicking ADD, the result box displays: 40.0


Result
Thus, the Android application for addition of two numbers was created and executed successfully







