public abstract class Character {
   
    private String name;

    public Character(String name){
        this.name = name;
    }

    public abstract void attack();

    public void survive(){
        System.out.println("karakter bertahan");
    }

    public String getName(){
        return name;
    }

    public void setName(String Name){
        this.name = name;
    }
}
