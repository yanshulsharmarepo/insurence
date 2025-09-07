package com.example.insurence;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class ClaimsAdapter extends BaseAdapter {

    private Context context;
    private List<Claim> claims;
    String token ;

    public ClaimsAdapter(Context context, List<Claim> claims, String token) {
        this.context = context;
        this.claims = claims;
        this.token = token;
    }

    @Override
    public int getCount() {
        return claims.size();
    }

    @Override
    public Object getItem(int position) {
        return claims.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.claim_item, parent, false);
        }

        Claim claim = claims.get(position);

        TextView claimIdTextView = convertView.findViewById(R.id.claimIdTextView);
        TextView hospitalNameTextView = convertView.findViewById(R.id.hospitalNameTextView);
        TextView claimStatusTextView = convertView.findViewById(R.id.claimStatusTextView);

        claimIdTextView.setText("Claim ID: " + claim.getClaimsId());
        hospitalNameTextView.setText("Hospital: " + claim.getHospitalName());
        claimStatusTextView.setText("Status: " + claim.getClaimStatus());

        // You can also add a click listener to navigate to the medicines screen when a claim is clicked
        convertView.setOnClickListener(v -> {
            // Navigate to MedicinesActivity, passing the claim ID
            Intent intent = new Intent(context, AllClaimMedicinesActivity.class);
            intent.putExtra("CLAIM_ID", claim.getClaimsId());
            intent.putExtra("TOKEN", this.token);

            context.startActivity(intent);
        });

        return convertView;
    }
}
