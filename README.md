# 📌 Job Post Management API  

A Spring Boot RESTful API for managing job postings. This project demonstrates **CRUD operations** with a PostgreSQL database, custom search queries, and structured layered architecture using **Controller-Service-Repository pattern**.  

---

## 🚀 Features  
- Add new job posts  
- Fetch all job posts  
- Fetch job post by ID  
- Update job post  
- Delete job post by ID  
- Search job posts by keyword (profile, description, tech stack)  
- Preload sample job data  

---

## 🏗️ Project Structure  
```bash
src/main/java/com/rahul/jobpost/
│
├── controller/         # REST API endpoints
├── service/            # Business logic layer
├── repository/         # JPA repository + custom query
├── model/              # Entity model (JobPostModel)
└── JobPostApplication  # Spring Boot starter class
```

---

## 🛠️ Tech Stack  
- **Java 17+**  
- **Spring Boot 3.x**  
- **Spring Data JPA**  
- **PostgreSQL**  
- **Lombok**  

---

## ⚙️ Setup Instructions  

### 1. Clone Repository  
```bash
git clone https://github.com/your-username/jobpost-api.git
cd jobpost-api
```

### 2. Configure Database  
Create a PostgreSQL database named `job_post`. Update credentials in `application.properties`:  

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/job_post
spring.datasource.username=postgres
spring.datasource.password=root
```

### 3. Run Application  
```bash
./mvnw spring-boot:run
```

The API will be available at:  
```
http://localhost:8080
```

---

## 📡 API Endpoints  

| Method | Endpoint                  | Description                           |
|--------|---------------------------|---------------------------------------|
| GET    | `/jobpost`                | Get all job posts                     |
| POST   | `/jobpost/loaddata`       | Load sample job posts                 |
| GET    | `/jobpost/{id}`           | Get job post by ID                    |
| POST   | `/jobpost`                | Add a new job post                    |
| PUT    | `/jobpost`                | Update an existing job post           |
| DELETE | `/jobpost/{id}`           | Delete job post by ID                 |
| GET    | `/jobpost/keyword/{word}` | Search job posts by keyword           |

---

## 📖 Example JSON (Job Post)  

```json
{
  "jobPostId": 8,
  "jobPostProfile": "Cloud Engineer",
  "jobPostDescription": "Responsible for cloud infrastructure and monitoring.",
  "jobPostTechStack": "AWS, Azure, GCP, Docker, Kubernetes",
  "requiredExperience": 3
}
```

---

## 🔍 Search Example  

**GET** `/jobpost/keyword/react`  

Returns all job posts where *profile, description, or tech stack* contains `react`.  

---

## 🧪 Postman Collection  

You can import the following Postman collection JSON file to test the APIs directly:  

📥 [JobPost.postman_collection.json](JobPost.postman_collection.json)  

### 👉 How to Import in Postman  
1. Open Postman.  
2. Click **Import**.  
3. Select the file `JobPost.postman_collection.json`.  
4. Start testing the endpoints!  

---

## 📜 License  
This project is licensed under the MIT License.  
