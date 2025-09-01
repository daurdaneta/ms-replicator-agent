package org.example.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.service.IReplicatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("replicator")
public class ReplicatorController {
  @Autowired
  private IReplicatorService replicatorService;
  @PutMapping
  @Tag(name="replication API", description = "send to all configured stores subscribed a trigger to replicate central db transactions")
  public ResponseEntity<String> replicateUpdates() {
    replicatorService.replicateChangesOnStores();
    return ResponseEntity.ok("OK");
  }
}
