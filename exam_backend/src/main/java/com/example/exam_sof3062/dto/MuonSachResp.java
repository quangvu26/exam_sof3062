package com.example.exam_sof3062.dto;

import com.example.exam_sof3062.entity.MuonSach;
import com.example.exam_sof3062.entity.Sach;
import lombok.Data;

@Data
public class MuonSachResp {
    private Integer id;
    private String nguoi_muon;
    private Integer so_ngay_muon;
    private Boolean da_tra;
    private String ten_sach;
    private String tac_gia;

    public MuonSachResp(MuonSach muonSach) {
        this.id = muonSach.getId();
        this.nguoi_muon = muonSach.getNguoiMuon();
        this.so_ngay_muon = muonSach.getSoNgayMuon();
        this.da_tra = muonSach.getDaTra();
        this.ten_sach = muonSach.getIdSach().getTenSach();
        this.tac_gia = muonSach.getIdSach().getTacGia();
    }
}
