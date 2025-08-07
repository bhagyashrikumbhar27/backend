package com.example.asset_issue_tracker.controller;

import com.example.asset_issue_tracker.dto.AssetRequestDto;
import com.example.asset_issue_tracker.dto.CreateAssetRequestDto;
import com.example.asset_issue_tracker.model.User;
import com.example.asset_issue_tracker.repository.UserRepository;
import com.example.asset_issue_tracker.service.AssetRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class AssetRequestController {

    private final AssetRequestService assetRequestService;
    private final UserRepository userRepository; // Temporary for testing

    @Autowired
    public AssetRequestController(AssetRequestService assetRequestService, UserRepository userRepository) {
        this.assetRequestService = assetRequestService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<AssetRequestDto> createRequest(@RequestBody CreateAssetRequestDto createDto) {
        // In a real app, get the user from Spring Security context
        User user = userRepository.findById(1L).orElse(null); // Assuming user with ID 1 exists
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        AssetRequestDto createdRequest = assetRequestService.createRequest(createDto, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRequest);
    }

    @GetMapping
    public ResponseEntity<List<AssetRequestDto>> getUserRequests() {
        // In a real app, get the user from Spring Security context
        User user = userRepository.findById(1L).orElse(null); // Assuming user with ID 1 exists
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        List<AssetRequestDto> requests = assetRequestService.getRequestsForUser(user);
        return ResponseEntity.ok(requests);
    }
}
