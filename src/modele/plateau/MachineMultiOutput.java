package modele.plateau;

import modele.item.ItemShape;

public abstract class MachineMultiOutput extends Machine
{
    public MachinePartialOutput[] alt_outputs;

    public MachineMultiOutput(boolean has_input, int alt_output_count)
    {
        super(has_input, true);
        alt_outputs = new MachinePartialOutput[alt_output_count];
    }

    protected void spawn_partial(
        Plateau p,
        int index,
        Point sub_pos,
        Point pos
    ) {
        assert alt_outputs == null;
        alt_outputs[index] = new MachinePartialOutput(this, dir, sub_pos, pos);
        p.setMachine(pos.x, pos.y, alt_outputs[index]);
    }

    // Checks if the output buffer is empty.
    @Override
    public boolean can_send()
    {
        assert has_output;
        for (MachinePartialOutput machine : alt_outputs)
        {
            if (!machine.can_send())
                return false;  
        }
        return output_buffer == null;
    }

    // Checks if the output buffer is empty.
    public boolean can_send(int index)
    {
        assert has_output;
        if (index > 0)
            return alt_outputs[index - 1].can_send();
        return output_buffer == null;
    }


    // Moves `item` into the output buffer.
    public void send(int index, ItemShape item)
    {
        if (index > 0)
        {
            alt_outputs[index - 1].send(item);
            return;
        }
        assert has_output && output_buffer != null;
        output_buffer = item;
    }

    @Override
    public void remove(Plateau p)
    {
        for (MachinePartialOutput machinePartialOutput : alt_outputs)
        {
            p.removeMachineRaw(machinePartialOutput);
        }
    }
}
