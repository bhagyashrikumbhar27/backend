package com.example.asset_issue_tracker.dto;

public class CreateAssetRequestDto {

    private String requestedAssetType;
    private String notes;

    // Getters and setters
    public String getRequestedAssetType() {
        return requestedAssetType;
    }

    public void setRequestedAssetType(String requestedAssetType) {
        this.requestedAssetType = requestedAssetType;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
