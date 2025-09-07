package com.example.hospitals;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class CreateClaimActivity extends AppCompatActivity {

    private static final String BASE_URL = "http://localhost:5000";  // Replace with your server URL

    EditText policyNumberEditText;
    AutoCompleteTextView insuranceCompanyIdEditText;
    EditText userIdEditText;
    Button createClaimButton;
    List<Insurence> insuranceCompaniesList;
    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_claim);

        String token = getIntent().getStringExtra("TOKEN");
        String hospital_id = getIntent().getStringExtra("HOSPITAL_ID");

        userIdEditText = findViewById(R.id.userIdEditText);
        insuranceCompanyIdEditText = findViewById(R.id.insuranceCompanyIdEditText);
        policyNumberEditText = findViewById(R.id.policyNumberEditText);

        createClaimButton = findViewById(R.id.createClaimButton);
        createClaimButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userId = userIdEditText.getText().toString();
                String insuranceCompanyId = insuranceCompanyIdEditText.getText().toString();
                String policyNumber = policyNumberEditText.getText().toString();

                // Check if input fields are not empty
                if (!userId.isEmpty() && !insuranceCompanyId.isEmpty() && !policyNumber.isEmpty()) {
                    crreateClaim(userId, insuranceCompanyId,policyNumber);
                } else {
                    Toast.makeText(CreateClaimActivity.this, "Please enter all details", Toast.LENGTH_SHORT).show();
                }
            }
        });


        insuranceCompanyIdEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
                String query = charSequence.toString();
                if (query.length() > 2) {
                    searchInsuranceCompanies(query);  // Call API to search for insurance companies
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {}
        });


        // Initialize Retrofit

    }

    private void searchInsuranceCompanies(String query) {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);

        // Call the API to search for insurance companies based on the query
        Call<List<Insurence>> call = apiService.searchInsuranceCompanies(query);
        call.enqueue(new Callback<List<Insurence>>() {
            @Override
            public void onResponse(Call<List<Insurence>> call, Response<List<Insurence>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    insuranceCompaniesList = response.body();
                    // Check if medicines list is not null and update the adapter
                    String[] companyNames = new String[insuranceCompaniesList.size()];
                    for (int i = 0; i < insuranceCompaniesList.size(); i++) {
                        companyNames[i] = insuranceCompaniesList.get(i).getName();
                    }

                    System.out.println("companyNamescompanyNames"+companyNames);
                    // Use an ArrayAdapter to display the suggestions
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            CreateClaimActivity.this, android.R.layout.simple_dropdown_item_1line, companyNames);

                    // Set the adapter for the AutoCompleteTextView
                    insuranceCompanyIdEditText.setAdapter(adapter);
                } else {
                    Toast.makeText(CreateClaimActivity.this, "No insurance companies found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Insurence>> call, Throwable t) {

            }
        });
    }


    private void crreateClaim(String userId, String insuranceCompanyId, String policyNumber) {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        String token = getIntent().getStringExtra("TOKEN");
        String hospital_id = getIntent().getStringExtra("HOSPITAL_ID");
        int selectedCompanyId = getSelectedInsuranceCompanyId(insuranceCompanyId);

        Call<ClaimResponse> call = apiService.createClaim(new ClaimRequest(token, policyNumber, selectedCompanyId, Long.parseLong(userId)));

        call.enqueue(new Callback<ClaimResponse>() {
            @Override
            public void onResponse(Call<ClaimResponse> call, Response<ClaimResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    // Redirect to ClaimsActivity on success
                    Intent intent = new Intent(CreateClaimActivity.this, ClaimsActivity.class);
                    String token = getIntent().getStringExtra("TOKEN");
                    String hospital_id = getIntent().getStringExtra("HOSPITAL_ID");

                    intent.putExtra("TOKEN",token);
                    intent.putExtra("HOSPITAL_ID",hospital_id);

                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(CreateClaimActivity.this, "Adding Claim failed", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ClaimResponse> call, Throwable t) {
                Toast.makeText(CreateClaimActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private int getSelectedInsuranceCompanyId(String selectedCompanyName) {
        for (Insurence company : insuranceCompaniesList) {
            if (company.getName().equals(selectedCompanyName)) {
                return company.getId();
            }
        }
        return -1;  // Default if no match found
    }

}
