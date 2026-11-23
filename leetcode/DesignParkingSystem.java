/**
 * DesignParkingSystem
 */
public class DesignParkingSystem {
    class ParkingSystem {
        private int bigCapacity = 0;
        private int mediumCapacity = 0;
        private int smallCapacity = 0;

        public ParkingSystem(int big, int medium, int small) {
            this.bigCapacity = big;
            this.mediumCapacity = medium;
            this.smallCapacity = small;
        }

        public boolean addCar(int carType) {
            if (carType == 1) {
                if (bigCapacity > 0)
                    bigCapacity--;
                else
                    return false;
            } else if (carType == 2) {
                if (mediumCapacity > 0)
                    mediumCapacity--;
                else
                    return false;
            } else {
                if (smallCapacity > 0)
                    smallCapacity--;
                else
                    return false;
            }
            return true;
        }
    }
}