package com.example.hospitals;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UpdateMedicineActivity extends AppCompatActivity {

    private EditText medicineIdEditText, priceEditText, claimsIdEditText, idEditText;
    private Button updateMedicineButton;
    private RecyclerView medicineSearchResultsUpdateRecyclerView;
    private MedicineUpdateAdapter medicineAdapter;
    int ID;
    int claimsId;
    String TOKEN;
    String MEDICINE_NAME;
    int MEDICINE_ID;
    int PRICE;
    String hospital_id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_medicine);

        Intent intent = getIntent();
         ID = intent.getIntExtra("ID", -1);
         claimsId = Integer.parseInt(intent.getStringExtra("CLAIM_ID"));
         TOKEN = intent.getStringExtra("TOKEN");
         MEDICINE_NAME = intent.getStringExtra("MEDICINE_NAME");
//        Integer getPrice = Integer.parseInt(intent.getStringExtra("price"));
        MEDICINE_ID = Integer.parseInt(intent.getStringExtra("MEDICINE_ID"));
        hospital_id = intent.getStringExtra("HOSPITAL_ID");
//        int PRICE = Integer.parseInt(intent.getStringExtra("PRICE"));
        PRICE = 0;
        if(intent.getStringExtra("PRICE") != null){
            double parsedDouble = Double.parseDouble(intent.getStringExtra("PRICE")); // Step 1
            PRICE = (int) parsedDouble;
        }

/*
*
*
*   Intent intent = new Intent(context, UpdateMedicineActivity.class);
            intent.putExtra("MEDICINE_NAME", medicine.getMedicine_name());
            intent.putExtra("MEDICINE_ID",  String.valueOf(medicine.getMedicine_id()));
            intent.putExtra("CLAIM_ID", this.claimId);
            intent.putExtra("TOKEN", this.token);
            intent.putExtra("ID", this.id);
*/
        System.out.println("MEDICINE_IDMEDICINE_IDMEDICINE_ID"+ID+" "+claimsId+" "+TOKEN+" "+MEDICINE_NAME+" "+" "+MEDICINE_ID);

//        addClaimIntent.putExtra("ID", clickedClaim.getId());
//        addClaimIntent.putExtra("TOKEN", token);
//        addClaimIntent.putExtra("MedicineName", currentClaim.getMedicineName());
//        addClaimIntent.putExtra("price", String.valueOf(currentClaim.getPrice()));
//        addClaimIntent.putExtra("CLAIM_ID", String.valueOf(this.CLAIM_ID));


        medicineIdEditText = findViewById(R.id.medicineIdEditText);
        priceEditText = findViewById(R.id.priceEditText);
        priceEditText.setText(String.valueOf(PRICE));
        medicineIdEditText.setText(MEDICINE_NAME);

//        claimsIdEditText = findViewById(R.id.claimsIdEditText);
//        idEditText = findViewById(R.id.idEditText);
        updateMedicineButton = findViewById(R.id.updateMedicineButton);

        medicineSearchResultsUpdateRecyclerView = findViewById(R.id.medicineSearchResultsUpdateRecyclerView);
        medicineAdapter = new MedicineUpdateAdapter(this, new ArrayList<>(), claimsId, TOKEN,ID,MEDICINE_ID,MEDICINE_NAME,hospital_id);
        medicineSearchResultsUpdateRecyclerView.setAdapter(medicineAdapter);
        medicineSearchResultsUpdateRecyclerView.setLayoutManager(new LinearLayoutManager(this));



//        if(MEDICINE_NAME!=null){
//            medicineIdEditText.setText(MEDICINE_NAME);
//        }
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



        updateMedicineButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


//                int medicineId = Integer.parseInt(medicineIdEditText.getText().toString());
                double price = Double.parseDouble(priceEditText.getText().toString());
//                int id = Integer.parseInt(idEditText.getText().toString());

                String token = TOKEN; // Assume this token is obtained from login

                updateMedicine(token, MEDICINE_ID, price, claimsId, ID);
            }
        });
    }

    private void updateMedicine(String token, int medicineId, double price, int claimsId, int id) {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        UpdateMedicineRequest updateMedicineRequest = new UpdateMedicineRequest(token, medicineId, price, claimsId, id);

        Call<UpdateMedicineResponse> call = apiService.updateMedicine(updateMedicineRequest);

        call.enqueue(new Callback<UpdateMedicineResponse>() {
            @Override
            public void onResponse(Call<UpdateMedicineResponse> call, Response<UpdateMedicineResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(UpdateMedicineActivity.this, "Medicine updated successfully!", Toast.LENGTH_SHORT).show();

                    Intent addClaimIntent = new Intent(UpdateMedicineActivity.this, ClaimsActivity.class);
                    Intent intent = getIntent();
                    int claimId = intent.getIntExtra("CLAIM_ID", -1);
                    String token = intent.getStringExtra("TOKEN");
                    addClaimIntent.putExtra("CLAIM_ID", claimId);
                    addClaimIntent.putExtra("TOKEN", token);
                    String HOSPITAL_NAME = intent.getStringExtra("HOSPITAL_NAME");
                    String POLICY = intent.getStringExtra("POLICY");
                    String CLAIM_STATUS = intent.getStringExtra("CLAIM_STATUS");

                    addClaimIntent.putExtra("CLAIM_STATUS", CLAIM_STATUS);
                    addClaimIntent.putExtra("POLICY", POLICY);
                    addClaimIntent.putExtra("HOSPITAL_NAME", HOSPITAL_NAME);

                    startActivity(addClaimIntent);

                } else {
                    Toast.makeText(UpdateMedicineActivity.this, "Failed to update medicine", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<UpdateMedicineResponse> call, Throwable t) {
                Toast.makeText(UpdateMedicineActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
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
                            medicineSearchResultsUpdateRecyclerView.setVisibility(View.VISIBLE); // Show RecyclerView when data is available
                        }
                    } else {
                        medicineSearchResultsUpdateRecyclerView.setVisibility(View.GONE); // Optionally hide RecyclerView if no data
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
