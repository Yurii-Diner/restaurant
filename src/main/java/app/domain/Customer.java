package app.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Customer {

    private Long id;
    private String name;
    private boolean active;
    private List<Dish> dishes = new ArrayList<>();

    public Customer(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public List<Dish> getDishes() {
        return dishes;
    }

    public boolean isActive() {
        return active;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return active == customer.active && Objects.equals(id, customer.id) && Objects.equals(name, customer.name) && Objects.equals(dishes, customer.dishes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, active, dishes);
    }

    @Override
    public String toString() {
        String info = String.format("id - %d, name - %s, active - %s",
                id, name, active ? "yes" : "no");
        StringBuilder builder = new StringBuilder();
        builder.append(info);
        builder.append("dishes");
        dishes.forEach(x -> builder.append(" ").append(x.getTitle()));
        return builder.toString();
    }
}
