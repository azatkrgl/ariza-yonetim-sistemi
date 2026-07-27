package com.endustri.arizasistemi.repository;

import com.endustri.arizasistemi.entity.ArizaKaydi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArizaKaydiRepository extends JpaRepository<ArizaKaydi, Long> {
    
    // Admin paneli ve analiz ekranları için aktif/çözüldü durum filtrelemesi
    List<ArizaKaydi> findByArizaDurumu(String arizaDurumu);

}