public class Criterion {


        private String metricName;
        private double weight;
        private String direction;
        private double minValue;
        private double maxValue;
        private String unit;
        private double measuredValue;

        public Criterion(String metricName, double weight, String direction,
                         double minValue, double maxValue, String unit) {
            this.metricName = metricName;
            this.weight = weight;
            this.direction = direction;
            this.minValue = minValue;
            this.maxValue = maxValue;
            this.unit = unit;
        }

        public String getMetricName() {
            return metricName;
        }

        public double getWeight() {
            return weight;
        }

        public String getDirection() {
            return direction;
        }

        public double getMinValue() {
            return minValue;
        }

        public double getMaxValue() {
            return maxValue;
        }

        public String getUnit() {
            return unit;
        }

        public double getMeasuredValue() {
            return measuredValue;
        }

        public void setMeasuredValue(double measuredValue) {
            this.measuredValue = measuredValue;
        }

        public double calculateScore() {
            double score;

            if (direction.equalsIgnoreCase("higher")) {
                score = 1 + ((measuredValue - minValue) / (maxValue - minValue)) * 4;
            } else {
                score = 5 - ((measuredValue - minValue) / (maxValue - minValue)) * 4;
            }

            if (score < 1) score = 1;
            if (score > 5) score = 5;

            score = Math.round(score * 2.0) / 2.0;

            return score;
        }

    }

