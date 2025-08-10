public class Complaint
{
   private   String Username;
   private  String problem;
   private String phno;
   private String status ="pending";

    public void setPhno(String phno) {
        this.phno = phno;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public void setProblem(String problem) {
        this.problem = problem;
    }

    public String getPhno() {
        return phno;
    }

    public String getProblem() {
        return problem;
    }

    public String getStatus() {
        return status;
    }

    public String getUsername() {
        return Username;
    }
}
