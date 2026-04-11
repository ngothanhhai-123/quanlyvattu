package ptit.quanlyvattu.config;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

public class RoutingDataSource extends AbstractRoutingDataSource {
    @Override
    protected Object determineCurrentLookupKey() {
        // Trả về tên chi nhánh hiện tại (VD: "MASTER", "NODE_1")
        // Nếu không có, mặc định trả về MASTER
        String tenant = TenantContext.getCurrentTenant();
        return (tenant != null) ? tenant : "MASTER";
    }
}