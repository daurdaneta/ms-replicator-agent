package org.example.client.implementation;

import lombok.extern.slf4j.Slf4j;
import org.example.client.IStoreClient;
import org.example.exception.NotifyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@Slf4j
public class StoreClient implements IStoreClient {

  @Autowired
  private RestTemplate restTemplate;

  @Override
  @Retryable(value = { NotifyException.class }, maxAttempts = 3, backoff = @Backoff(delay = 1000, multiplier = 1))
  public void sendClientNotification(String url) throws NotifyException {
    try {
      restTemplate.postForEntity(url, null, String.class);
    } catch (Exception ex) {
      log.error("ERROR::StoreClient::Error notifying to sub {}:", url, ex);
      throw new NotifyException(ex.getMessage());
    }
  }
}
