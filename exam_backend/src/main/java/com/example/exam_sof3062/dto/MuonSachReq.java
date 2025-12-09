package com.example.exam_sof3062.dto;

import com.example.exam_sof3062.entity.Sach;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MuonSachReq {
    private Integer id;
    @NotBlank(message = "Nguoi muon sach khong duoc de trong")
    private String nguoiMuon;
    @NotNull(message = "So ngay muon khong duoc de trong")
    private Integer soNgayMuon;
    @NotNull(message = "Trang thai khong duo de trong")
    private Boolean daTra;
    @NotNull(message = "Sach khong duoc de trong")
    private Sach idSach;
}
