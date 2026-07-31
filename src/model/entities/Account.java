package model.entities;

import java.util.Objects;

public class Account {

    private Integer id;
    private String owner;
    private Double balance;
    private Agency agency;
    
    public Account() {}

    public Account(Integer id, String owner, Double balance, Agency acency) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
        this.agency = acency;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    @Override
    public String toString() {
        return "[ Id = " + id + ", Owner = " + owner + ", Balance = " + balance + ", AgencyId = " + agency + "].";
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Account other = (Account) obj;
        return Objects.equals(id, other.id);
    }
}
