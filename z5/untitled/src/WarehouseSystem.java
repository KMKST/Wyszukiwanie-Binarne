public class WarehouseSystem {

    public static int findPackageIndex(long[] trackingNumbers, long targetPackage) {
        int left = 0;
        int right = trackingNumbers.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (trackingNumbers[mid] == targetPackage) {
                return mid;
            }

            if (trackingNumbers[mid] < targetPackage) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        long[] trackingNumbers = {
            100015L, 100022L, 100035L, 100041L, 100055L, 
            100063L, 100072L, 100080L, 100088L, 100099L
        };


        long existingPackage = 100072L;
        long nonExistingPackage = 100100L;

        System.out.println("--- System magazynowy: wyszukiwanie paczek ---");

        int indexExisting = findPackageIndex(trackingNumbers, existingPackage);
        if (indexExisting != -1) {
            System.out.println("Paczka o numerze " + existingPackage + " została znaleziona na indeksie: " + indexExisting);
        } else {
            System.out.println("Paczka o numerze " + existingPackage + " NIE została znaleziona w magazynie.");
        }
        
        int indexNonExisting = findPackageIndex(trackingNumbers, nonExistingPackage);
        if (indexNonExisting != -1) {
            System.out.println("Paczka o numerze " + nonExistingPackage + " została znaleziona na indeksie: " + indexNonExisting);
        } else {
            System.out.println("Paczka o numerze " + nonExistingPackage + " NIE została znaleziona w magazynie.");
        }
    }
}
