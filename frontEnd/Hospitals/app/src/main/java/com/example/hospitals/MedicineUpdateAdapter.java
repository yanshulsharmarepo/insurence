package com.example.hospitals;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MedicineUpdateAdapter extends RecyclerView.Adapter<MedicineUpdateAdapter.MedicineViewHolder> {
    private List<Medicine> medicineList;
    private Context context;
    int claimId; String token;
    int id;
    String HOSPITAL_NAME;
    String POLICY;
    String CLAIM_STATUS;
    int MEDICINE_ID;
    String MEDICINE_NAME;
    String hospital_id;
    //claimsId, TOKEN,ID,MEDICINE_ID
    public MedicineUpdateAdapter(Context context, List<Medicine> medicineList, int claimId, String token, int id, int MEDICINE_ID, String MEDICINE_NAME, String hospital_id) {
        this.context = context;
        this.medicineList = medicineList;
        this.claimId = claimId;
        this.token = token;
        this.id = id;
        this.HOSPITAL_NAME=  HOSPITAL_NAME;
        this.POLICY = POLICY;
        this.MEDICINE_ID =  MEDICINE_ID;
        this.MEDICINE_NAME = MEDICINE_NAME;
        this.hospital_id = hospital_id;

    }

    @Override
    public MedicineViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_medicine, parent, false);
        return new MedicineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MedicineViewHolder holder, int position) {
        Medicine medicine = medicineList.get(position);
        System.out.println("medicinemedicinemedicine"+medicine);
        holder.medicineName.setText(medicine.getMedicine_name());
        holder.medicinePrice.setText(String.valueOf(medicine.getMedicine_id()));

        holder.itemView.setOnClickListener(v -> {
            // Send data when clicked (e.g., open new activity or show a Toast)
            Intent intent = new Intent(context, UpdateMedicineActivity.class);
            intent.putExtra("MEDICINE_NAME", medicine.getMedicine_name());
            intent.putExtra("MEDICINE_ID",  String.valueOf(medicine.getMedicine_id()));
            intent.putExtra("CLAIM_ID", String.valueOf(this.claimId));
            intent.putExtra("TOKEN", this.token);
            intent.putExtra("ID", this.id);
            intent.putExtra("HOSPITAL_ID", hospital_id);
            System.out.println("MEDICINE_IDMEDICINE_IDMEDICINE_ID"+medicine.getMedicine_id()+"  "+medicine.getMedicine_name());
            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return medicineList.size();
    }

    public void updateList(List<Medicine> newList) {
        try {
            medicineList = newList;
            notifyDataSetChanged();
        }catch (Exception err){
            System.out.println(err.toString()+ newList);
        }

    }

    public static class MedicineViewHolder extends RecyclerView.ViewHolder {
        TextView medicineName;
        TextView medicinePrice;

        public MedicineViewHolder(View itemView) {
            super(itemView);
            medicineName = itemView.findViewById(R.id.medicineName);
            medicinePrice = itemView.findViewById(R.id.medicinePrice);
        }
    }
}
