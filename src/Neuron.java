public class Neuron {

    double value;
    Neuron link;

    Neuron(double value, Neuron link) {
        this.value = value;
        this.link = link;
    }

    Neuron(double value){
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public Neuron getLink() {
        return link;
    }

    public void setLink(Neuron link) {
        this.link = link;
    }

    public double getLinkValue(){
        return link.getValue();
    }

    public void setLinkValue(double linkValue){
        link.setValue(linkValue);
    }

    public void computeValue(double input){
        value *= input;
    }
}
