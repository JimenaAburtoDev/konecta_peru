package model;

import javax.persistence.*;
import java.time.LocalDateTime;
public class cliente {
    private Long id_cliente;
    private String name;
    private String last_name;
    private String email;
    private String phone;
    private String status;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    public cliente() {
    }


    public Long getid_cliente() {
        return id_cliente;
    }

    public void setid_cliente (Long id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getname () {
        return name;
    }

    public String gestLast_name () {
        return last_name;
    }

    public void setLast_name (String Last_name) {
        this.Last_name = Last_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getphone() {
        return phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus (String Status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    Public LocalDateTime getUpdatedAt () {
        return updated_at;
    }













}
