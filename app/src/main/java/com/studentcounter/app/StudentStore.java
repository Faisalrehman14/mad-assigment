package com.studentcounter.app;

import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

// Firestore mein student save aur read karne ka kaam yahan hota hai.
public class StudentStore {
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private final CollectionReference students = db.collection("students");
    private final DocumentReference counter = db.collection("counters").document("students");

    public Task<String> saveStudent(String name, String section) {
        // Transaction mein record aur counter aik saath save hote hain.
        return db.runTransaction(transaction -> {
            Long lastNumber = transaction.get(counter).getLong("lastNumber");
            long number = lastNumber == null ? 1 : lastNumber + 1;
            String id = String.format(Locale.US, "Student-%02d", number);

            Map<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);
            student.put("number", number);
            transaction.set(students.document(id), student);

            Map<String, Object> count = new HashMap<>();
            count.put("lastNumber", number);
            transaction.set(counter, count);
            return id;
        });
    }

    // Number ke hisaab se students ki list mangwate hain.
    public Task<QuerySnapshot> getStudents() {
        return students.orderBy("number", Query.Direction.ASCENDING).get();
    }
}
