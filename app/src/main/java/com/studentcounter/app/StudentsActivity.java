package com.studentcounter.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import com.google.firebase.firestore.DocumentSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentsActivity extends Activity {
    private TextView message;
    private ListView list;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_students);
        message = findViewById(R.id.listMessage);
        list = findViewById(R.id.studentList);
        findViewById(R.id.backButton).setOnClickListener(view -> finish());
        loadStudents();
    }

    private void loadStudents() {
        message.setText("Loading students...");
        new StudentStore().getStudents().addOnSuccessListener(this, result -> {
            List<Map<String, String>> rows = new ArrayList<>();
            for (DocumentSnapshot document : result.getDocuments()) {
                Map<String, String> row = new HashMap<>();
                row.put("id", document.getId());
                row.put("details", document.getString("name") + " · " + document.getString("section"));
                rows.add(row);
            }
            if (rows.isEmpty()) {
                message.setText("No students saved yet.");
                return;
            }
            message.setText("Saved students: " + rows.size());
            // Har record ko XML row mein dikhate hain.
            list.setAdapter(new SimpleAdapter(this, rows, R.layout.student_row,
                new String[]{"id", "details"}, new int[]{R.id.rowId, R.id.rowDetails}));
        }).addOnFailureListener(this, error -> message.setText("Could not load students. Check your connection."));
    }
}
