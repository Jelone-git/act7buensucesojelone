package com.example.act7buensucesojelone;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {


    private EditText courseNameEdt, courseDurationEdt, courseDescriptionEdt, courseTracksEdt;
    private Button addCourseBtn;
    private DBHandler dbHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        courseNameEdt = findViewById(R.id.idEdtCourseName);
        courseDurationEdt = findViewById(R.id.idEdtCourseDuration);
        courseDescriptionEdt = findViewById(R.id.idEdtCourseDescription);
        courseTracksEdt = findViewById(R.id.idEdtCourseTracks);
        addCourseBtn = findViewById(R.id.idBtnAddCourse);


        dbHandler = new DBHandler(MainActivity.this);


        addCourseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                String name = courseNameEdt.getText().toString();
                String duration = courseDurationEdt.getText().toString();
                String description = courseDescriptionEdt.getText().toString();
                String tracks = courseTracksEdt.getText().toString();


                if (name.isEmpty() || duration.isEmpty() || description.isEmpty() || tracks.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }


                dbHandler.addNewCourse(name, duration, description, tracks);


                Toast.makeText(MainActivity.this, "Course Added Successfully!", Toast.LENGTH_SHORT).show();


                courseNameEdt.setText("");
                courseDurationEdt.setText("");
                courseDescriptionEdt.setText("");
                courseTracksEdt.setText("");
            }
        });
    }
}