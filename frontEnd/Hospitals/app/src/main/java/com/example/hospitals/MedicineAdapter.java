package com.example.hospitals;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import android.content.Intent;

public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder> {
    private List<Medicine> medicineList;
    private Context context;
    int claimId; String token;
    String HOSPITAL_NAME;
    String POLICY;
    String CLAIM_STATUS;
    String hospital_id;
    public MedicineAdapter(Context context, List<Medicine> medicineList, int claimId, String token,String HOSPITAL_NAME,String POLICY,String CLAIM_STATUS,String hospital_id) {
        this.context = context;
        this.medicineList = medicineList;
        this.claimId = claimId;
        this.token = token;
        this.HOSPITAL_NAME=  HOSPITAL_NAME;
        this.POLICY = POLICY;
        this.CLAIM_STATUS =  CLAIM_STATUS;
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
            Intent intent = new Intent(context, AddMedicineActivity.class);
            intent.putExtra("MEDICINE_NAME", medicine.getMedicine_name());
            intent.putExtra("MEDICINE_ID",  String.valueOf(medicine.getMedicine_id()));
            intent.putExtra("CLAIM_ID", this.claimId);
            intent.putExtra("TOKEN", this.token);
            intent.putExtra("HOSPITAL_NAME", this.HOSPITAL_NAME);
            intent.putExtra("POLICY", this.POLICY);
            intent.putExtra("CLAIM_STATUS", this.CLAIM_STATUS);
            intent.putExtra("HOSPITAL_ID", this.hospital_id);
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
