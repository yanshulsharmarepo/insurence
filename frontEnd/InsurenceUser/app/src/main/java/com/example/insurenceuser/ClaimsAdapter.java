package com.example.insurenceuser;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ClaimsAdapter extends RecyclerView.Adapter<ClaimsAdapter.ClaimViewHolder> {

    private List<Claim> claimsList;

    // Constructor
    public ClaimsAdapter(List<Claim> claimsList) {
        this.claimsList = claimsList;
    }

    @NonNull
    @Override
    public ClaimViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.claim_item, parent, false);
        return new ClaimViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(ClaimViewHolder holder, int position) {
        Claim claim = claimsList.get(position);
        holder.tvClaimStatus.setText(claim.getClaim_status());
        holder.tvHospitalName.setText(claim.getHospitalName());
        holder.tvInsuranceCompany.setText(claim.getInsurenceCompanyName());
        holder.tvPolicyNumber.setText(claim.getPolicy_number());
//        holder.tvUserName.setText(claim.getUserName());
    }

    @Override
    public int getItemCount() {
        return claimsList.size();
    }

    public static class ClaimViewHolder extends RecyclerView.ViewHolder {
        TextView tvClaimStatus, tvHospitalName, tvInsuranceCompany, tvPolicyNumber;

        public ClaimViewHolder(View itemView) {
            super(itemView);
            tvClaimStatus = itemView.findViewById(R.id.tvClaimStatus);
            tvHospitalName = itemView.findViewById(R.id.tvHospitalName);
            tvInsuranceCompany = itemView.findViewById(R.id.tvInsuranceCompany);
            tvPolicyNumber = itemView.findViewById(R.id.tvPolicyNumber);
//            tvUserName = itemView.findViewById(R.id.tvUserName);
        }
    }
}
