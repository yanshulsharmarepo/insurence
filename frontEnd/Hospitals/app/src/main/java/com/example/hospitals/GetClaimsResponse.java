package com.example.hospitals;

import java.util.List;

public class GetClaimsResponse {
    private boolean success;
    private List<Claim> claims;

    public boolean isSuccess() {
        return success;
    }

    public List<Claim> getClaims() {
        return claims;
    }

    public static class Claim {
        private String claimStatus;
        private int claimsId;
        private int hospitalId;
        private String hospitalName;
        private int hospitalUsersId;

        private String username;

        private String mobilenumber;

        private String policy;

        private String company;


        public String getClaimStatus() {
            return claimStatus;
        }

        public int getClaimsId() {
            return claimsId;
        }

        public int getHospitalId() {
            return hospitalId;
        }

        public String getHospitalName() {
            return hospitalName;
        }

        public int getHospitalUsersId() {
            return hospitalUsersId;
        }

        public String getPolicy() {
            return policy;
        }

        public void setPolicy(String policyTextView) {
            this.policy = policyTextView;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getMobilenumber() {
            return mobilenumber;
        }

        public void setMobilenumber(String mobilenumber) {
            this.mobilenumber = mobilenumber;
        }

        public String getCompany() {
            return company;
        }

        public void setCompany(String company) {
            this.company = company;
        }
    }
}
