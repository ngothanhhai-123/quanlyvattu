package ptit.quanlyvattu.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vatlieu")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VatLieu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 255)
    private String ten;

    @Column(length = 255)
    private String loai;

    @Column
    private Integer soluong;

    @Column(name = "khoid", nullable = false)
    private Integer khoid;
    // khoid cực kỳ quan trọng để lát nữa chúng ta làm logic phân mảnh
}