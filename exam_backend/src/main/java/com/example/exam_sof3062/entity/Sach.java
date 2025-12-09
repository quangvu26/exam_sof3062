package com.example.exam_sof3062.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.Nationalized;

import java.util.LinkedHashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sach")
public class Sach {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 150)
    @Nationalized
    @Column(name = "ten_sach", length = 150)
    private String tenSach;

    @Size(max = 100)
    @Nationalized
    @Column(name = "tac_gia", length = 100)
    private String tacGia;

}