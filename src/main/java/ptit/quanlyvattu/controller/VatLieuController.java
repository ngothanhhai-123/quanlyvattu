package ptit.quanlyvattu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ptit.quanlyvattu.entity.VatLieu;
import ptit.quanlyvattu.repository.VatLieuRepository;

import java.util.List;

@RestController
@RequestMapping("/api/vatlieu")
@CrossOrigin("*") // Cho phép Frontend (Vite) gọi API không bị lỗi CORS
public class VatLieuController {

    @Autowired
    private VatLieuRepository vatLieuRepository;

    // API Test: Lấy tất cả vật liệu
    @GetMapping
    public ResponseEntity<List<VatLieu>> getAllVatLieu() {
        return ResponseEntity.ok(vatLieuRepository.findAll());
    }

    // API Test: Thêm mới vật liệu
    @PostMapping
    public ResponseEntity<VatLieu> createVatLieu(@RequestBody VatLieu vatLieu) {
        return ResponseEntity.ok(vatLieuRepository.save(vatLieu));
    }
}