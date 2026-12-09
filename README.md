# FizzBuzz Team (Section 04)

โครงการงานกลุ่ม **Lab#3 กิจกรรมที่ 3.3: Working with collaborators**
วิชา CP353004 Software Engineering ปีการศึกษา 2/2569 วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น

## เกี่ยวกับโครงการ

โปรแกรม **Fizz Buzz** พัฒนาด้วยภาษา **Java** ตามกระบวนการ **Test-Driven Development (TDD)**
และใช้ **JUnit 5** สำหรับ Unit testing โดยโปรแกรมแสดงเลขจำนวนเต็ม 1-100 ด้วยเงื่อนไขดังนี้

| เงื่อนไข | ผลลัพธ์ |
|---|---|
| ผลคูณของ 3 | `Fizz` |
| ผลคูณของ 5 | `Buzz` |
| ผลคูณของทั้ง 3 และ 5 | `FizzBuzz` |
| อื่น ๆ | แสดงตัวเลขนั้น |

ตัวอย่าง: `1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz, ...`

## สมาชิกและหน้าที่

| ชื่อ | หน้าที่ | Branch |
|---|---|---|
| ชินวัตร แสนเมือง | Buzz (ผลคูณของ 5) | `Chinnawat_4008` |
| ภูริ ตั้งพงษ์ | Fizz (ผลคูณของ 3) | `Phuri_0868` |
| พชรพงศ์ สาหล่อน | FizzBuzz (ผลคูณของ 3 และ 5) | `Phatcharapong_4147` |

## โครงสร้างโปรเจกต์

```
.
├── README.md
├── About_Author.md          # ข้อมูลผู้จัดทำของสมาชิกแต่ละคน
├── AboutMyTeam/
│   └── TeamWorkflow.md      # รายละเอียดทีมและกระบวนการทำงานร่วมกัน
└── Project/
    ├── FizzRule.java / FizzRuleTest.java
    ├── BuzzRule.java / BuzzRuleTest.java
    ├── FizzBuzzRule.java / FizzBuzzRuleTest.java
    ├── FizzBuzzGame.java / FizzBuzzGameTest.java   # รวมกฎทั้งหมดและสร้างผลลัพธ์ 1-100
    └── Main.java                                   # จุดเริ่มต้นของโปรแกรม
```

## วิธีรันโปรแกรม

ต้องมี JDK 17 ขึ้นไป

```bash
cd Project
javac Main.java FizzBuzzGame.java FizzRule.java BuzzRule.java FizzBuzzRule.java
java Main
```

หรือเปิดโฟลเดอร์ใน VS Code (ติดตั้ง Extension Pack for Java) แล้วกด Run ที่ `Main.java`

## วิธีรันเทสต์

เปิดโฟลเดอร์ใน VS Code ไปที่แถบ **Testing** เลือก JUnit Jupiter แล้วกด **Run All**
เทสต์ทั้งหมดต้องผ่านก่อน merge เข้า `main` ทุกครั้ง

## กระบวนการทำงานของทีม

- แต่ละคนทำงานบน branch ของตนเอง (`ชื่อจริง_รหัส4ตัวท้าย`) และไม่ commit ลง `main` โดยตรง
- พัฒนาแบบ TDD: **Red** (เขียนเทสต์ที่ยังไม่ผ่าน), **Green** (เขียนโค้ดให้ผ่าน), **Refactor** (ปรับโค้ดให้สะอาด)
- Merge เข้า `main` เมื่อเทสต์ผ่านทั้งหมด หากเกิด conflict ให้แก้ร่วมกันในทีม

รายละเอียดเพิ่มเติมอยู่ที่ [AboutMyTeam/TeamWorkflow.md](AboutMyTeam/TeamWorkflow.md)
