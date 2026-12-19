package com.studentcounter.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {
    private EditText nameInput;
    private EditText sectionInput;
    private TextView message;
    private Button saveButton;
    private StudentStore store;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        nameInput = findViewById(R.id.nameInput);
        sectionInput = findViewById(R.id.sectionInput);
        message = findViewById(R.id.message);
        saveButton = findViewById(R.id.saveButton);
        store = new StudentStore();

        // Save dabane par pehle fields check hoti hain.
        saveButton.setOnClickListener(view -> saveStudent());
        findViewById(R.id.viewButton).setOnClickListener(view ->
            startActivity(new Intent(this, StudentsActivity.class)));
    }

    private void saveStudent() {
        String name = nameInput.getText().toString().trim();
        String section = sectionInput.getText().toString().trim();
        if (name.isEmpty() || section.isEmpty()) {
            message.setText("Enter student name and section.");
            return;
        }

        // Request ke dauran button band rakhein taa ke double save na ho.
        saveButton.setEnabled(false);
        message.setText("Saving...");
        store.saveStudent(name, section).addOnSuccessListener(this, id -> {
            message.setText("Saved " + id);
            nameInput.setText("");
            sectionInput.setText("");
        }).addOnFailureListener(this, error -> {
            Log.e("StudentSave", "Student could not be saved", error);
            String reason = error.getLocalizedMessage();
            message.setText(reason == null ? "Could not save student." : "Could not save: " + reason);
        }).addOnCompleteListener(this, task -> saveButton.setEnabled(true));
    }
}
