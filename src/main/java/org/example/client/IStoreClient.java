package org.example.client;

import org.example.exception.NotifyException;

public interface IStoreClient {
  void sendClientNotification(String url) throws NotifyException;
}
