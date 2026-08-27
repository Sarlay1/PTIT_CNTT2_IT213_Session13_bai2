# Bài 2 - Thiết Kế Bộ Lọc Phòng Vệ 3 Lớp & Bóc Tách Log

## Nội dung
- LogisticsSecurityValidator: kiểm tra SQL và Path Traversal.
- LogIncidentDTO: Record chứa dữ liệu incident và PII masking.
- LogParser: bóc tách log thô.
- LogisticsSecurityValidatorTest: 4 test case bắt buộc.
- DemoRunner: chạy thử trực tiếp.

## Kết quả minh chứng
```text
===== TEST CASE 1 =====
SELECT * FROM deliveries WHERE hub_code = 'HN-01' LIMIT 100

===== TEST CASE 2 =====
SecurityException: SQL contains dangerous characters.

===== TEST CASE 3 =====
SecurityException: Path traversal detected.

===== TEST CASE 4 =====
LogIncidentDTO[timestamp=2026-08-21T08:30:15, serviceName=sorting-hub-hn, hubCode=HN-01, trackingCode=RK-2026-001, maskedCustomer=N*** A*** (091****678), errorMessage=Delivery delayed]
```

## Lưu ý
Project dùng Java 21 và JUnit 5. Có thể copy các file vào project Spring Boot hiện tại.
