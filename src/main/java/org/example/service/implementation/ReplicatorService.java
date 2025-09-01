package org.example.service.implementation;

import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.example.client.IStoreClient;
import org.example.service.IReplicatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ReplicatorService implements IReplicatorService {

  @Setter
  @Value("${parameters.stores.clients.urls}")
  private String clientUrls;

  @Autowired
  private IStoreClient storeClient;

  @Async
  public void replicateChangesOnStores() {
    String[] urls = Strings.isEmpty(clientUrls) ? new String[0] : clientUrls.split(",");
    for (int x = 0; x <= urls.length-1; x++) {
      try {
        storeClient.sendClientNotification(urls[x]);
      } catch (Exception ex) {
        log.error("ERROR::ReplicatorService::Max Retry with fail on sub {}:", urls[x], ex);
      }
    }
  }
}
