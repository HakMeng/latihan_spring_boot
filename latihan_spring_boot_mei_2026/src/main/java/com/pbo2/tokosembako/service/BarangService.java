package com.pbo2.tokosembako.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pbo2.tokosembako.model.Barang;
import com.pbo2.tokosembako.repository.BarangRepository;

@Service
public class BarangService {

        private final BarangRepository barangRepository;
    
    public BarangService(BarangRepository barangRepository) {
        this.barangRepository = barangRepository;
    }
    
    public List<Barang> findAll() {
        return barangRepository.findAll();
    }
    
    public Barang findByKode(String kodeBarang) {
        return barangRepository.findByKodeBarang(kodeBarang);
    }
    
    public void save(Barang barang) {
        barangRepository.save(barang);
    }
    
    public void update(Barang barangBaru) {
        // JPA's save works for both insert and update
        if (barangRepository.existsById(barangBaru.getKodeBarang())) {
            barangRepository.save(barangBaru);
        }
    }
    
    public void delete(String kodeBarang) {
        barangRepository.deleteById(kodeBarang);
    }
}