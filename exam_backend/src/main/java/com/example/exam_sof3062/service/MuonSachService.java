package com.example.exam_sof3062.service;

import com.example.exam_sof3062.dto.MuonSachReq;
import com.example.exam_sof3062.dto.MuonSachResp;
import com.example.exam_sof3062.entity.MuonSach;
import com.example.exam_sof3062.entity.Sach;
import com.example.exam_sof3062.repository.MuonSachRepo;
import com.example.exam_sof3062.repository.SachRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MuonSachService {
    @Autowired
    SachRepo sachRepository;

    @Autowired
    MuonSachRepo muonSachRepository;

    public List<MuonSachResp> getAll(){
        return muonSachRepository.findAll().stream().map(MuonSachResp::new).toList();
    }

    public List<Sach> getSach(){
        return sachRepository.findAll();
    }
    public void addMuonSach(MuonSachReq muonSachReq){
        MuonSach muonSach = new MuonSach();
        BeanUtils.copyProperties(muonSachReq,muonSach);
        muonSachRepository.save(muonSach);
    }
    public void updateMuonSach(MuonSachReq muonSachReq){
        MuonSach muonSach = new MuonSach();
        BeanUtils.copyProperties(muonSachReq,muonSach);
        muonSachRepository.save(muonSach);
    }
}
