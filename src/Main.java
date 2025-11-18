import java.util.List;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        Grid grid = new Grid();

        List<Integer> a = grid.inputs();

        int size_l1 = a.size();
        int size_l2 = size_l1/4;
        int size_l3 = size_l2/5;
        int size_l4 = 3;   // For the 3 letters

        Neuron[] layer1 = new Neuron[size_l1];
        Neuron[] layer2 = new Neuron[size_l2];
        Neuron[] layer3 = new Neuron[size_l3];
        Neuron[] layer4 = new Neuron[size_l4];

        double[][] w1 = weights(layer1,  layer2);
        double[][] w2 = weights(layer2, layer3);
        double[][] w3 = weights(layer3,  layer4);

        for(int i = 0; i < size_l1; i++){
            layer1[i] = new Neuron(a.get(i));
        }
        for (int i = 0; i < size_l2; i++) {
            layer2[i] = new Neuron(0.0);
        }
        for (int i = 0; i < size_l3; i++) {
            layer3[i] = new Neuron(0.0);
        }
        for (int i = 0; i < size_l4; i++) {
            layer4[i] = new Neuron(0.0);
        }
        calculate(layer1, layer2, layer3, layer4, w1, w2, w3);

        for(Neuron n : layer4){
            System.out.println(n.value);
        }
    }

    static void layerCalculation(Neuron[] prevLayer, Neuron[] nextLayer, double[][] weights, double bias) {
        for (int i = 0; i < nextLayer.length; i++) {
            double sum = bias;
            for (int j = 0; j < prevLayer.length; j++) {
                sum += weights[i][j] * prevLayer[j].value;
            }
            nextLayer[i].value = sigmoid(sum);
        }
    }

    static double sigmoid(double x) {
        return 1 / (1 + Math.exp(-x));
    }

    static double[][] weights(Neuron[] layer1, Neuron[] layer2) {
        int size_l1 = layer1.length;
        int size_l2 = layer2.length;

        double[][] weights = new double[size_l2][size_l1];
        double limit = Math.sqrt(6.0 / (size_l1 + size_l2));

        Random rand = new Random(98765);

        for (int i = 0; i < size_l2; i++) {      // neuron in next layer
            for (int j = 0; j < size_l1; j++) {   // neuron in previous layer
                // rand.nextDouble() -> [0,1), scale to [-limit, +limit]
                weights[i][j] = (rand.nextDouble() * 2.0 * limit) - limit;
            }
        }

        return weights;
    }

    static void calculate(
            Neuron[] layer1,
            Neuron[] layer2,
            Neuron[] layer3,
            Neuron[] layer4,
            double[][] w1,
            double[][] w2,
            double[][] w3) {

        layerCalculation(layer1, layer2, w1, 0);
        layerCalculation(layer2, layer3, w2, 0);
        layerCalculation(layer3, layer4, w3, 0);
    }
}