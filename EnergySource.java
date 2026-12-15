abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energy;

    EnergySource(int id, String name, double e) {
        sourceId = id;
        sourceName = name;
        energy = e;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energy + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double e) {
        super(id, name, e);
    }

    double calculateEfficiency() {
        return (energy / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double e) {
        super(id, name, e);
    }

    double calculateEfficiency() {
        return (energy / 8000) * 100;
    }
}

class Main {
    public static void main(String[] args) {
        EnergySource ref;

        ref = new SolarEnergy(101, "Solar", 4000);
        ref.display();

        System.out.println();

        ref = new WindEnergy(102, "Wind", 6000);
        ref.display();
    }
}