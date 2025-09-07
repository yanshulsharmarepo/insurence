package com.example.hospitals;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ClaimDetailsActivity extends AppCompatActivity {

    private ListView claimsListView;
    private ClaimsMedicineAdapter claimsAdapter;
    private int claimId;
    private String token;
    private TextView claimStatusTextView;
    private TextView hospitalNameTextView;
    private TextView policyTextView;
    private Button addDataButton;  // Declare the button
    private Button approveButton;  // Declare the button
    private Button rejectButton;  // Declare the button

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_claim_details);

        // Initialize views
        claimsListView = findViewById(R.id.claimsListView);
        claimStatusTextView = findViewById(R.id.claimStatusTextView);
        hospitalNameTextView = findViewById(R.id.hospitalNameTextView);
        policyTextView = findViewById(R.id.policyTextView);
        addDataButton = findViewById(R.id.addDataButton);
        approveButton = findViewById(R.id.approveButton);
        rejectButton = findViewById(R.id.rejectButton);
        Intent intent = getIntent();

        token = intent.getStringExtra("TOKEN");
        int CLAIM_ID = intent.getIntExtra("CLAIM_ID", -1);
        String hospital_id = getIntent().getStringExtra("HOSPITAL_ID");

        // Initialize adapter
        claimsAdapter = new ClaimsMedicineAdapter(this, new ArrayList<>(),token,CLAIM_ID,hospital_id);
        claimsListView.setAdapter(claimsAdapter);

        // Retrieve data from Intent
        claimId = intent.getIntExtra("CLAIM_ID", -1);

        if (claimId == -1 || token == null) {
            Toast.makeText(this, "Invalid claim data", Toast.LENGTH_SHORT).show();
            return;
        }

        // Fetch claim details from the server
        fetchClaimDetails(claimId, token);

        addDataButton.setOnClickListener(v -> {
            Toast.makeText(ClaimDetailsActivity.this, "Adding new claim data...", Toast.LENGTH_SHORT).show();
            // For example, open an AddClaimActivity to add new claim data
            Intent addClaimIntent = new Intent(ClaimDetailsActivity.this, AddMedicineActivity.class);
            addClaimIntent.putExtra("CLAIM_ID", claimId);
            addClaimIntent.putExtra("TOKEN", token);
            String HOSPITAL_NAME = intent.getStringExtra("HOSPITAL_NAME");
            String POLICY = intent.getStringExtra("POLICY");
            String CLAIM_STATUS = intent.getStringExtra("CLAIM_STATUS");

            addClaimIntent.putExtra("CLAIM_STATUS", CLAIM_STATUS);
            addClaimIntent.putExtra("POLICY", POLICY);
            addClaimIntent.putExtra("HOSPITAL_NAME", HOSPITAL_NAME);



            startActivity(addClaimIntent);
        });

        approveButton.setOnClickListener(v -> {
            // For example, open an AddClaimActivity to add new claim data
            // claimId  token
            String status = "approved";
            UpdateClaimRequest request = new UpdateClaimRequest(token, claimId,status);

            ApiService apiService = ApiClient.getClient().create(ApiService.class);
            Call<UpdateResponseMessage> call = apiService.update_claimns(request);

            call.enqueue(new Callback<UpdateResponseMessage>() {
                @Override
                public void onResponse(Call<UpdateResponseMessage> call, Response<UpdateResponseMessage> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        System.out.println(response.body()+"ddddddd"+token+ claimId+status);
                        Toast.makeText(ClaimDetailsActivity.this, "Update", Toast.LENGTH_SHORT).show();

                    } else {
                        Toast.makeText(ClaimDetailsActivity.this, "Error in response", Toast.LENGTH_SHORT).show();
                    }
                    fetchClaimDetails(claimId, token);
                }

                @Override
                public void onFailure(Call<UpdateResponseMessage> call, Throwable t) {
                    Toast.makeText(ClaimDetailsActivity.this, "Network request failed", Toast.LENGTH_SHORT).show();
                }
            });


        });

        rejectButton.setOnClickListener(v -> {
            // claimId  token
            String status = "denied";
            UpdateClaimRequest request = new UpdateClaimRequest(token, claimId,status);
            ApiService apiService = ApiClient.getClient().create(ApiService.class);
            Call<UpdateResponseMessage> call = apiService.update_claimns(request);
            call.enqueue(new Callback<UpdateResponseMessage>() {
                @Override
                public void onResponse(Call<UpdateResponseMessage> call, Response<UpdateResponseMessage> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        Toast.makeText(ClaimDetailsActivity.this, "Update", Toast.LENGTH_SHORT).show();
                        fetchClaimDetails(claimId, token);
                    } else {
                        Toast.makeText(ClaimDetailsActivity.this, "Error in response", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<UpdateResponseMessage> call, Throwable t) {
                    Toast.makeText(ClaimDetailsActivity.this, "Network request failed", Toast.LENGTH_SHORT).show();
                }
            });

        });
    }

    private void fetchClaimDetails(int claimId, String token) {
        // Create request body
        GetClaimRequest request = new GetClaimRequest(token, claimId);

        // Make the API call using Retrofit
        ApiClient RetrofitClient;
//        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
//       / Call<ClaimMedicineResponse> call = apiService.getClaimsMedicine(request);
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<ClaimMedicineResponse> call = apiService.getClaimsMedicine(request);

        call.enqueue(new Callback<ClaimMedicineResponse>() {
            @Override
            public void onResponse(Call<ClaimMedicineResponse> call, Response<ClaimMedicineResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ClaimMedicineResponse claimMedicineResponse = response.body();
                    if (claimMedicineResponse.isSuccess()) {
                        // Update UI with claim data
                        List<ClaimMedicines> claims = claimMedicineResponse.getClaims();
                        System.out.println(claims);
                        if(claims !=null){
                            claimsAdapter.updateClaimsList(claims);
                            ClaimMedicines firstClaim = claims.get(0);  // Assuming first claim
                            Intent intent = getIntent();

                            /*
                            *
                            *             intent.putExtra("CLAIM_ID", currentClaim.getClaimsId());
            intent.putExtra("CLAIM_STATUS", currentClaim.getClaimStatus());
            intent.putExtra("HOSPITAL_NAME", currentClaim.getHospitalName());
            intent.putExtra("POLICY", currentClaim.getPolicy());
            intent.putExtra("TOKEN", this.token);*/
                            String HOSPITAL_NAME = intent.getStringExtra("HOSPITAL_NAME");
                            String POLICY = intent.getStringExtra("POLICY");
                            String CLAIM_STATUS = intent.getStringExtra("CLAIM_STATUS");

                            claimStatusTextView.setText("CLAIM STATUS: "+CLAIM_STATUS);
                            hospitalNameTextView.setText("HOSPITAL NAME: "+HOSPITAL_NAME);
                            policyTextView.setText("POLICY NO: "+POLICY);
                        }
                        else {
                            Intent intent = getIntent();
                            String HOSPITAL_NAME = intent.getStringExtra("HOSPITAL_NAME");
                            String POLICY = intent.getStringExtra("POLICY");
                            String CLAIM_STATUS = intent.getStringExtra("CLAIM_STATUS");

                            claimStatusTextView.setText("CLAIM STATUS: "+CLAIM_STATUS);
                            hospitalNameTextView.setText("HOSPITAL NAME: "+HOSPITAL_NAME);
                            policyTextView.setText("POLICY NO: "+POLICY);
                        }

                        // Optionally, show data in TextViews for primary claim info

                    } else {
                        Toast.makeText(ClaimDetailsActivity.this, "Failed to fetch claim details", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(ClaimDetailsActivity.this, "Error in response", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ClaimMedicineResponse> call, Throwable t) {
                Toast.makeText(ClaimDetailsActivity.this, "Network request failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
