package model;

import java.io.Serializable;

// This is just a simple interface so we know what can be traded on the platform.
// For now it's just stocks, but maybe later we can add crypto or bonds!
public interface Tradeable extends Serializable {
    String getTicker();
    double getCurrentPrice();
}
