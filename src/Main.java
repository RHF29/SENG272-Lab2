import java.util.ArrayList;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        HashMap<String, ArrayList<SWSystem>> systems = SWSystemData.getAllSystems();

        ArrayList<SWSystem> webSystems = systems.get("Web");

        SWSystem shopSphere = webSystems.get(0);

        for (QualityDimension dimension : shopSphere.getDimensions()) {

            if (dimension.getName().equalsIgnoreCase("Functional Suitability")) {

                for (Criterion c : dimension.getCriteria()) {

                    if (c.getMetricName().equalsIgnoreCase("Functional Completeness Ratio"))
                        c.setMeasuredValue(94);

                    else if (c.getMetricName().equalsIgnoreCase("Functional Correctness Ratio"))
                        c.setMeasuredValue(91);
                }
            }

            else if (dimension.getName().equalsIgnoreCase("Reliability")) {

                for (Criterion c : dimension.getCriteria()) {

                    if (c.getMetricName().equalsIgnoreCase("Availability Ratio"))
                        c.setMeasuredValue(99.2);

                    else if (c.getMetricName().equalsIgnoreCase("Defect Density"))
                        c.setMeasuredValue(2.1);
                }
            }

            else if (dimension.getName().equalsIgnoreCase("Performance Efficiency")) {

                for (Criterion c : dimension.getCriteria()) {

                    if (c.getMetricName().equalsIgnoreCase("Response Time"))
                        c.setMeasuredValue(220);

                    else if (c.getMetricName().equalsIgnoreCase("CPU Utilisation Ratio"))
                        c.setMeasuredValue(38);
                }
            }

            else if (dimension.getName().equalsIgnoreCase("Maintainability")) {

                for (Criterion c : dimension.getCriteria()) {

                    if (c.getMetricName().equalsIgnoreCase("Test Coverage Ratio"))
                        c.setMeasuredValue(72);

                    else if (c.getMetricName().equalsIgnoreCase("Cyclomatic Complexity"))
                        c.setMeasuredValue(8.5);
                }
            }
        }

        shopSphere.printReport();
    }
}