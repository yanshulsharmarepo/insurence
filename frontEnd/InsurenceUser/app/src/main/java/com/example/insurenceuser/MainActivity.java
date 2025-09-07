package com.example.insurenceuser;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.insurenceuser.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;
    private UserViewModel userViewModel;
    private EditText etMobileNo, etPassword;
    private Button btnRegister, btnLogin;
    private TextView tvClaims;
    private List<Claim> claimList = new ArrayList<>();
    private ClaimsAdapter claimsAdapter;
    private RecyclerView recyclerView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etMobileNo = findViewById(R.id.et_mobile_no);
        etPassword = findViewById(R.id.et_password);
        btnRegister = findViewById(R.id.btn_register);
        btnLogin = findViewById(R.id.btn_login);
        tvClaims = findViewById(R.id.tv_claims);

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        recyclerView = findViewById(R.id.recyclerViewClaims);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        claimsAdapter = new ClaimsAdapter(claimList);
        recyclerView.setAdapter(claimsAdapter);
        // Register user
        btnRegister.setOnClickListener(v -> {
            String mobileNo = etMobileNo.getText().toString();
            String password = etPassword.getText().toString();
            User user = new User(mobileNo, password);
            userViewModel.registerUser(user);
        });

        // Login user
        btnLogin.setOnClickListener(v -> {
            String mobileNo = etMobileNo.getText().toString();
            String password = etPassword.getText().toString();
            User user = new User(mobileNo, password);
            userViewModel.loginUser(user);
        });

        // Observe login response
        userViewModel.getLoginResponse().observe(this, loginResponse -> {
            if (loginResponse.isSuccess()) {
                String token = loginResponse.getToken();
                userViewModel.getUserClaims(token);
            }
        });

        // Observe claims response
        userViewModel.getClaimsResponse().observe(this, claimsResponse -> {
            if (claimsResponse.isSuccess()) {
                tvClaims.setText(claimsResponse.getMessage());
                if (claimsResponse != null && claimsResponse.isSuccess()) {
                    claimList.clear();  // Clear any existing claims
                    claimList.addAll(claimsResponse.getClaims());  // Add new claims from the response
                    claimsAdapter.notifyDataSetChanged();  // Notify the adapter that data has changed
                } else {
                    tvClaims.setText("Failed to fetch claims");

                    // Handle error case if no claims or response is unsuccessful
//                    Log.e("MainActivity", "Failed to fetch claims: " + claimsResponse.getMessage());
                }
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}