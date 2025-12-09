package com.example.exam_sof3062.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.Nationalized;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "muon_sach")
public class MuonSach {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 100)
    @Nationalized
    @Column(name = "nguoi_muon", length = 100)
    private String nguoiMuon;

    @Column(name = "so_ngay_muon")
    private Integer soNgayMuon;

    @Column(name = "da_tra")
    private Boolean daTra;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sach", referencedColumnName = "id")
    private Sach idSach;

}