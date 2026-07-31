# 673380408-2-Lab05_Spring_Been_Scope

*** วิธีรันโปรแกรม ***

รันด้วย Command Prompt:
1. พิมพ์ mvn package ก่อน
2. เมื่อการ package สำเร็จ พิมพ์ mvn spring-boot:run
3. หากต้องการหยุดการทำงาน กด Ctrl + C

รันด้วย Visual Code:
1. พิมพ์ mvn spring-boot:run ลงไปใน terminal
2. หากต้องการหยุดการทำงาน กด Ctrl + C

ตัวอย่างการเรียก API
- ใช้แอพ Postman
1. กด New แล้วเลือก HTTP
2. ในหน้าของแอพ จะมีช่องให้เลือกคำสั่งได้ระหว่าง GET, POST, PUT, DELETE, และอื่นๆ
3. ให้เลือกคำสั่งที่ต้องการ แล้วใส่ลิ้งค์ เช่น [GET] https://localhost:8080/coffees
4. หากเป็น POST กับ PUT จะมีช่องด้านล่างที่สามารถใส่โค้ดเป็นไฟล์ JSON ได้อีกที
