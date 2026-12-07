package Puzzles;

public class Letter {

    private int number;
    private int sumOfNumberAppears;

    public Letter(int number, int sumOfNumberAppears) {
        this.number = number;
        this.sumOfNumberAppears = sumOfNumberAppears;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getSumOfNumberAppears() {
        return sumOfNumberAppears;
    }

    public void setSumOfNumberAppears(int sumOfNumberAppears) {
        this.sumOfNumberAppears = sumOfNumberAppears;
    }

    public String toString(){
        return "value: "+number+" appeared "+sumOfNumberAppears;
    }
}
