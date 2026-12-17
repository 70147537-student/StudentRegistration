package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private EditText etStudentName, etSection;
    private Button btnSaveStudent, btnViewStudents;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etStudentName = findViewById(R.id.etStudentName);
        etSection = findViewById(R.id.etSection);
        btnSaveStudent = findViewById(R.id.btnSaveStudent);
        btnViewStudents = findViewById(R.id.btnViewStudents);

        db = FirebaseFirestore.getInstance();

        btnSaveStudent.setOnClickListener(v -> saveStudent());

        btnViewStudents.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StudentListActivity.class);
            startActivity(intent);
        });
    }

    private void saveStudent() {
        String name = etStudentName.getText().toString().trim();
        String section = etSection.getText().toString().trim();

        // Validation: dono fields khali na hon
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(section)) {
            Toast.makeText(this, "Please fill in both Student Name and Section", Toast.LENGTH_SHORT).show();
            return;
        }

        // Double click se bachne ke liye button band karein
        btnSaveStudent.setEnabled(false);

        DocumentReference counterRef = db.collection("counters").document("students");

        db.runTransaction(transaction -> {
            DocumentSnapshot counterSnapshot = transaction.get(counterRef);
            long next = 1L;
            if (counterSnapshot.exists()) {
                Long currentNext = counterSnapshot.getLong("next");
                if (currentNext != null) {
                    next = currentNext;
                }
            }

            String docId = String.format(Locale.US, "Student-%02d", next);
            DocumentReference studentRef = db.collection("students").document(docId);

            Map<String, Object> studentData = new HashMap<>();
            studentData.put("name", name);
            studentData.put("section", section);
            studentData.put("number", next);
            studentData.put("createdAt", FieldValue.serverTimestamp());

            Map<String, Object> counterData = new HashMap<>();
            counterData.put("next", next + 1);

            transaction.set(studentRef, studentData);
            // set() counter document na ho to bana deta hai
            transaction.set(counterRef, counterData);

            return docId;
        }).addOnSuccessListener(docId -> {
            btnSaveStudent.setEnabled(true);
            etStudentName.setText("");
            etSection.setText("");
            Toast.makeText(MainActivity.this, "Saved as " + docId, Toast.LENGTH_SHORT).show();
        }).addOnFailureListener(e -> {
            btnSaveStudent.setEnabled(true);
            Toast.makeText(MainActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        });
    }
}