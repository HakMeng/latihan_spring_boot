package com.pbo2.tokosembako.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pbo2.tokosembako.model.Barang;   

@Repository
public interface BarangRepository extends JpaRepository<Barang, String> {

    Barang findByKodeBarang(String kodeBarang);
    
    List<Barang> findByNamaBarangContainingIgnoreCase(String namaBarang);
    
    List<Barang> findByKategori(String kategori);
    
    List<Barang> findByHargaLessThanEqual(Double harga);
    
    List<Barang> findByStokLessThan(Integer stok);
}