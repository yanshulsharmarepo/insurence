package com.example.hospitals;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class ClaimsAdapter extends BaseAdapter {

    private Context context;
    private List<GetClaimsResponse.Claim> claimList;
    private LayoutInflater inflater;
    String token;
    String hospital_id;

    public ClaimsAdapter(Context context, List<GetClaimsResponse.Claim> claimList, String token, String hospital_id) {
        this.context = context;
        this.claimList = claimList;
        this.inflater = LayoutInflater.from(context);
        this.token = token;
        this.hospital_id = hospital_id;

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
        return claimList.get(position).getClaimsId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.claim_list_item, parent, false);
        }

        TextView claimStatusTextView = convertView.findViewById(R.id.claimStatusTextView);
        TextView hospitalNameTextView = convertView.findViewById(R.id.hospitalNameTextView);
        TextView policyTextView = convertView.findViewById(R.id.policyTextView);

        TextView userNameTextView = convertView.findViewById(R.id.userName);
        TextView mobileNumberTextView = convertView.findViewById(R.id.mobileNumber);
        TextView insCompany = convertView.findViewById(R.id.insCompany);

        GetClaimsResponse.Claim currentClaim = claimList.get(position);


        String showData = currentClaim.getClaimStatus();
        if(showData.equals("pending")){
            showData  ="Pending";
            claimStatusTextView.setTextColor(Color.parseColor("#0000FF"));
        }
        if(showData.equals("approved")){
            showData  ="Approved";
            claimStatusTextView.setTextColor(Color.parseColor("#00FF00"))  ;
        }
        if(showData.equals("disapproved") || showData.equals("denied")){
            showData  ="Reject";
            claimStatusTextView.setTextColor(Color.parseColor("#FF0000"));
        }

        claimStatusTextView.setText("Claim Status: "+ currentClaim.getClaimStatus());
        hospitalNameTextView.setText("Hospital Name: "+currentClaim.getHospitalName());
        policyTextView.setText("PolicyName : "+currentClaim.getPolicy());
        userNameTextView.setText("UserName : "+currentClaim.getUsername());
        mobileNumberTextView.setText("Mobile : "+currentClaim.getMobilenumber());
        insCompany.setText("Insurence From : "+currentClaim.getCompany());

        convertView.setOnClickListener(v -> {
            // Create an Intent to open the new activity
            Intent intent = new Intent(context, ClaimDetailsActivity.class);

            // Pass data to the new activity, such as ClaimsId or any other data
            intent.putExtra("CLAIM_ID", currentClaim.getClaimsId());
            intent.putExtra("CLAIM_STATUS", currentClaim.getClaimStatus());
            intent.putExtra("HOSPITAL_NAME", currentClaim.getHospitalName());
            intent.putExtra("POLICY", currentClaim.getPolicy());
            intent.putExtra("TOKEN", this.token);
            intent.putExtra("USERNAME", currentClaim.getUsername());
            intent.putExtra("MOBILE", currentClaim.getMobilenumber());
            intent.putExtra("HOSPITAL_ID", hospital_id);

            // Start the new activity
            context.startActivity(intent);
        });

        return convertView;
    }

    public void updateClaimsList(List<GetClaimsResponse.Claim> newClaimList) {
        this.claimList.clear();
        this.claimList.addAll(newClaimList);
        notifyDataSetChanged();
    }
}

