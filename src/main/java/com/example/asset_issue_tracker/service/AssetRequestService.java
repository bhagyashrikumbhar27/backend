package com.example.asset_issue_tracker.service;

import com.example.asset_issue_tracker.dto.AssetRequestDto;
import com.example.asset_issue_tracker.dto.CreateAssetRequestDto;
import com.example.asset_issue_tracker.model.AssetRequest;
import com.example.asset_issue_tracker.model.RequestStatus;
import com.example.asset_issue_tracker.model.User;
import com.example.asset_issue_tracker.repository.AssetRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssetRequestService {

    private final AssetRequestRepository assetRequestRepository;

    @Autowired
    public AssetRequestService(AssetRequestRepository assetRequestRepository) {
        this.assetRequestRepository = assetRequestRepository;
    }

    public AssetRequestDto createRequest(CreateAssetRequestDto createDto, User requester) {
        AssetRequest assetRequest = new AssetRequest();
        assetRequest.setRequester(requester);
        assetRequest.setRequestedAssetType(createDto.getRequestedAssetType());
        assetRequest.setNotes(createDto.getNotes());
        assetRequest.setRequestDate(LocalDateTime.now());
        assetRequest.setStatus(RequestStatus.PENDING);

        AssetRequest savedRequest = assetRequestRepository.save(assetRequest);
        return toDto(savedRequest);
    }

    public List<AssetRequestDto> getRequestsForUser(User user) {
        return assetRequestRepository.findByRequester(user).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<AssetRequestDto> getAllRequests() {
        return assetRequestRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public AssetRequestDto approveRequest(Long requestId) {
        AssetRequest assetRequest = assetRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        assetRequest.setStatus(RequestStatus.APPROVED);
        assetRequest.setApprovalDate(LocalDateTime.now());
        AssetRequest updatedRequest = assetRequestRepository.save(assetRequest);
        return toDto(updatedRequest);
    }

    public AssetRequestDto rejectRequest(Long requestId) {
        AssetRequest assetRequest = assetRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        assetRequest.setStatus(RequestStatus.REJECTED);
        AssetRequest updatedRequest = assetRequestRepository.save(assetRequest);
        return toDto(updatedRequest);
    }

    private AssetRequestDto toDto(AssetRequest assetRequest) {
        AssetRequestDto dto = new AssetRequestDto();
        dto.setId(assetRequest.getId());
        dto.setRequesterId(assetRequest.getRequester().getId());
        if (assetRequest.getAsset() != null) {
            dto.setAssetId(assetRequest.getAsset().getId());
        }
        dto.setRequestedAssetType(assetRequest.getRequestedAssetType());
        dto.setNotes(assetRequest.getNotes());
        dto.setRequestDate(assetRequest.getRequestDate());
        dto.setApprovalDate(assetRequest.getApprovalDate());
        dto.setIssueDate(assetRequest.getIssueDate());
        dto.setExpectedReturnDate(assetRequest.getExpectedReturnDate());
        dto.setActualReturnDate(assetRequest.getActualReturnDate());
        dto.setStatus(assetRequest.getStatus().name());
        return dto;
    }
}
