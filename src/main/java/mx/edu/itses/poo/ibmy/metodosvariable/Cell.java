package mx.edu.itses.poo.ibmy.metodosvariable;
public class Cell {
    private String name;
    private boolean isOpen;
    private static String quality;
    public void Setquality(String quality){
        Cell.quality = quality;
    }
    public String setquality(String quality){
        Cell.quality = quality;
        return quality;
    }
    
    public Cell(){

    }
    public Cell(String name){
        this.name = name;
    }
    public Cell(String name,boolean isOpen){
    this.name = name;
    this.isOpen = isOpen;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isIsOpen() {
        return isOpen;
    }

    public void setIsOpen(boolean isOpen) {
        this.isOpen = isOpen;
    }
        
}

