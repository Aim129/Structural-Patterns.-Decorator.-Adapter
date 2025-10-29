interface Beverage {
    String getDescription();
    double cost();
}

class Espresso implements Beverage {
    public String getDescription() {
        return "Эспрессо";
    }

    public double cost() {
        return 300.0;
    }
}

class Tea implements Beverage {
    public String getDescription() {
        return "Чай";
    }

    public double cost() {
        return 200.0;
    }
}

class Latte implements Beverage {
    public String getDescription() {
        return "Латте";
    }

    public double cost() {
        return 350.0;
    }
}


abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription();
    }

    public double cost() {
        return beverage.cost();
    }
}

class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Молоко";
    }

    public double cost() {
        return beverage.cost() + 50.0;
    }
}

class Sheker extends BeverageDecorator {
    public Sheker(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Сахар";
    }

    public double cost() {
        return beverage.cost() + 20.0;
    }
}

class Slivki extends BeverageDecorator {
    public Slivki(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Взбитые сливки";
    }

    public double cost() {
        return beverage.cost() + 70.0;
    }
}

class Syrup extends BeverageDecorator {
    public Syrup(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Сироп";
    }

    public double cost() {
        return beverage.cost() + 60.0;
    }
}


public class Main {
    public static void main(String[] args) {
        Beverage beverage1 = new Espresso();
        beverage1 = new Milk(beverage1);
        beverage1 = new Sheker(beverage1);
        beverage1 = new Slivki(beverage1);
        System.out.println(beverage1.getDescription() + " = " + beverage1.cost() + " тг");

        Beverage beverage2 = new Latte();
        beverage2 = new Syrup(beverage2);
        beverage2 = new Milk(beverage2);
        System.out.println(beverage2.getDescription() + " = " + beverage2.cost() + " тг");

        Beverage beverage3 = new Tea();
        beverage3 = new Sheker(beverage3);
        System.out.println(beverage3.getDescription() + " = " + beverage3.cost() + " тг");
    }
}
