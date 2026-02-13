public class citizen {

    private String citizenId;
    private String name;
    private String email;


    public citizen(String citizenId, String name, String email) {
        this.citizenId = citizenId;
        this.name = name;
        this.email = email;
    }


    public String getCitizenId() {
        return citizenId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Citizen ID: " + citizenId +
                ", Name: " + name +
                ", Email: " + email;
    }
}

