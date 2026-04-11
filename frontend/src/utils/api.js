import axios from 'axios';

// Tạo một "bản sao" của axios chuyên dùng cho project này
const api = axios.create({
    baseURL: 'http://localhost:8080/api', // Trỏ thẳng vào port của Spring Boot
    timeout: 10000,
});

// THUẬT TOÁN ĐÁNH CHẶN (Interceptor)
// Trước khi bất kỳ request nào bay từ FE xuống BE, nó phải đi qua trạm kiểm soát này
api.interceptors.request.use(
    (config) => {
        // Tạm thời hardcode là NODE_1 để team FE thiết kế giao diện trước.
        // Sau này khi làm Form Login xong, bạn bảo FE đổi thành lấy từ localStorage.
        // Ví dụ: const tenantId = localStorage.getItem('tenantId');
        const tenantId = 'NODE_1';

        if (tenantId) {
            // Tự động nhét mã chi nhánh vào Header
            config.headers['X-Tenant-ID'] = tenantId;
        }

        // CHUẨN BỊ CHO BƯỚC BẢO MẬT: Nhét Token JWT (Nếu có)
        // const token = localStorage.getItem('token');
        // if (token) {
        //     config.headers['Authorization'] = `Bearer ${token}`;
        // }

        return config;
    },
    (error) => {
        return Promise.reject(error);
    }
);

export default api;