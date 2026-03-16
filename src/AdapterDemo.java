interface IInternalDeliveryService {

    void deliverOrder(String orderId);

    String getStatus(String orderId);
}

class InternalDeliveryService implements IInternalDeliveryService {

    public void deliverOrder(String orderId) {
        System.out.println("Internal delivery for order " + orderId);
    }

    public String getStatus(String orderId) {
        return "Internal delivery in progress";
    }
}

class ExternalLogisticsServiceA {

    public void shipItem(int id) {
        System.out.println("External A shipping item " + id);
    }

    public String trackShipment(int id) {
        return "Shipment A on the way";
    }
}

class LogisticsAdapterA implements IInternalDeliveryService {

    private ExternalLogisticsServiceA service = new ExternalLogisticsServiceA();

    public void deliverOrder(String orderId) {
        service.shipItem(Integer.parseInt(orderId));
    }

    public String getStatus(String orderId) {
        return service.trackShipment(Integer.parseInt(orderId));
    }
}

class DeliveryServiceFactory {

    public static IInternalDeliveryService getService(String type) {

        if (type.equals("internal")) {
            return new InternalDeliveryService();
        } else {
            return new LogisticsAdapterA();
        }
    }
}

public class AdapterDemo {

    public static void main(String[] args) {

        IInternalDeliveryService service =
                DeliveryServiceFactory.getService("external");

        service.deliverOrder("101");

        System.out.println(service.getStatus("101"));
    }
}
