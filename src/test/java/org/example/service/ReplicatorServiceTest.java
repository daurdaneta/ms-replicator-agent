package org.example.service;

import org.example.client.IStoreClient;
import org.example.exception.NotifyException;
import org.example.service.implementation.ReplicatorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReplicatorServiceTest {
  @InjectMocks
  ReplicatorService service;
  @Mock
  IStoreClient storeClient;

  @Test
  public void shouldReplicateChangesOnStores() throws NotifyException {
    doNothing().when(storeClient).sendClientNotification(Mockito.anyString());
    service.setClientUrls("http://localhost:8080/subs,http://localhost:8081/subs");
    service.replicateChangesOnStores();
    verify(storeClient, times(2)).sendClientNotification(Mockito.anyString());
  }

  @Test
  public void shouldReplicateChangesOnStoresZeroUrls() throws NotifyException {
    service.setClientUrls("");
    service.replicateChangesOnStores();
  }

  @Test
  public void shouldReplicateChangesOnStoresException() throws NotifyException {
    doThrow(NotifyException.class).when(storeClient).sendClientNotification(Mockito.anyString());
    service.setClientUrls("http://localhost:8080/subs");
    service.replicateChangesOnStores();
    verify(storeClient, times(1)).sendClientNotification(Mockito.anyString());
  }
}
