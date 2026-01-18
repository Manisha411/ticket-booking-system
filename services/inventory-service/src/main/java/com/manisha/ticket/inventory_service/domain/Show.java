package com.manisha.ticket.inventory_service.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "shows")
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String showName;

    public Long getId() { return id; }

    public String getShowName() { return showName; }
    public void setShowName(String showName) { this.showName = showName; }
}
