package org.example.controller;

import org.example.service.IReplicatorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReplicatorControllerTest {
  @InjectMocks
  ReplicatorController controller;
  @Mock
  IReplicatorService replicatorService;

  @Test
  public void shouldReplicateUpdates() {
    doNothing().when(replicatorService).replicateChangesOnStores();
    ResponseEntity<String> response = controller.replicateUpdates();
    assertNotNull(response);
    assertEquals("OK", response.getBody());
    verify(replicatorService, times(1)).replicateChangesOnStores();
  }
}
