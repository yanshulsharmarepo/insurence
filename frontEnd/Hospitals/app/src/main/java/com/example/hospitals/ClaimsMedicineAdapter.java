package com.example.hospitals;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class ClaimsMedicineAdapter extends BaseAdapter {

    private Context context;
    private List<ClaimMedicines> claimList;
    private LayoutInflater inflater;
    private int CLAIM_ID;


    String token;
    String hospital_id;
    public ClaimsMedicineAdapter(Context context, List<ClaimMedicines> claimList, String token, int CLAIM_ID, String hospital_id) {
        this.context = context;
        this.claimList = claimList;
        this.token = token;
        this.CLAIM_ID = CLAIM_ID;
        this.hospital_id = hospital_id;

        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return claimList.size();
    }

    @Override
    public Object getItem(int position) {
        return claimList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return claimList.get(position).getId(); // Use claim ID as the unique item ID
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.claim_medicine_list_item, parent, false);
        }

        // Initialize the views
        TextView approvalStatusTextView = convertView.findViewById(R.id.approvalStatusTextView);
        TextView priceTextView = convertView.findViewById(R.id.priceTextView);
        TextView medicineNameTextView = convertView.findViewById(R.id.medicineNameTextView);
        TextView reasonTextView = convertView.findViewById(R.id.reasonTextView);

        // Get the current claim item
        ClaimMedicines currentClaim = claimList.get(position);

        // Set data for each item
        priceTextView.setText("Price: $" + currentClaim.getPrice());
        String showData = currentClaim.getApprovalStatus();
        if(showData.equals("pending")){
            showData  ="Pending";
            approvalStatusTextView.setTextColor(Color.parseColor("#0000FF"));
        }
        if(showData.equals("approved")){
            showData  ="Approved";
            approvalStatusTextView.setTextColor(Color.parseColor("#00FF00"))  ;
        }
        if(showData.equals("disapproved") || showData.equals("denied")){
            showData  ="Reject";
            approvalStatusTextView.setTextColor(Color.parseColor("#FF0000"));
        }
        approvalStatusTextView.setText("Status: " + currentClaim.getApprovalStatus());


        // Display medicine name or placeholder text if it's null
        if (currentClaim.getMedicineName() != null) {
            medicineNameTextView.setText("Medicine: " + currentClaim.getMedicineName());
        } else {
            medicineNameTextView.setText("Medicine: Not available");
        }

        // Display reason or placeholder text if it's null
        if (currentClaim.getReason() != null) {
            reasonTextView.setText("Reason: " + currentClaim.getReason());
        } else {
            reasonTextView.setText("Reason: Not provided");
        }

        convertView.setOnClickListener(v -> {
            // Handle item click here
            // You can access the clicked item via the position
            ClaimMedicines clickedClaim = claimList.get(position);
            int claimId =  clickedClaim.getId();

            // For example, open an AddClaimActivity to add new claim data
            Intent addClaimIntent = new Intent(this.context, UpdateMedicineActivity.class);
            addClaimIntent.putExtra("ID", clickedClaim.getId());
            addClaimIntent.putExtra("TOKEN", token);
            addClaimIntent.putExtra("MEDICINE_NAME", currentClaim.getMedicineName());
            addClaimIntent.putExtra("MEDICINE_ID", currentClaim.getMedicineId());

            addClaimIntent.putExtra("PRICE", String.valueOf(currentClaim.getPrice()));
            addClaimIntent.putExtra("CLAIM_ID", String.valueOf(this.CLAIM_ID));
            addClaimIntent.putExtra("HOSPITAL_ID", this.hospital_id);

            context.startActivity(addClaimIntent);


            // You can also show a Toast or open a new Activity, etc.
            Toast.makeText(context, "Claim updated: " + clickedClaim.getApprovalStatus(), Toast.LENGTH_SHORT).show();
        });


        return convertView;
    }

    // Update the claim list in the adapter and notify that the data has changed
    public void updateClaimsList(List<ClaimMedicines> newClaimList) {
        this.claimList.clear();
        this.claimList.addAll(newClaimList);
        notifyDataSetChanged();
    }
}
