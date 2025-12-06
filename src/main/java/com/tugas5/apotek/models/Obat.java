package com.tugas5.apotek.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "obat")
public class Obat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String namaObat;
    private Long price;
    private String description;
}