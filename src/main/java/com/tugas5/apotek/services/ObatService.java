package com.tugas5.apotek.services;

import com.tugas5.apotek.models.Obat;
import com.tugas5.apotek.repositories.ObatRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ObatService {

    @Autowired
    private ObatRepository obatRepository;

    public List<Obat> getAllObat() {
        return obatRepository.findAll();
    }

    public void saveObat(Obat obat) {
        obatRepository.save(obat);
    }

    public void deleteObat(Integer id) {
        obatRepository.deleteById(id);
    }
}