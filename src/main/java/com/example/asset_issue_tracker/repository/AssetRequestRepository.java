package com.example.asset_issue_tracker.repository;

import com.example.asset_issue_tracker.model.AssetRequest;
import com.example.asset_issue_tracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssetRequestRepository extends JpaRepository<AssetRequest, Long> {
    List<AssetRequest> findByRequester(User user);
}
