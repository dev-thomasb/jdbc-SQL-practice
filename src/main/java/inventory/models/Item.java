package inventory.models;

import java.math.BigDecimal;
//Right now item does nothing
public class Item {
    private int id;
    private String name;
    private BigDecimal price;
    private int quantity;

    public Item(int id, String name, BigDecimal price, int quantity) {
        setId(id);
        setName(name);
        setPrice(price);
        setQuantity(quantity);
    }

    public Item(){}

    public BigDecimal getTotalPrice() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public int getQuantity() {
        return quantity;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("\tID can't be negative");
        }
        this.id = id;
    }
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("\tName can't be empty");
        }
        this.name = name.trim();
    }

    public void setPrice(BigDecimal price) {
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("\tPrice can't be negative");
        }
        this.price = price;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("\tQuantity can't be negative");
        }
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "\tItem: " + name + " || Price: $" + price
                + " || Quantity: " + quantity + " || Total: $" + getTotalPrice();
    }
}
