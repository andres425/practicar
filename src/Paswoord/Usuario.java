package Paswoord;

public class Usuario {
    private String name;
    private String password;
    private String email;
    
    public Usuario(String name, String passwword, String email){
        this.name=name;
        this.password=passwword;
        this.email=email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("el nombre debe contener algo");
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPaswword(String password) {
        if (password != null && password.trim().length() >= 8) {
            this.password = password;
        } else {
            System.out.println("la contraseña debe ser de minimo 8 caracteres");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("el email debe contener un @");
        }
    }

    void mostrarInformacion(){

        System.out.println("el nombre es :"+getName());
        System.out.println("la contraseña es :"+getPassword());
        System.out.println("el email es :"+ getEmail());

    }
}
