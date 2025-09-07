package com.example.hospitals;

import java.util.List;

public class ClaimMedicineResponse{
private boolean success;
private List<ClaimMedicines> claims;

// Getter and Setter methods for success and claims
public boolean isSuccess() {
    return success;
}

public void setSuccess(boolean success) {
    this.success = success;
}

public List<ClaimMedicines> getClaims() {
    return claims;
}

public void setClaims(List<ClaimMedicines> claims) {
    this.claims = claims;
}

// Constructor
public ClaimMedicineResponse(boolean success, List<ClaimMedicines> claims) {
    this.success = success;
    this.claims = claims;
}


}