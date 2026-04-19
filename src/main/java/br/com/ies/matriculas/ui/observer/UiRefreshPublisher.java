package br.com.ies.matriculas.ui.observer;

import java.util.ArrayList;
import java.util.List;

public class UiRefreshPublisher {

  private final List<UiRefreshObserver> observers = new ArrayList<>();

  public void register(UiRefreshObserver observer) {
    observers.add(observer);
  }

  public void notifyRefresh(String tabId) {
    for (UiRefreshObserver observer : observers) {
      observer.onRefreshRequested(tabId);
    }
  }
}
