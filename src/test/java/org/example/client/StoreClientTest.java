package org.example.client;

import org.example.client.implementation.StoreClient;
import org.example.exception.NotifyException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StoreClientTest {
  @InjectMocks
  StoreClient client;
  @Mock
  RestTemplate rest;

  @Test
  public void shouldSendClientNotification() throws NotifyException {
    when(rest.postForEntity("", null, String.class)).thenReturn(ResponseEntity.ok(""));
    client.sendClientNotification("");
    verify(rest, times(1)).postForEntity("", null, String.class);
  }

  @Test
  public void shouldSendClientNotificationException() throws NotifyException {
    when(rest.postForEntity("", null, String.class)).thenThrow(NullPointerException.class);
    assertThrows(NotifyException.class, () ->client.sendClientNotification(""));
    verify(rest, times(1)).postForEntity("", null, String.class);
  }
}
