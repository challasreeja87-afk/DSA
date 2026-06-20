class Shipment {
    int shipmentId;
    int priority;

    Shipment(int shipmentId, int priority) {
        this.shipmentId = shipmentId;
        this.priority = priority;
    }
}

public class CO5_ShipmentPriorityRanking {

    static void quickSort(Shipment[] shipments, int low, int high) {
        if (low < high) {
            int pi = partition(shipments, low, high);
            quickSort(shipments, low, pi - 1);
            quickSort(shipments, pi + 1, high);
        }
    }

    static int partition(Shipment[] shipments, int low, int high) {
        int pivot = shipments[high].priority;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (shipments[j].priority > pivot) { 
                // Descending order: higher priority first
                i++;
                Shipment temp = shipments[i];
                shipments[i] = shipments[j];
                shipments[j] = temp;
            }
        }

        Shipment temp = shipments[i + 1];
        shipments[i + 1] = shipments[high];
        shipments[high] = temp;

        return i + 1;
    }

    static void displayShipments(Shipment[] shipments) {
        System.out.println("Shipment Priority Ranking:");
        for (Shipment s : shipments) {
            System.out.println("Shipment ID: " + s.shipmentId + " | Priority: " + s.priority);
        }
    }

    public static void main(String[] args) {
        Shipment[] shipments = {
            new Shipment(101, 3),
            new Shipment(102, 5),
            new Shipment(103, 1),
            new Shipment(104, 4),
            new Shipment(105, 2)
        };

        System.out.println("Before Sorting:");
        displayShipments(shipments);

        quickSort(shipments, 0, shipments.length - 1);

        System.out.println("\nAfter Sorting (Highest Priority First):");
        displayShipments(shipments);
    }
}