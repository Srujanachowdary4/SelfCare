# SelfCare
# 🌿 SelfCare Console Application: Personalized Wellness Guidance

Welcome to the **SelfCare Console Application** — a Java-based interactive wellness assistant that provides tailored self-care tips in a clean, emoji-enhanced terminal experience. Whether you're struggling with oily skin, hair fall, bloating, or body fatigue, this tool offers simple, categorized advice to help you feel your best.
## 💡 Project Overview
The SelfCare Console App is designed to deliver personalized self-care recommendations across four major wellness domains:
- 🧴 **Skin Care**
- 💇‍♀️ **Hair Care**
- 💪 **Body Care**
- 🥗 **Gut Health**
Users select their area of concern and receive home remedies and food suggestions based on their inputs. The program implements **Object-Oriented Programming (OOP)** principles for modular design, and logs all user activities for future reference.
---
## 🛠️ Features
- 🧠 Personalized wellness suggestions
- 🧼 Categorized issues (e.g., acne, dandruff, indigestion)
- 🔄 Menu-driven navigation with intuitive prompts
- 📝 Activity logging (text + CSV logs)
- 🎨 Emoji-enhanced UI for a friendly experience
- 🔍 Clean OOP architecture (abstraction, inheritance)
---
## 📂 Project Structure
```bash
SelfCareApp/
├── Main.java                 # Entry point, handles flow & logging
├── SelfCareArea.java         # Abstract base class for care areas
├── SkinCare.java             # Skin care remedies and suggestions
├── HairCare.java             # Hair care remedies and suggestions
├── BodyCare.java             # Body care remedies and suggestions
├── GutCare.java              # Gut health tips and remedies
├── logs/
│   ├── SkinCare_log.txt
│   ├── HairCare_log.txt
│   └── ...
├── users_log.csv             # Centralized user interaction log
└── README.md                # You're reading it!

