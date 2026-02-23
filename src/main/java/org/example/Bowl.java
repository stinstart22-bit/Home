package org.example;

public class Bowl {
    private int foodAmount;
  public Bowl (int foodAmount){
  this.foodAmount=foodAmount;}
    public boolean decreaseFood(int amount) {
        if (amount <= foodAmount) {
            foodAmount = foodAmount - amount;
            return true;
        } else {
            return false;
        }
    }
    public void addFood (int amount){
        foodAmount = foodAmount + amount;
    }
    public int getFoodAmount() {
        return foodAmount;
    }
}