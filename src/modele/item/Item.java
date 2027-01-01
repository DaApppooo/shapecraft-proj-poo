package modele.item;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Item
{
    private List<SubShape> tabSubShapes;

    public int layer_count()
    {
        return tabSubShapes.size() / 4;
    }

    public boolean equals(Item other)
    {
        if (other.tabSubShapes.size() != tabSubShapes.size())
            return false;
        for (int i = 0; i < tabSubShapes.size(); i++)
        {
            if (tabSubShapes.get(i).color != other.tabSubShapes.get(i).color)
                return false;
            if (tabSubShapes.get(i).shape != other.tabSubShapes.get(i).shape)
                return false;
        }
        return true;
    }
    
    public Shape[] getSubShapes(int l)
    {
        if (l*4+3 >= tabSubShapes.size())
            throw new IllegalStateException("Unexpected value: " + l);
        
        return new Shape[]
        {
            tabSubShapes.get(l*4 + 0).shape,
            tabSubShapes.get(l*4 + 1).shape,
            tabSubShapes.get(l*4 + 2).shape,
            tabSubShapes.get(l*4 + 3).shape
        };
    }

    @Override
    public String toString()
    {
        return "ItemShape(%s)".formatted(tabSubShapes.toString());
    }

    @Override
    public Item clone()
    {
        var other = new Item(new ArrayList<>(tabSubShapes.size()));
        for (SubShape subShape : tabSubShapes)
        {
            other.tabSubShapes.add(subShape.clone());
        }
        return other;
    }

    public Color[] getColors(int l)
    {
        if (l*4+3 >= tabSubShapes.size())
            throw new IllegalStateException("Unexpected value: " + l);

        return new Color[]
        {
            tabSubShapes.get(l*4 + 0).color,
            tabSubShapes.get(l*4 + 1).color,
            tabSubShapes.get(l*4 + 2).color,
            tabSubShapes.get(l*4 + 3).color
        };
    }

    private Item(List<SubShape> tabSubShapes)
    {
        this.tabSubShapes = tabSubShapes;
    }

    /**;
     * Initialisation des formes par chaîne de caractères
     * @param str : codage : (sous forme + couleur ) * (haut-droit, bas-droit, bas-gauche, haut-gauche) * 3 Layers
     *            str.length multiple de 4
     */
    public Item(String str)
    {
        tabSubShapes = new ArrayList<SubShape>();

        for (int i = 0; i < 4; i++)
        { // fait uniquement pour la première couche
            var subShape = new SubShape();
            switch (str.charAt(i*2)) {
                case 'C' : subShape.shape = Shape.Carre; break;
                case 'O' : subShape.shape = Shape.Circle; break;
                case '-' : subShape.shape = Shape.None;  break;
                default:
                    throw new IllegalStateException("Unexpected value: " + str.charAt(i));
            }

            switch (str.charAt((i*2 + 1))) {
                case 'r' : subShape.color = Color.Red;   break;
                case 'w' : subShape.color = Color.White; break;
                case 'b' : subShape.color = Color.Blue; break;
                case 'g' : subShape.color = Color.Green; break;
                case 'p' : subShape.color = Color.Purple; break;
                case 'c' : subShape.color = Color.Cyan; break;
                case 'y' : subShape.color = Color.Yellow; break;
                case 'B' : subShape.color = Color.Black; break;
                case '-' : subShape.color = null;        break;
                default:
                    throw new IllegalStateException("Unexpected value: " + str.charAt((i + 1)*2));
            }
            tabSubShapes.add(subShape);
        }
    }

    public void rotate()
    {
        int NUM = 4; //number of shape per layer
        int layer_number = tabSubShapes.size()/NUM;

        //parcourir every layers
        for (int i=0; i<layer_number; i++)
        {
            int index_first = i*NUM;
            //rotate this layer
            SubShape first_shape = tabSubShapes.get(index_first);
            for (int n=0; n<NUM-1; n++)
            {
                tabSubShapes.set(index_first + n, tabSubShapes.get(index_first + n + 1));
            }
            tabSubShapes.set(index_first + NUM-1, first_shape);
        }
    }

    public void stack(Item shape_sup)
    { // ShapeSup est empilé sur this
        tabSubShapes.addAll(shape_sup.tabSubShapes);
    }

    // Concat 'this' with 'shape' and puts the result in 'this'.
    // Returns true if the operation succeeded, false otherwise.
    // (because some shapes cannot be concatenated together)
    public boolean concat(Item other)
    {
        // First pass is to check that it's possible.
        for (int layer = 0; layer < Math.min(layer_count(), other.layer_count()); layer++)
        {
            for (int i = 0; i < 4; i++)
            {
                if (
                    tabSubShapes.get(layer*4+i).shape != Shape.None
                &&  other.tabSubShapes.get(layer*4+i).shape != Shape.None
                ) {
                    return false;
                }
            }
        }

        // Second pass we actually do it.
        for (int layer = 0; layer < Math.min(this.layer_count(), other.layer_count()); layer++)
        {
            for (int i = 0; i < 4; i++)
            {
                if (
                    tabSubShapes.get(layer*4+i).shape == Shape.None
                ) {
                    tabSubShapes.set(layer*4+i, other.tabSubShapes.get(layer*4+i));
                }
            }
        }
        // Add superfluous layers
        if (other.layer_count() > this.layer_count())
        {
            tabSubShapes.addAll(
                other.tabSubShapes.subList(this.layer_count()*4, other.layer_count()*4)
            );
        }
        return true;
    }

    public Item cut()
    {
        List<SubShape> cutted_subshapes = new ArrayList<>(tabSubShapes);

        for (int i=0; i<tabSubShapes.size(); i++)
        {
            boolean this_keep = (((i+1)%2)-1)<0;

            if (this_keep){
                cutted_subshapes.set(i, new SubShape());
            }else{
                tabSubShapes.set(i, new SubShape());
            }
        }
        return new Item(cutted_subshapes);
    }

    public void inversion()
    {
        int NUM = 2; //number of HALF shape per layer
        int layer_number = tabSubShapes.size()/NUM;

        //parcourir every layers
        for (int i=0; i<layer_number; i+=NUM){

            //[A][B] -> [B][A]

            //get datas of A
            SubShape shapeA = tabSubShapes.get(i);

            //set for bloc A
            tabSubShapes.set(i, tabSubShapes.get(i+1));

            //set for bloc B
            tabSubShapes.set(i+1, shapeA);
        }
    }

    public void color(Item other)
    {
        for (int layer = 0; layer < Math.min(this.layer_count(), other.layer_count()); layer++)
        {
            for (int i = 0; i < 4; i++)
            {
                var this_ss = tabSubShapes.get(layer*4 + i);
                var other_ss = other.tabSubShapes.get(layer*4 + i);
                if (this_ss.color != null)
                    this_ss.color = this_ss.color.mix(other_ss.color);
            }
        }
    }

}
