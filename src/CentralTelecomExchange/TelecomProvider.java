package CentralTelecomExchange;

public interface TelecomProvider 
extends CallRoutingService, DataUsageService {
String getProviderName();
}

