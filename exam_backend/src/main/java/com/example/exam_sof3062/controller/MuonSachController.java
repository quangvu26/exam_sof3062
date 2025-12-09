package com.example.exam_sof3062.controller;

import com.example.exam_sof3062.dto.MuonSachReq;
import com.example.exam_sof3062.dto.MuonSachResp;
import com.example.exam_sof3062.entity.Sach;
import com.example.exam_sof3062.service.MuonSachService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/muon-sach")
public class MuonSachController {
    @Autowired
    MuonSachService muonSachService;

    @GetMapping("/hien-thi")
    public List<MuonSachResp> hienThi(){
        return muonSachService.getAll();
    }
    @GetMapping("/sach")
    public List<Sach> getAllSach(){
        return muonSachService.getSach();
    }
    @PostMapping("/add")
    public void addMuonSach(@RequestBody @Valid MuonSachReq muonSachReq){
        muonSachService.addMuonSach(muonSachReq);
    }
    @PutMapping("/update")
    public void updateMuonSach(@RequestBody @Valid MuonSachReq muonSachReq){
        muonSachService.updateMuonSach(muonSachReq);
    }

}
