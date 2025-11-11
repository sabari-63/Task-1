
public class Pizza {
 
    private int price;

    private Boolean veg;

    private int extraCheesePrice = 100;
    private int extraToppingsadded = 150;
    private int backpackprice = 20;

    public Pizza (Boolean veg ){
        this.veg =veg;
        if(this.veg){
            this.price = 300;
        }else {
            this.price = 400;

        }
        }
        public void addExtraCheese(){
            System.out.println("Extra Cheese Added");
            this.price += extraCheesePrice;
        }
         public void addExtraToppings(){
            System.out.println("Extra Toppings Added");
            this.price += extraToppingsadded;

            }
            public void takeAway(){
                System.out.println("Take Away Added");
                this.price += backpackprice;
            }
            public void getBill(){
                System.out.println(this.price);
            }
         }