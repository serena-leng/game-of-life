import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LifeCell
{
    /** the current state (alive or dead) of a particular cell */
	private boolean aliveNow;

	/** the next state / generation (alive or dead) of a particular cell */
    private boolean aliveNext;
    
    private boolean randomC;

    public LifeCell()
    {
        aliveNow = false;
        aliveNext = false;
        randomC = false;
    }

    public boolean isAliveNow() { return aliveNow; }

    public void    setAliveNow(boolean a) { aliveNow = a; }

    public boolean isAliveNext() { return aliveNext; }

    public void    setAliveNext(boolean a) { aliveNext = a; }
    
    public void setRandomC(boolean a) { randomC = a; }
    
    public boolean getRandomC() { return randomC; }
}
