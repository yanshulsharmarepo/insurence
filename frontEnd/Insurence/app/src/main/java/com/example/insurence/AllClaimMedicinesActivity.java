package com.example.insurence;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AllClaimMedicinesActivity extends AppCompatActivity {

    private ListView medicinesListView;
    private String token;
    private int claimId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_claim_medicines);

        medicinesListView = findViewById(R.id.medicinesListView);

        // Retrieve token and claimId from Intent
        token = getIntent().getStringExtra("TOKEN");
        claimId = getIntent().getIntExtra("CLAIM_ID", 0);

        if (token != null && claimId != 0) {
            getAllClaimMedicines(token, claimId);
        }
    }

    private void getAllClaimMedicines(String token, int claimId) {
        ApiService apiService = RetrofitClient.getInstance().create(ApiService.class);
        ClaimsMedicinesRequest request = new ClaimsMedicinesRequest(token, claimId);

        Call<ClaimsMedicinesResponse> call = apiService.getAllClaimsMedicinesInsurance(request);
        call.enqueue(new Callback<ClaimsMedicinesResponse>() {
            @Override
            public void onResponse(Call<ClaimsMedicinesResponse> call, Response<ClaimsMedicinesResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<ClaimsMedicinesResponse.ClaimMedicine> medicines = response.body().getClaims();
                    if(medicines !=null) {
                        MedicinesAdapter adapter = new MedicinesAdapter(AllClaimMedicinesActivity.this, medicines, getIntent().getStringExtra("TOKEN"));
                        medicinesListView.setAdapter(adapter);
                    }
//                    MedicinesAdapter adapter = new MedicinesAdapter(AllClaimMedicinesActivity.this, medicines, getIntent().getStringExtra("TOKEN"));
//                    medicinesListView.setAdapter(adapter);
                } else {
                    Toast.makeText(AllClaimMedicinesActivity.this, "No medicines found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ClaimsMedicinesResponse> call, Throwable t) {
                Toast.makeText(AllClaimMedicinesActivity.this, "Network error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
