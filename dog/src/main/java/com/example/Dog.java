package com.example;

// POJO: cada atributo = una clave del JSON {"message": "...", "status": "..."}
public class Dog {
    private String message; // URL de la imagen
    private String status;  // "success" si todo fue bien

    public Dog() { } // Jackson NECESITA el constructor vacío

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Dog [message=" + message + ", status=" + status + "]";
    }
}
