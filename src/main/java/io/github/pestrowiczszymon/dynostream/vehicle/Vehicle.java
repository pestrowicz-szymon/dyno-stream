package io.github.pestrowiczszymon.dynostream.vehicle;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicle")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String make;

    private String model;

    private Integer productionYear;

    private String info;

    @Column(nullable = false)
    private Integer massKg;

    private Integer declaredPowerHp;

    private Integer declaredTorqueNm;

    protected Vehicle() {}

    public Vehicle(Integer massKg) {
        this.massKg = massKg;
    }

    public Long getId() {
        return id;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public Integer getProductionYear() {
        return productionYear;
    }

    public String getInfo() {
        return info;
    }

    public Integer getMassKg() {
        return massKg;
    }

    public Integer getDeclaredPowerHp() {
        return declaredPowerHp;
    }

    public Integer getDeclaredTorqueNm() {
        return declaredTorqueNm;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setProductionYear(Integer productionYear) {
        this.productionYear = productionYear;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public void setMassKg(Integer massKg) {
        this.massKg = massKg;
    }

    public void setDeclaredPowerHp(Integer declaredPowerHp) {
        this.declaredPowerHp = declaredPowerHp;
    }

    public void setDeclaredTorqueNm(Integer declaredTorqueNm) {
        this.declaredTorqueNm = declaredTorqueNm;
    }
}
