package modele.item;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ItemShape extends Item {
    private List<SubShape> tabSubShapes;
    private List<Color> tabColors;

    public int layer_count()
    {
        return tabSubShapes.size() / 4;
    }
    
    public SubShape[] getSubShapes(int l)
    {
        if (l*4+3 >= tabSubShapes.size())
            throw new IllegalStateException("Unexpected value: " + l);
        
        return new SubShape[]
        {
            tabSubShapes.get(l*4 + 0),
            tabSubShapes.get(l*4 + 1),
            tabSubShapes.get(l*4 + 2),
            tabSubShapes.get(l*4 + 3)
        };
    }

    @Override
    public String toString()
    {
        return "ItemShape(%s, %s)".formatted(tabSubShapes.toString(), tabColors.toString());
    }

    @Override
    public ItemShape clone()
    {
        var other = new ItemShape(new ArrayList<>(), new ArrayList<>());
        other.tabColors.addAll(tabColors);
        other.tabSubShapes.addAll(tabSubShapes);
        return other;
    }

    public Color[] getColors(int l)
    {
        if (l*4+3 >= tabSubShapes.size())
            throw new IllegalStateException("Unexpected value: " + l);

        return new Color[]
        {
            tabColors.get(l*4 + 0),
            tabColors.get(l*4 + 1),
            tabColors.get(l*4 + 2),
            tabColors.get(l*4 + 3)
        };
    }

    private ItemShape(List<SubShape> tabSubShapes, List<Color> tabColors)
    {
        this.tabSubShapes = tabSubShapes;
        this.tabColors = tabColors;
    }

    /**;
     * Initialisation des formes par chaîne de caractères
     * @param str : codage : (sous forme + couleur ) * (haut-droit, bas-droit, bas-gauche, haut-gauche) * 3 Layers
     *            str.length multiple de 4
     */
    public ItemShape(String str)
    {
        tabSubShapes = new ArrayList<SubShape>();
        tabColors = new ArrayList<Color>();

        for (int i = 0; i < 4; i++)
        { // fait uniquement pour la première couche
            switch (str.charAt(i*2)) {
                case 'C' : tabSubShapes.add(SubShape.Carre); break;
                case 'O' : tabSubShapes.add(SubShape.Circle); break;
                case '-' : tabSubShapes.add(SubShape.None);  break;
                default:
                    throw new IllegalStateException("Unexpected value: " + str.charAt(i));
            }

            switch (str.charAt((i*2 + 1))) {
                case 'r' : tabColors.add(Color.Red);   break;
                case 'w' : tabColors.add(Color.White); break;
                case 'b' : tabColors.add(Color.Blue); break;
                case 'g' : tabColors.add(Color.Green); break;
                case '-' : tabColors.add(null);        break;
                default:
                    throw new IllegalStateException("Unexpected value: " + str.charAt((i + 1)*2));
            }
        }
    }

    // TODO : écrire l'ensemble des fonctions de transformation souhaitées, définir les paramètres éventuels (sens, axe, etc.)
    public void rotate()
    {
        int NUM = 4; //number of shape per layer
        int layer_number = tabSubShapes.size()/NUM;

        //parcourir every layers
        for (int i=0; i<layer_number; i++){
            int index_first = i*NUM;
            //rotate this layer
            SubShape first_shape = tabSubShapes.get(index_first);
            Color first_color = tabColors.get(index_first);
            for (int n=0; n<NUM-1; n++) {
                tabSubShapes.set(index_first + n, tabSubShapes.get(index_first + n + 1));
                tabColors.set(index_first + n, tabColors.get(index_first + n + 1));
            }
            tabSubShapes.set(index_first + NUM-1, first_shape);
            tabColors.set(index_first + NUM-1, first_color);
        }
    }

    public void stack(ItemShape shape_sup)
    { // ShapeSup est empilé sur this
        tabSubShapes.addAll(shape_sup.tabSubShapes);
        tabColors.addAll(shape_sup.tabColors);
    }

    // Concat 'this' with 'shape' and puts the result in 'this'.
    // Returns true if the operation succeeded, false otherwise.
    // (because some shapes cannot be concatenated together)
    public boolean concat(ItemShape other)
    {
        // First pass is to check that it's possible.
        for (int layer = 0; layer < Math.min(layer_count(), other.layer_count()); layer++)
        {
            for (int i = 0; i < 4; i++)
            {
                if (
                    tabSubShapes.get(layer*4+i) != SubShape.None
                &&  other.tabSubShapes.get(layer*4+i) != SubShape.None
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
                    tabSubShapes.get(layer*4+i) == SubShape.None
                ) {
                    tabSubShapes.set(layer*4+i, other.tabSubShapes.get(layer+4*i));
                    tabColors.set(layer*4+i, other.tabColors.get(layer+4*i));
                }
            }
        }
        // Add superfluous layers
        if (other.layer_count() > this.layer_count())
        {
            tabSubShapes.addAll(
                other.tabSubShapes.subList(this.layer_count()*4, other.layer_count()*4)
            );
            tabColors.addAll(
                other.tabColors.subList(this.layer_count()*4, other.layer_count()*4)
            );
        }
        return true;
    }

    public ItemShape cut()
    {
        List<SubShape> cutted_subshapes = new ArrayList<>(tabSubShapes);

        for (int i=0; i<tabSubShapes.size(); i++)
        {
            boolean this_keep = (((i+1)%2)-1)<0;

            if (this_keep){
                cutted_subshapes.set(i, SubShape.None);
            }else{
                tabSubShapes.set(i, SubShape.None);
            }
        }
        return new ItemShape(cutted_subshapes, tabColors);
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
            Color colorA = tabColors.get(i);

            //set for bloc A
            tabSubShapes.set(i, tabSubShapes.get(i+1));
            tabColors.set(i, tabColors.get(i+1));

            //set for bloc B
            tabSubShapes.set(i+1, shapeA);
            tabColors.set(i+1, colorA);
        }
    }

    public void color(Color c)
    {
        for (int i = 0; i < 4; i++)
        {
            tabColors.set(i, tabColors.get(i).mix(c));
        }
    }

}
