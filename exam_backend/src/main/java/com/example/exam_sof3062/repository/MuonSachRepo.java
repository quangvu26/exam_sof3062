package com.example.exam_sof3062.repository;

import com.example.exam_sof3062.entity.MuonSach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MuonSachRepo extends JpaRepository<MuonSach,Integer> {
}
