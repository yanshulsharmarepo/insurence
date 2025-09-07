package com.example.insurence;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MedicinesAdapter extends BaseAdapter {
    private Context context;
    private List<ClaimsMedicinesResponse.ClaimMedicine> medicines;

    String token;
    public MedicinesAdapter(Context context, List<ClaimsMedicinesResponse.ClaimMedicine> medicines, String token) {
        this.context = context;
        this.medicines = medicines;
        this.token = token;
    }

    @Override
    public int getCount() {
        return medicines.size();
    }

    @Override
    public Object getItem(int position) {
        return medicines.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.medicine_item, parent, false);
        }

        TextView medicineNameTextView = convertView.findViewById(R.id.medicineNameTextView);
        TextView approvalStatusTextView = convertView.findViewById(R.id.approvalStatusTextView);
        EditText reasonEditText = convertView.findViewById(R.id.reasonEditText);
        Button approveButton = convertView.findViewById(R.id.approveButton);
        Button rejectButton = convertView.findViewById(R.id.rejectButton);

        ClaimsMedicinesResponse.ClaimMedicine medicine = medicines.get(position);

        // Set medicine data to views
        medicineNameTextView.setText(medicine.getMedicineName());
        String showData = medicine.getApprovalStatus();
        System.out.println("showDatashowData"+showData);
        if(showData.equals("pending")){
            showData  ="Pending";
            approvalStatusTextView.setTextColor(Color.parseColor("#0000FF"));
        }
        if(showData.equals("approved")){
            showData  ="Approved";
            approvalStatusTextView.setTextColor(Color.parseColor("#00FF00"))  ;
        }
        if(showData.equals("disapproved")){
            showData  ="Reject";
            approvalStatusTextView.setTextColor(Color.parseColor("#FF0000"));
        }
        approvalStatusTextView.setText("Approval Status: " + showData);

        // Handle Approve button click
        approveButton.setOnClickListener(v -> {
            String reason = reasonEditText.getText().toString();
            updateApprovalStatus(medicine.getId(), "approved", reason);
        });

        // Handle Reject button click
        rejectButton.setOnClickListener(v -> {
            String reason = reasonEditText.getText().toString();
            updateApprovalStatus(medicine.getId(), "disapproved",reason);
        });

        // Handle Edit button (Reason) visibility and editing
        reasonEditText.setVisibility(View.VISIBLE);
        reasonEditText.setText(medicine.getReason());
        reasonEditText.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                String reason = reasonEditText.getText().toString();
            }
        });

        return convertView;
    }

    private void updateApprovalStatus(int medicineId, String status, String reason) {
        // Call API to update approval status of the medicine
        // (You can call your API here with the medicineId and status)

        ApiService apiService = RetrofitClient.getInstance().create(ApiService.class);
        MedicineApproval claimsRequest = new MedicineApproval(token,medicineId,status,reason);

        Call<ResponseBody> call = apiService.approveMedicine(claimsRequest);
        Context c = this.context;
        call.enqueue(new Callback<ResponseBody>() {

            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(c, "Updated", Toast.LENGTH_SHORT).show();

                } else {
                    Toast.makeText(c, "No claims found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toast.makeText(c, "Network error", Toast.LENGTH_SHORT).show();
            }
        });
    }

}
