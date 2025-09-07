package com.example.hospitals;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import android.view.LayoutInflater;

import androidx.appcompat.app.AppCompatActivity;


import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ClaimsActivity extends AppCompatActivity {

    private ListView claimsListView;
    private Button viewClaimButton;
    private Button createClaimButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_claims);

        claimsListView = findViewById(R.id.claimsListView);
        viewClaimButton = findViewById(R.id.viewClaimButton);
        createClaimButton = findViewById(R.id.createClaimButton);

        // Assume you already have a token from login
//        String token = "46836616d110a4746c0bccb7a84a72bd";
        String token = getIntent().getStringExtra("TOKEN");
        String hospital_id = getIntent().getStringExtra("HOSPITAL_ID");


        View headerView = LayoutInflater.from(ClaimsActivity.this).inflate(R.layout.list_header, null);
        claimsListView.addHeaderView(headerView);
        viewClaimButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getClaims(token, hospital_id);
            }
        });

        createClaimButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                createClaims(token, hospital_id);
            }
        });
        //createClaimButton
    }

    private void getClaims(String token, String hospital_id) {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<GetClaimsResponse> call = apiService.getClaims(new TokenRequest(token));

        call.enqueue(new Callback<GetClaimsResponse>() {
            @Override
            public void onResponse(Call<GetClaimsResponse> call, Response<GetClaimsResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    // Update the ListView with claims
                    List<GetClaimsResponse.Claim> c =  response.body().getClaims();
                    String token = getIntent().getStringExtra("TOKEN");
                    String hospital_id = getIntent().getStringExtra("HOSPITAL_ID");

                    ClaimsAdapter claimsAdapter = new ClaimsAdapter(ClaimsActivity.this, response.body().getClaims(), token, hospital_id);
                    View headerView = LayoutInflater.from(ClaimsActivity.this).inflate(R.layout.list_header, null);
//                    claimsListView.clearTextFilter();
//                    claimsListView.addHeaderView(headerView);
                    claimsListView.setAdapter(claimsAdapter);
                } else {
                    Toast.makeText(ClaimsActivity.this, "No claims found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<GetClaimsResponse> call, Throwable t) {
                Toast.makeText(ClaimsActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void createClaims(String token, String hospital_id) {


        Intent intent = new Intent(ClaimsActivity.this, CreateClaimActivity.class);
        intent.putExtra("TOKEN",token);
        intent.putExtra("HOSPITAL_ID",hospital_id);

        startActivity(intent);
    }

}
