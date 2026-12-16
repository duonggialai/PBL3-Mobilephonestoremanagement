package com.devteria.demo03.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    int categoryid;
    LocalDate created_date;
    LocalDate modified_date;
    int price;
    int quantity;
    int total_rating;
    int total_sold;
    String created_by;
    String modified_by;
    String battery;
    String bluetooth;
    String color;
    String cpu;
    String description;
    String front_camera;
    String name;
    String ram;
    String rear_camera;
    String rom;
    String screen;
    String sim_slot;
    String status;
    String warranty;
    String weight;
    String main_image_url;

    public String getMain_image_url() {
        return com.devteria.demo03.utils.ImageUrl.forClient(main_image_url);
    }

    @ManyToOne
    @JoinColumn(name = "supplierid")
    @JsonIgnore // hoặc @JsonBackReference nếu cần
    private Suppliers supplier;

    @Column(name = "supplierid", insertable = false, updatable = false)
    private int supplierid;

    @OneToMany(mappedBy = "product", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @JsonIgnore
    private List<Cartitems> cartItems;

    @OneToMany(mappedBy = "product", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @JsonIgnore
    private List<Orderdetails> orderDetails;

    @OneToMany(mappedBy = "product", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @JsonIgnore
    private List<Reviews> reviews;

    @OneToMany(mappedBy = "product", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @JsonManagedReference
    private List<Productimages> productImages;


}
