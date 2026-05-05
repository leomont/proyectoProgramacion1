package org.lavaautos;// java

import java.util.HashMap;
import java.util.Map;

public class ServiceDatabase {
    private final Map<Integer, PackageInfo> packages = new HashMap<>();

    public ServiceDatabase() {
        packages.put(1, new PackageInfo(1, "Básico", 5.00, 5));
        packages.put(2, new PackageInfo(2, "Completo", 10.00, 10));
        packages.put(3, new PackageInfo(3, "Premium", 15.00, 15));
    }

    public PackageInfo getPackage(int id) {
        return packages.get(id);
    }

    public Map<Integer, PackageInfo> getAllPackages() {
        return packages;
    }

    public static class PackageInfo {
        public final int id;
        public final String name;
        public final double price;
        public final int durationMin;

        public PackageInfo(int id, String name, double price, int durationMin) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.durationMin = durationMin;
        }
    }
}
