import { useEffect, useState } from 'react';
import api from './utils/api'; // Import file vũ khí bí mật vừa tạo

function App() {
  const [vatLieu, setVatLieu] = useState([]);

  useEffect(() => {
    // 💡 FE bây giờ chỉ cần gọi rất ngắn gọn, không cần quan tâm Header hay URL gốc!
    api.get('/vatlieu')
      .then((response) => {
        setVatLieu(response.data);
      })
      .catch((error) => {
        console.error("Lỗi lấy dữ liệu từ Backend:", error);
      });
  }, []);

  return (
    <div style={{ padding: '20px', fontFamily: 'sans-serif' }}>
      <h1>📦 Hệ Thống Quản Lý Vật Tư</h1>
      <h2>Danh sách Vật liệu (Chi nhánh 1)</h2>

      {vatLieu.length === 0 ? (
        <p>Chưa có dữ liệu vật liệu nào trong kho.</p>
      ) : (
        <table border="1" cellPadding="10" style={{ borderCollapse: 'collapse', width: '100%' }}>
          <thead>
            <tr style={{ backgroundColor: '#f2f2f2' }}>
              <th>ID</th>
              <th>Tên Vật Liệu</th>
              <th>Loại</th>
              <th>Số Lượng</th>
            </tr>
          </thead>
          <tbody>
            {vatLieu.map((vl) => (
              <tr key={vl.id}>
                <td>{vl.id}</td>
                <td>{vl.ten}</td>
                <td>{vl.loai}</td>
                <td>{vl.soluong}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default App;