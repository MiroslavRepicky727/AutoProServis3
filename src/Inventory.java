import com.autoservice.domain.SparePart;

import java.util.*;

public class Inventory {
    private final Map<String, SparePart> parts = new LinkedHashMap<>();
    private final Map<String, Integer> stock = new HashMap<>();

    public boolean confirmDelivery(String partId) {
        SparePart part = parts.get(partId);
        if (part != null) {
            stock.merge(partId, 1, Integer::sum);
            return true;
        }
        return false;
    }

    public boolean confirmParts(String partId) {
        return stock.getOrDefault(partId, 0) > 0;
    }

    public void flagInboundPart(String partId) {
        System.out.println("Diel " + partId + " označený ako objednávaný");
    }

    public void markForOrder(String partId, int quantity) {
        System.out.println("Objednávam " + quantity + "x diel " + partId);
    }

    public boolean orderPart(String partId, String orderId, int qty) {
        markForOrder(partId, qty);
        return true;
    }

    public List<SparePart> reserveParts(List<SparePart> requestedParts) {
        List<SparePart> reserved = new ArrayList<>();
        for (SparePart part : requestedParts) {
            int available = stock.getOrDefault(part.getPartId(), 0);
            int needed = 1;
            try { needed = Integer.parseInt(part.getQuantity()); } catch (Exception ignored) {}
            if (available >= needed) {
                stock.put(part.getPartId(), available - needed);
                reserved.add(part);
            }
        }
        return reserved;
    }

    public boolean isAvailable(String partId, int qty) {
        return stock.getOrDefault(partId, 0) >= qty;
    }

    public void addPart(SparePart part, int quantity) {
        parts.put(part.getPartId(), part);
        stock.put(part.getPartId(), stock.getOrDefault(part.getPartId(), 0) + quantity);
    }

    public List<SparePart> getAllParts() {
        return new ArrayList<>(parts.values());
    }

    public int getStock(String partId) {
        return stock.getOrDefault(partId, 0);
    }
}
