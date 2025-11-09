package com.vieir4ndo.cambiocalc;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.vieir4ndo.cambiocalc.adapters.HistoricoAdapter;
import com.vieir4ndo.cambiocalc.models.Cambio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CambioActivity extends AppCompatActivity {
    private static final String LOG_TAG = "Vieir4ndo";
    private static final String FIREBASE_DB_URL = "https://cambio-calc-default-rtdb.europe-west1.firebasedatabase.app";
    private RecyclerView recyclerView;
    private HistoricoAdapter adapter;
    private DatabaseReference mDatabase;
    private ValueEventListener mHistoricoListener;
    private final List<Cambio> historicoList = new ArrayList<>();
    private TextView textViewEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambio);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        textViewEmpty = findViewById(R.id.textViewEmpty);
        mDatabase = FirebaseDatabase.getInstance(FIREBASE_DB_URL).getReference("cambios");

        setupRecyclerView();

        fetchHistoricoFromFirebase();
    }

    private void setupRecyclerView() {
        recyclerView = findViewById(R.id.recyclerViewHistorico);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HistoricoAdapter(historicoList);
        recyclerView.setAdapter(adapter);
    }

    private void fetchHistoricoFromFirebase() {
        mHistoricoListener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                historicoList.clear();

                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Cambio cambio = snapshot.getValue(Cambio.class);
                    if (cambio != null) {
                        historicoList.add(cambio);
                    }
                }

                if (historicoList.isEmpty()) {
                    textViewEmpty.setVisibility(TextView.VISIBLE);
                    recyclerView.setVisibility(RecyclerView.GONE);
                } else {
                    textViewEmpty.setVisibility(TextView.GONE);
                    recyclerView.setVisibility(RecyclerView.VISIBLE);
                    Collections.reverse(historicoList);
                    adapter.notifyDataSetChanged();
                    Log.i(LOG_TAG, getString(R.string.logHistoryLoaded) + historicoList.size());
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.w(LOG_TAG, getString(R.string.logFailedToLoadHistory), databaseError.toException());
                Toast.makeText(CambioActivity.this, R.string.toastFailedToLoadHistory, Toast.LENGTH_SHORT).show();
            }
        };

        mDatabase.addValueEventListener(mHistoricoListener);
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (mHistoricoListener != null) {
            mDatabase.removeEventListener(mHistoricoListener);
        }
    }
}
