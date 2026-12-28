package modele.plateau;

import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public abstract class MachineMultiOutput extends Machine
{
    public MachinePartialOutput[] alt_outputs;

    public MachineMultiOutput(boolean has_input, int alt_output_count)
    {
        super(has_input, true);
        alt_outputs = new MachinePartialOutput[alt_output_count];
    }

    // Moves `item` into the output buffer.
    public void send(int index, ItemShape item)
    {
        if (index > 0)
            return alt_outputs[index - 1].send(item);
        assert has_output && output_buffer != null;
        output_buffer = item;
    }

    @Override
    public void update()
    {
        super.update();
        // Before doing what the multi-input needs to do, we ensure every input
        // buffer has a chance to get filled.
        // Can cause partial inputs to be updated twice.
        for (MachinePartialInput machine : alt_inputs)
        {
            machine.update();
        }
    }
}
