# 🏛️ Alaska State Senate Scraper

## 📘 Project Overview
This project is a **Java-based web scraping application** that extracts information about Alaska State Senators from the official [Alaska State Legislature website](https://akleg.gov/senate.php).  
It uses **Selenium WebDriver** for browser automation and **Jackson** for saving the extracted data into a structured JSON file.


## 🧰 Tech Stack
- **Language:** Java  
- **Libraries:** Selenium, Jackson, WebDriverManager  
- **Build Tool:** Maven  
- **Browser Driver:** ChromeDriver  
- **IDE Used:** IntelliJ IDEA


## 🧩 Features
- Automatically opens the Alaska State Legislature Senate page.  
- Extracts senator names and their profile links.  
- Visits each senator’s profile page to collect:  
  - Name  
  - Title  
  - Party  
  - Address  
  - Phone number  
  - Email  
  - Website link  
- Saves all extracted data in a formatted **JSON file (`senators.json`)**.


## 📂 Project Structure
Scraper/
│
├── src/
│ └── main/
│ └── java/
│ └── com/
│ └── scraper/
│ ├── SenateScraper.java
│ └── Senator.java
│
├── pom.xml
├── senators.json
└── README.md


## 🧾 Notes
-This scraper waits for elements dynamically using WebDriverWait for stability.
-It uses ChromeOptions for headless and sandbox-safe operation.
-JSON serialization is handled with Jackson ObjectMapper.
-Error handling is implemented to prevent crashes if certain fields are missing.


## ⏱️ Time Taken

Total Time: 5 hours

# Breakdown:
Setup and environment configuration
Writing core scraper
Testing and debugging
Documentation and submission


### ✍️ Author
Name: Saumya Taneja
Email: saumyataneja07@gmail.com
GitHub: https://github.com/Saumyataneja7

Date Completed: 05/11/2025
