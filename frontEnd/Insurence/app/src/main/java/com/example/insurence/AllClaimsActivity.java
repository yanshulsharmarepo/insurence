package com.example.insurence;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.List;

public class AllClaimsActivity extends AppCompatActivity {

    private ListView claimsListView;
    private ClaimsAdapter claimsAdapter;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_claims);

        claimsListView = findViewById(R.id.claimsListView);
        sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        String token = sharedPreferences.getString("TOKEN", null);

        if (token != null) {
            getAllClaims(token);
        } else {
            Toast.makeText(this, "User not authenticated", Toast.LENGTH_SHORT).show();
        }
    }

    private void getAllClaims(String token) {
        ApiService apiService = RetrofitClient.getInstance().create(ApiService.class);
        ClaimsRequest claimsRequest = new ClaimsRequest(token);

        Call<ClaimsResponse> call = apiService.getAllClaimsInsurance(claimsRequest);
        call.enqueue(new Callback<ClaimsResponse>() {
            @Override
            public void onResponse(Call<ClaimsResponse> call, Response<ClaimsResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Claim> claims = response.body().getClaims();
                    sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);

                    String token = sharedPreferences.getString("TOKEN", null);
                    claimsAdapter = new ClaimsAdapter(AllClaimsActivity.this, claims,token);
                    claimsListView.setAdapter(claimsAdapter);
                } else {
                    Toast.makeText(AllClaimsActivity.this, "No claims found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ClaimsResponse> call, Throwable t) {
                Toast.makeText(AllClaimsActivity.this, "Network error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
