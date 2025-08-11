package mx.edu.itses.poo.ibmy.metodosvariable;

public class Prisioner {
    private String name;
    private double heigth;
    private int sentence;
    private Cell Cell;
    
    
    public Prisioner(){
        System.out.println("LLego al constructor");
    }
    public Prisioner(String name){
        this.name=name;
    }
    public Prisioner(String name,double heigth){
        this.name=name;
        this.heigth=heigth;
    }
    public Prisioner(String name,double heigth,int sentence){
        this.name=name;
        this.heigth=heigth;
        this.sentence=sentence;
    }
    public Prisioner(String name,double heigth,int sentence, Cell Cell){
        this.name=name;
        this.heigth=heigth;
        this.sentence=sentence;
        this.Cell = Cell;
    }
    public boolean isCellOpen() {
        return Cell.isIsOpen();  
    }
    public Cell getCell() {
        return Cell;  
    }
    
    
    
    
    public void prision() {
        
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHeigth() {
        return heigth;
    }

    public void setHeigth(double heigth) {
        this.heigth = heigth;
    }

    public int getSentence() {
        return sentence;
    }

    public void setSentence(int sentence) {
        this.sentence = sentence;
    }
}
