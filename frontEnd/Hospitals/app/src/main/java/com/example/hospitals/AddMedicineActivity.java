package com.example.hospitals;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AddMedicineActivity extends AppCompatActivity {

    private EditText medicineIdEditText, priceEditText, claimsIdEditText;
    private Button addMedicineButton;
    private RecyclerView medicineResultsRecyclerView;
    private RecyclerView medicineSearchResultsRecyclerView;
    private MedicineAdapter medicineAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_medicine);

        Intent intent = getIntent();
        int claimId = intent.getIntExtra("CLAIM_ID", -1);
        String token = intent.getStringExtra("TOKEN");
        String MEDICINE_NAME = intent.getStringExtra("MEDICINE_NAME");
        String MEDICINE_ID = intent.getStringExtra("MEDICINE_ID");

        String HOSPITAL_NAME = intent.getStringExtra("HOSPITAL_NAME");
        String POLICY = intent.getStringExtra("POLICY");
        String CLAIM_STATUS = intent.getStringExtra("CLAIM_STATUS");
        String hospital_id = getIntent().getStringExtra("HOSPITAL_ID");

        medicineIdEditText = findViewById(R.id.medicineIdEditText);
        priceEditText = findViewById(R.id.priceEditText);
//        claimsIdEditText = findViewById(R.id.claimsIdEditText);
        addMedicineButton = findViewById(R.id.addMedicineButton);

        Button addMedicineButton = findViewById(R.id.addMedicineButton);


        medicineIdEditText = findViewById(R.id.medicineIdEditText);
//        medicineSearchResultsRecyclerView = findViewById(R.id.medicineSearchResultsRecyclerView);

        // Set up RecyclerView
        medicineSearchResultsRecyclerView = findViewById(R.id.medicineSearchResultsRecyclerView);
        medicineAdapter = new MedicineAdapter(this, new ArrayList<>(), claimId, token,HOSPITAL_NAME,POLICY,CLAIM_STATUS,hospital_id);
        medicineSearchResultsRecyclerView.setAdapter(medicineAdapter);
        medicineSearchResultsRecyclerView.setLayoutManager(new LinearLayoutManager(this));



        if(MEDICINE_NAME!=null){
            medicineIdEditText.setText(MEDICINE_NAME);
        }
        medicineIdEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
                // No implementation needed here
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int start, int before, int after) {
                // If the text length is at least 3 characters, start searching
                if (charSequence.length() >= 3) {
                    fetchMedicines(charSequence.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                // No implementation needed here
            }
        });





        addMedicineButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                int medicineId = Integer.parseInt(medicineIdEditText.getText().toString());
                double price = Double.parseDouble(priceEditText.getText().toString());

                Intent intent = getIntent();
                int claimId = intent.getIntExtra("CLAIM_ID", -1);
                String token = intent.getStringExtra("TOKEN");
                String MEDICINE_ID = intent.getStringExtra("MEDICINE_ID");
                System.out.println("MEDICINE_IDMEDICINE_IDMEDICINE_ID"+MEDICINE_ID);
                int claimsId = claimId;
             // Assume this token is obtained from login

                addMedicine(token, Integer.parseInt(MEDICINE_ID), price, claimsId);
            }
        });
    }

    private void addMedicine(String token, int medicineId, double price, int claimsId) {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        AddMedicineRequest addMedicineRequest = new AddMedicineRequest(token, medicineId, price, claimsId);

        Call<AddMedicineResponse> call = apiService.addMedicine(addMedicineRequest);

        call.enqueue(new Callback<AddMedicineResponse>() {
            @Override
            public void onResponse(Call<AddMedicineResponse> call, Response<AddMedicineResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(AddMedicineActivity.this, "Medicine added successfully!", Toast.LENGTH_SHORT).show();
                    Intent addClaimIntent = new Intent(AddMedicineActivity.this, ClaimDetailsActivity.class);
                    Intent intent = getIntent();
                    int claimId = intent.getIntExtra("CLAIM_ID", -1);
                    String token = intent.getStringExtra("TOKEN");
                    String hospital_id = getIntent().getStringExtra("HOSPITAL_ID");
                    addClaimIntent.putExtra("CLAIM_ID", claimId);
                    addClaimIntent.putExtra("TOKEN", token);
                    String HOSPITAL_NAME = intent.getStringExtra("HOSPITAL_NAME");
                    String POLICY = intent.getStringExtra("POLICY");
                    String CLAIM_STATUS = intent.getStringExtra("CLAIM_STATUS");

                    addClaimIntent.putExtra("CLAIM_STATUS", CLAIM_STATUS);
                    addClaimIntent.putExtra("POLICY", POLICY);
                    addClaimIntent.putExtra("HOSPITAL_NAME", HOSPITAL_NAME);
                    intent.putExtra("HOSPITAL_ID", hospital_id);
                    startActivity(addClaimIntent);

                } else {
                    Toast.makeText(AddMedicineActivity.this, "Failed to add medicine", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<AddMedicineResponse> call, Throwable t) {
                Toast.makeText(AddMedicineActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void fetchMedicines(String query) {
        // Make the API call to get medicines based on the query (replace with your actual API call)
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<List<Medicine>> call = apiService.searchMedicines(query);

        call.enqueue(new Callback<List<Medicine>>() {
            @Override
            public void onResponse(Call<List<Medicine>> call, Response<List<Medicine>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Show the results in RecyclerView
//                    List<Medicine> medicines = response.body();

                    if (response.isSuccessful() && response.body() != null) {
                        List<Medicine> medicines = response.body();
                        // Check if medicines list is not null and update the adapter
                        if (medicineAdapter != null) {
                            medicineAdapter.updateList(medicines);
                            medicineSearchResultsRecyclerView.setVisibility(View.VISIBLE); // Show RecyclerView when data is available
                        }
                    } else {
                        medicineSearchResultsRecyclerView.setVisibility(View.GONE); // Optionally hide RecyclerView if no data
                    }

                } else {
//                    Toast.makeText(AddMedicineActivity.this, "Failed to fetch medicines", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Medicine>> call, Throwable t) {
//                Toast.makeText(AddMedicineActivity.this, "Network request failed", Toast.LENGTH_SHORT).show();
            }
        });
    }

}


