package modele.plateau;

import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public abstract class MachineMultiInput extends Machine
{
    public MachinePartialInput[] alt_inputs;

    public MachineMultiInput(int alt_input_count, boolean has_output)
    {
        super(true, has_output);
        alt_inputs = new MachinePartialInput[alt_input_count];
    }

    protected void spawn_partial(
        Plateau p,
        int index,
        Point sub_pos,
        Point pos
    ) {
        assert alt_inputs == null;
        alt_inputs[index] = new MachinePartialInput(this, dir, sub_pos, pos);
        p.setMachine(pos.x, pos.y, alt_inputs[index]);
    }

    public boolean put(int index, ItemShape item)
    {
        if (index >= alt_inputs.length + 1)
            return false;
        if (index > 0)
            return alt_inputs[index-1].put(item);
        if (has_input && input_buffer == null)
        {
            input_buffer = item;
            return true;
        }
        return false;
    }

    // Just checks if there's something in all input buffers.
    // Pass in an index to check for a particular one.
    @Override
    public boolean check_input()
    {
        for (MachinePartialInput machine : alt_inputs) {
            if (!machine.check_input())
                return false;
        }
        return has_input && input_buffer != null;
    }

    // Just checks if there's something in the input buffer with the given index.
    public boolean check_input(int index)
    {
        if (index > 0)
            return alt_inputs[index - 1].check_input();
        return has_input && input_buffer != null;
    }
    
    // Retrieve the value from the input buffer and empty that buffer.
    public ItemShape poll_input(int index)
    {
        if (index > 0)
            return alt_inputs[index - 1].poll_input();
        assert has_input;
        var res = input_buffer;
        input_buffer = null;
        return res;
    }

    // If the input should not be taken out from the input buffer, you can put it back.
    public void put_back(int index, ItemShape item)
    {
        if (index > 0)
        {
            alt_inputs[index - 1].put_back(item);
            return;
        }
        assert has_input;
        input_buffer = item;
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

    @Override
    public void remove(Plateau p)
    {
        for (MachinePartialInput machinePartialInput : alt_inputs)
        {
            p.removeMachineRaw(machinePartialInput);   
        }
    }
}
