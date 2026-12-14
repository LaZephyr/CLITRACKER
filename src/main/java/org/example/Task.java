package org.example;
import java.time.LocalDateTime;


public class Task {
    private int id;
    private String description;
    private String status;
    private String creatAt;
    private String updateAt;



    public Task(int id, String description, String status ){
        this.id = id;
        this.description = description;
        this.status = "todo";
        this.creatAt = LocalDateTime.now().toString();
        this.updateAt = this.creatAt;
    }

    public Task(int id, String description, String status, String creatAt, String updateAt){
        this.id = id;
        this.description = description;
        this.status = status;
        this.creatAt = creatAt;
        this.updateAt = updateAt;
    }

    public int getId(){
        return id;
    }

    public String getDescription(){
        return description;
    }

    public String getStatus(){
        return  status;
    }

    public String getCreatAt(){
        return  creatAt;
    }

    public String getUpdateAt(){
        return  updateAt;
    }

    public void setDescription(String description){
        this.description = description;
        this.updateAt = LocalDateTime.now().toString();
    }

    public void setStatus(String status){
        this.status = status;
        this.updateAt = LocalDateTime.now().toString();
    }

    public  void setDesStatus(String description, String status){
        this.description = description;
        this.status = status;
        this.updateAt= LocalDateTime.now().toString();
    }

    public  void display (){
        System.out.print("\n-----------------");
        System.out.print("\nID : " + id);
        System.out.print("\ndescription : " + description);
        System.out.print("\nstatus : " + status);
        System.out.print("\ncreatAt : " + creatAt);
        System.out.print("\nupdateAt : " + updateAt);
    }
}
