package CentralTelecomExchange;

import java.util.HashMap;
import java.util.Map;

 interface CallRoutingService {
    void routeCall(String from, String to);
}

 interface DataUsageService {
    void handleDataRequest(String userId, int dataInMB);
}


  interface TelecomProvider 
 extends CallRoutingService, DataUsageService {
String getProviderName();
}



class JioProvider implements TelecomProvider {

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

 class AirtelProvider implements TelecomProvider {

    @Override
    public void routeCall(String from, String to) {
        System.out.println("Airtel routing call from " + from + " to " + to);
    }

    @Override
    public void handleDataRequest(String userId, int dataInMB) {
        System.out.println("Airtel handling " + dataInMB + "MB for " + userId);
    }

    @Override
    public String getProviderName() {
        return "Airtel";
    }

}

  class CentralTelecomExchange {

	    private final Map<String, TelecomProvider> providers = new HashMap<>();
	    
	    public void registerProvider(TelecomProvider provider) {
	    	providers.put(provider.getProviderName(), provider);
	    }
	    
	    public void routerCall(String providerName,String from,String to) {
	    	log("Routing call via " + providerName);
	    	providers.get(providerName).routeCall(from, to);
	    }
	    public void handleData(String providerName, String userId, int dataInMB) {
	        log("Handling data via " + providerName);
	        providers.get(providerName).handleDataRequest(userId, dataInMB);
	    }
	    private void log(String message) {
	        System.out.println("[Exchange Log] " + message);
	    }

	}

public class CTEDesign {
	public static void main(String[] args) {
		CentralTelecomExchange exchange =new CentralTelecomExchange();
		exchange.registerProvider(new JioProvider());
		exchange.registerProvider(new AirtelProvider());
		
        exchange.routerCall("Jio", "9999", "8888");
        exchange.handleData("Airtel", "user123", 500);

	}
}
