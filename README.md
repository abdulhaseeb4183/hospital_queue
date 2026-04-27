# Hospital Queue Management System 🏥

A professional Java-based Desktop application for managing hospital patient queues efficiently using **Priority Queue (Max-Heap)** and **FIFO** triage logic.

## 🚀 Overview
This system is designed to streamline patient registration and queue management in a hospital setting. It allows receptionists to register patients with different priority levels (Emergency vs. Regular) and enables doctors to call the next patient based on medical urgency and arrival time.

## ✨ Key Features
- **Smart Triage System**: Uses a Priority Queue (Max-Heap) to ensure emergency cases are treated first.
- **Dynamic GUI**: A clean, modern Java Swing interface with real-time queue updates.
- **Dual Queue Support**: 
  - **Priority Queue**: For urgent/emergency patients.
  - **FIFO Queue**: For regular check-ups.
- **Patient Management**: Register patients with details like Name, Age, Gender, and Medical Condition.
- **Persistent Logic**: Robust backend logic handled by `HospitalQueueManager`.

## 🛠️ Technology Stack
- **Language**: Java
- **Framework**: Java Swing (AWT) for the Graphical User Interface.
- **Data Structures**: Priority Queue (Heap Implementation) and LinkedList.

## 📁 Project Structure
- `src/com/hospital/Main.java`: The entry point and GUI implementation.
- `src/com/hospital/queue/HospitalQueueManager.java`: Core logic for managing patient queues.
- `src/com/hospital/model/Patient.java`: Patient data model.

## 🏃 How to Run
1. Ensure you have **JDK 8 or higher** installed.
2. Clone the repository:
   ```bash
   git clone <repository-url>
   ```
3. Navigate to the project directory:
   ```bash
   cd hospital_queue
   ```
4. Compile the source files:
   ```bash
   javac -d bin src/com/hospital/model/Patient.java src/com/hospital/queue/HospitalQueueManager.java src/com/hospital/Main.java
   ```
5. Run the application:
   ```bash
   java -cp bin com.hospital.Main
   ```

## 📝 License
This project is open-source and available under the [MIT License](LICENSE).

**ScreenShots**
<img width="1918" height="1079" alt="Screenshot 2026-04-27 192257" src="https://github.com/user-attachments/assets/3e1348e9-0b9a-479b-9e2f-1643a5ce717a" />
<img width="1004" height="753" alt="Screenshot 2026-04-27 192442" src="https://github.com/user-attachments/assets/a2c4d801-b5c3-422d-9911-7f0d06872a9f" />
<img width="755" height="698" alt="Screenshot 2026-04-27 192513" src="https://github.com/user-attachments/assets/83fe762d-b7a6-4560-9870-f6bcb62d6e52" />


