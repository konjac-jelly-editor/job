package com.rudy6.rudy6;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class applicationrepository {
    private final JdbcTemplate jdbc;
    public applicationrepository(JdbcTemplate jdbcTemplate) {
        this.jdbc = jdbcTemplate;
    }
    public void createtableIfNotExists(){
        jdbc.execute("""
                CREATE TABLE IF NOT EXISTS applications (
                    id SERIAL PRIMARY KEY,
                    full_name VARCHAR(255) NOT NULL,
                    email VARCHAR(255) NOT NULL,
                    phone_number VARCHAR(20) NOT NULL,
                    age INT NOT NULL,
                    hours INT NOT NULL,
                    gpa FLOAT NOT NULL,
                    study VARCHAR(255) NOT NULL,
                    zip_code INT NOT NULL,
                    address VARCHAR(255) NOT NULL,
                    college VARCHAR(255) NOT NULL,
                    experience INT NOT NULL,
                    part_time BOOLEAN NOT NULL,
                    full_time BOOLEAN NOT NULL,
                    internship BOOLEAN NOT NULL
                )
        """);

        

    }
public void saveApplication(form application) {
    String sql = "INSERT INTO applications (full_name, email, phone_number, age, hours, gpa, study, zip_code, address, college, experience, part_time, full_time, internship)" +
            " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    jdbc.update(sql, application.getFullName(), application.getEmail(), application.getPhoneNumber(), application.getAge(), application.getHours(), application.getGpa(), application.getStudy(), application.getZipCode(), application.getAddress(), application.getCollege(), application.getExperience(), application.isPartime(), application.isFulltime(), application.isInternship());
}
public List<form> findAll() {
    String sql = "SELECT * FROM applications";
    return jdbc.query(sql, (rs, rowNum) -> {
        form application = new form();
        application.setFullName(rs.getString("full_name"));
        application.setEmail(rs.getString("email"));
        application.setPhoneNumber(rs.getString("phone_number"));
        application.setAge(rs.getInt("age"));
        application.setHours(rs.getInt("hours"));
        application.setGpa(rs.getFloat("gpa"));
        application.setStudy(rs.getString("study"));
        application.setZipCode(rs.getInt("zip_code"));
        application.setAddress(rs.getString("address"));
        application.setCollege(rs.getString("college"));
        application.setExperience(rs.getInt("experience"));
        application.setPartime(rs.getBoolean("part_time"));
        application.setFulltime(rs.getBoolean("full_time"));
        application.setInternship(rs.getBoolean("internship"));
        return application;
    });
    }
}
    

