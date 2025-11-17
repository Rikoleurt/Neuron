import javax.print.attribute.standard.NumberOfInterveningJobs;
import java.util.List;
import java.util.Random;

class Main {
    static void main(String[] args) {
        Grid grid = new Grid();
//        grid.getColorFromAllPixels();
        grid.printBinaryRepresentation();

        List<Integer> values;
        values = grid.inputs();

        Neuron[] firstLayer = new Neuron[values.size()];
        Neuron[] secondLayer = new Neuron[values.size() / 4];
        Neuron[] thirdLayer = new Neuron[secondLayer.length / 23];
        Neuron[] fourthLayer = new Neuron[(thirdLayer.length + 2) / 10];

        // Initiate the neurons with random value
//        System.out.println("--------------------------First Layer-------------------------");
        addRandomValues(firstLayer);
//        System.out.println("--------------------------Second Layer-------------------------");
        addRandomValues(secondLayer);
//        System.out.println("--------------------------Third Layer-------------------------");
        addRandomValues(thirdLayer);
//        System.out.println("--------------------------Fourth Layer-------------------------");
        addRandomValues(fourthLayer);

        System.out.println("---------------- Computing first layer... ----------------");

        double numerator1 = 0;
        double denominator1 = firstLayer.length;
        double mean1 = 0;
        double result1 = 0;

        for (int i = 0; i < firstLayer.length; i++) {
            double currentValue = firstLayer[i].getValue();
            double input = values.get(i);
            result1 += input * currentValue;
            numerator1 = result1;
            mean1 = numerator1 / denominator1;
        }

        System.out.println(" Mean1 = " + numerator1 + "/" + denominator1 + " = " + mean1);


        System.out.println("---------------- Computing second layer... ----------------");

        double mean2 = 0;
        double result2 = 0;
        double numerator2 = 0;
        double denominator2 = secondLayer.length;

        for (Neuron n2 : secondLayer) {
            double currentValue = n2.getValue();
            double input = mean1 * currentValue;
            n2.setValue(input);
            result2 += n2.getValue();
            numerator2 = result2;
            mean2 = numerator2 / denominator2;
        }

        System.out.println(" Mean2 = " + numerator2 + "/" + denominator2 + " = " + mean2);
        System.out.println("---------------- Computing third layer... ----------------");

        double mean3 = 0;
        double result3 = 0;
        double numerator3 = 0;
        double denominator3 = thirdLayer.length;

        for(Neuron n3 : thirdLayer){
            double currentValue = n3.getValue();
            double input = mean2 * currentValue;
            n3.setValue(input);
            result3 += n3.getValue();
            numerator3 = result3;
            mean3 = numerator3 / denominator3;
        }

        System.out.println(" Mean3 = " + numerator3 + "/" + denominator3 + " = " + mean3);

        System.out.println("---------------- Computing last layer... ----------------");

        for(Neuron n4 : fourthLayer){
            double currentValue = n4.getValue();
            System.out.println(currentValue);
            double input = mean3 * currentValue;
            n4.setValue(input);
        }
    }

    static void addRandomValues(Neuron[] neurons) {
        for (int i = 0; i < neurons.length; i++) {
            Random rand = new Random();
            double random = rand.nextDouble(0, 1);
            Neuron neuron = new Neuron(random);
            neurons[i] = neuron;
        }
    }
}