package ptit.quanlyvattu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ptit.quanlyvattu.entity.VatLieu;

import java.util.List;

@Repository
public interface VatLieuRepository extends JpaRepository<VatLieu, Integer> {
    // Thêm hàm mẫu để tìm vật liệu theo kho (chi nhánh)
    List<VatLieu> findByKhoid(Integer khoid);
}