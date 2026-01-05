package CentralTelecomExchange;

public class JioProvider implements TelecomProvider {

    @Override
    public void routeCall(String from, String to) {
        System.out.println("Jio routing call from " + from + " to " + to);
    }

    @Override
    public void handleDataRequest(String userId, int dataInMB) {
        System.out.println("Jio handling " + dataInMB + "MB for " + userId);
    }

    @Override
    public String getProviderName() {
        return "Jio";
    }
}

