public class DeliveryFeeCalculator {
    public double calculateFee(double weight, double distance) {
        if (weight < 0.1 || weight > 50 || distance < 0.5 || distance > 500) {
            throw new IllegalArgumentException("Đầu vào không hợp lệ.");
        }

        double baseFee = 20;
        if (weight > 3.0) {
            double excessWeight = weight - 3.0;
            int additionalUnits = (int) Math.ceil(excessWeight / 0.5);
            baseFee += (additionalUnits * 2.5);
        }

        if (distance <= 50) {
            return baseFee;
        } else {
            return baseFee * 1.5;
        }
    }
}