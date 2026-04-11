package ptit.quanlyvattu.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TenantFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Trong thực tế khi có Form Login, bạn sẽ giải mã chuỗi JWT Token ở đây để lấy ra mã chi nhánh của user.
        // Nhưng để test nhanh luồng phân tán lúc này, chúng ta giả lập bằng cách yêu cầu Frontend gửi kèm một Header tên là "X-Tenant-ID".
        String tenantId = request.getHeader("X-Tenant-ID");

        if (tenantId != null && !tenantId.isEmpty()) {
            // Gán nhánh cơ sở dữ liệu dựa trên Header
            TenantContext.setCurrentTenant(tenantId);
        } else {
            // Nếu không có Header, mặc định chọc vào DB Trụ sở chính
            TenantContext.setCurrentTenant("MASTER");
        }

        try {
            // Cho phép Request đi tiếp vào Controller
            filterChain.doFilter(request, response);
        } finally {
            // CỰC KỲ QUAN TRỌNG: Phải dọn dẹp bộ nhớ sau khi xử lý xong
            TenantContext.clear();
        }
    }
}