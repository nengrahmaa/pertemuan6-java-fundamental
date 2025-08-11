# Java Fundamental - Pertemuan 6

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
![GitHub repo size](https://img.shields.io/github/repo-size/nengrahmaa/pertemuan6-java-fundamental?style=for-the-badge)
![GitHub last commit](https://img.shields.io/github/last-commit/nengrahmaa/pertemuan6-java-fundamental?style=for-the-badge)
![GitHub stars](https://img.shields.io/github/stars/nengrahmaa/pertemuan6-java-fundamental?style=for-the-badge)
![GitHub forks](https://img.shields.io/github/forks/nengrahmaa/pertemuan6-java-fundamental?style=for-the-badge)

**Materi:** Abstract Class, Interface & Overloading

---

## Deskripsi  
Repository ini berisi kode latihan **Pertemuan 6 Java Fundamental**.  
Materi berfokus pada konsep **Abstract Class, Interface, dan Method Overloading**, meliputi:

- Membuat **abstract class** dan mengimplementasikannya pada subclass
- Membuat dan mengimplementasikan **interface**
- Menggunakan **method overloading** untuk membuat beberapa method dengan nama sama tapi parameter berbeda
- Menerapkan konsep **polymorphism** melalui abstract class dan interface

## Teknologi  
- **Bahasa**: Java  
- **JDK**: Minimal JDK 8  
- **IDE**: Bebas (Eclipse, IntelliJ IDEA, VS Code, NetBeans, dll.)  

## Struktur Program  
struktur file:  

pertemuan6-java-fundamental/  
├── bin/  
│   ├── App.class  
│   ├── Character.class  
│   ├── Enemy.class  
│   └── Hero.class  
├── src/  
│   ├── App.java  
│   ├── Characcter.java  
│   ├── Enemy.java    
│   └── Hero.java   
└── README.md  



**Penjelasan File:**  
- **src/** → Berisi file sumber (.java) yang mencakup:
    - **Character.java** → Abstract class yang menjadi blueprint untuk Hero dan Enemy.
    - **Hero.java** → Subclass dari Character yang mengimplementasikan method abstract dan mungkin interface tertentu.
    - **Enemy.java** → Subclass dari Character dengan perilaku yang di-override.
    - **App.java** → Kode utama untuk membuat objek, memanggil method, dan mendemonstrasikan abstract class, interface, dan overloading.  
- **bin/** → Berisi hasil compile file `.java` menjadi `.class`.

## Cara Menjalankan  
1. Pastikan Java Development Kit (JDK) sudah terpasang di komputer  
2. Clone repository ini:
   ```bash
   git clone https://github.com/nengrahmaa/pertemuan6-java-fundamental.git
3. Masuk ke folder project:
   ```bash
   cd pertemuan6-java-fundamental
   ```
4. Compile seluruh file Java (termasuk yang ada di folder model):
   ```bash
   javac -d bin src/*.java
   ```
5. Jalankan program:
   ```bash
   java -cp bin App
   ```
