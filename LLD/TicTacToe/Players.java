public class Players{
    private String name;
    private Symbol symbol;

    public Players(String name, Symbol symbol){
        this.name = name;
        this.symbol = symbol;
    }

    public Symbol getSymbol(){
        return symbol;
    }
    public String getName(){
        return name;
    }
}