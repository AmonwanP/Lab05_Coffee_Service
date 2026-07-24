# Lab 05: Coffee Menu Service

## วิธีการรันโปรเจกต์ (How to run)

1. เปิด Terminal ในโฟลเดอร์โปรเจกต์
2. ตั้งค่าสิทธิ์การรันไฟล์สำหรับ macOS:
   ```bash
   chmod +x mvnw

   1. สั่งรันโปรเจกต์

        ./mvnw spring-boot:run

ตัวอย่างการใช้งาน API (cURL Commands)

   1. ดูเมนูทั้งหมด (GET /coffees)
        
        curl http://localhost:8080/coffees

   2. ดูเมนูตาม ID (GET /coffees/{id})
    
        curl http://localhost:8080/coffees/1

   3. เพิ่มเมนูใหม่ (POST /coffees)
        
        curl -X POST http://localhost:8080/coffees \
        -H "Content-Type: application/json" \
        -d '{"name":"Cappuccino","price":60.0}'

   4. แก้ไขเมนู (PUT /coffees/{id}):
        
        curl -X PUT http://localhost:8080/coffees/2 \
        -H "Content-Type: application/json" \
        -d '{"name":"Latte","price":50.0}'

   5. ลบเมนู (DELETE /coffees/{id}):
        
        curl -X DELETE http://localhost:8080/coffees/3
