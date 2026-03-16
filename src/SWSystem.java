import java.util.ArrayList;

    public class SWSystem {

        private String name;
        private String category;
        private String version;
        private ArrayList<QualityDimension> dimensions;

        public SWSystem(String name, String category, String version) {
            this.name = name;
            this.category = category;
            this.version = version;
            this.dimensions = new ArrayList<>();
        }

        public String getName() {
            return name;
        }

        public String getCategory() {
            return category;
        }

        public String getVersion() {
            return version;
        }

        public ArrayList<QualityDimension> getDimensions() {
            return dimensions;
        }

        public void addDimension(QualityDimension dimension) {
            dimensions.add(dimension);
        }

        public double calculateOverallScore() {
            double weightedSum = 0;
            double totalWeight = 0;

            for (QualityDimension d : dimensions) {
                weightedSum += d.calculateDimensionScore() * d.getWeight();
                totalWeight += d.getWeight();
            }

            if (totalWeight == 0) return 0;

            return Math.round((weightedSum / totalWeight) * 10.0) / 10.0;
        }

        public QualityDimension findWeakestDimension() {
            QualityDimension weakest = dimensions.get(0);

            for (QualityDimension d : dimensions) {
                if (d.calculateDimensionScore() < weakest.calculateDimensionScore()) {
                    weakest = d;
                }
            }

            return weakest;
        }

        public void printReport() {

            System.out.println("========================================");
            System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
            System.out.println("System: " + name + " v" + version + " (" + category + ")");
            System.out.println("========================================");

            for (QualityDimension d : dimensions) {

                System.out.println("\n--- " + d.getName() + " [" + d.getIsoCode() + "] (Weight: " + d.getWeight() + ") ---");

                for (Criterion c : d.getCriteria()) {

                    String dir = c.getDirection().equalsIgnoreCase("higher") ?
                            "Higher is better" : "Lower is better";

                    System.out.println(
                            c.getMetricName() + ": " +
                                    c.getMeasuredValue() + " " + c.getUnit() +
                                    " -> Score: " + c.calculateScore() +
                                    " (" + dir + ")"
                    );
                }

                System.out.println(">> Dimension Score: " +
                        d.calculateDimensionScore() +
                        "/5 [" + d.getQualityLabel() + "]");
            }

            System.out.println("\n========================================");

            double overall = calculateOverallScore();

            String label;
            if (overall >= 4.5) label = "Excellent Quality";
            else if (overall >= 3.5) label = "Good Quality";
            else if (overall >= 2.5) label = "Needs Improvement";
            else label = "Poor Quality";

            System.out.println("OVERALL QUALITY SCORE: " + overall + "/5 [" + label + "]");

            System.out.println("\n========================================");
            System.out.println("GAP ANALYSIS (ISO/IEC 25010)");
            System.out.println("========================================");

            QualityDimension weakest = findWeakestDimension();
            double gap = 5.0 - weakest.calculateDimensionScore();

            System.out.println("Weakest Characteristic : " + weakest.getName() + " [" + weakest.getIsoCode() + "]");
            System.out.println("Score: " + weakest.calculateDimensionScore() + "/5  |  Gap: " + gap);
            System.out.println("Level: " + weakest.getQualityLabel());
            System.out.println(">> This characteristic requires the most improvement.");

            System.out.println("========================================");
        }
    }
