package com.example.exam_sof3062.repository;

import com.example.exam_sof3062.entity.Sach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SachRepo extends JpaRepository<Sach,Integer> {
}
