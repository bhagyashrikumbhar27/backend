package com.example.asset_issue_tracker.controller;

import com.example.asset_issue_tracker.dto.AssetRequestDto;
import com.example.asset_issue_tracker.service.AssetRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/requests")
public class AdminController {

    private final AssetRequestService assetRequestService;

    @Autowired
    public AdminController(AssetRequestService assetRequestService) {
        this.assetRequestService = assetRequestService;
    }

    @GetMapping
    public ResponseEntity<List<AssetRequestDto>> getAllRequests() {
        // In a real app, ensure the user has ADMIN role
        List<AssetRequestDto> requests = assetRequestService.getAllRequests();
        return ResponseEntity.ok(requests);
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<AssetRequestDto> approveRequest(@PathVariable Long id) {
        // In a real app, ensure the user has ADMIN role
        try {
            AssetRequestDto updatedRequest = assetRequestService.approveRequest(id);
            return ResponseEntity.ok(updatedRequest);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<AssetRequestDto> rejectRequest(@PathVariable Long id) {
        // In a real app, ensure the user has ADMIN role
        try {
            AssetRequestDto updatedRequest = assetRequestService.rejectRequest(id);
            return ResponseEntity.ok(updatedRequest);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
