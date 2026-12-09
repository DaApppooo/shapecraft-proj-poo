package modele.item;

public class ItemColor extends Item {
    Color color;
    
    public ItemColor(Color c)
    {
        color = c;
    }

    public void transform(Color add) { // faire varier la couleur suivant la couleur ajoutée

    }
    
    @Override
    public String toString()
    {
        return String.format("ItemColor(%s)", color.toString());
    }
    
    @Override
    public ItemColor clone() { return new ItemColor(color); }
}
