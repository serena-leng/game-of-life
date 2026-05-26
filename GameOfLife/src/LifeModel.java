import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import javax.swing.Timer;

public class LifeModel implements ActionListener
{

	/*
	 *  This is the Model component.
	 */

	private static int SIZE = 60;
	private LifeCell[][] grid;

	LifeView myView;
	Timer timer;

	/** Construct a new model using a particular file */
	public LifeModel(LifeView view, String fileName) throws IOException
	{       
		int r, c;
		grid = new LifeCell[SIZE][SIZE];
		for ( r = 0; r < SIZE; r++ )
			for ( c = 0; c < SIZE; c++ )
				grid[r][c] = new LifeCell();

		if ( fileName == null ) //use random population
		{                                           
			for ( r = 0; r < SIZE; r++ )
			{
				for ( c = 0; c < SIZE; c++ )
				{
					if ( Math.random() > 0.85) //15% chance of a cell starting alive
						grid[r][c].setAliveNow(true);
				}
			}
		}
		else
		{                 
			Scanner input = new Scanner(new File(fileName));
			int numInitialCells = input.nextInt();
			for (int count=0; count<numInitialCells; count++)
			{
				r = input.nextInt();
				c = input.nextInt();
				grid[r][c].setAliveNow(true);
			}
			input.close();
		}

		myView = view;
		myView.updateView(grid);

	}

	/** Constructor a randomized model */
	public LifeModel(LifeView view) throws IOException
	{
		this(view, null);
	}

	/** pause the simulation (the pause button in the GUI */
	public void pause()
	{
		timer.stop();
	}

	/** resume the simulation (the pause button in the GUI */
	public void resume()
	{
		timer.restart();
	}

	/** run the simulation (the pause button in the GUI */
	public void run()
	{
		timer = new Timer(50, this);
		timer.setCoalesce(true);
		timer.start();
	}

	public void reset() {
//		System.out.println("reset clicked lifemodel");
		timer.stop();
		int r, c;
		grid = new LifeCell[SIZE][SIZE];
		for ( r = 0; r < SIZE; r++ )
			for ( c = 0; c < SIZE; c++ )
				grid[r][c] = new LifeCell();

		for ( r = 0; r < SIZE; r++ )
		{
			for ( c = 0; c < SIZE; c++ )
			{
				if ( Math.random() > 0.85) //15% chance of a cell starting alive
					grid[r][c].setAliveNow(true);
			}
		}
		myView.updateView(grid);
	}
	
	public void rand() {
		for (int r = 0; r < SIZE; r++) {
	        for (int c = 0; c < SIZE; c++) {
	            grid[r][c].setRandomC(!grid[r][c].getRandomC());
	        }
	    }
		myView.updateView(grid);
	}

	/** called each time timer fires */
	public void actionPerformed(ActionEvent e)
	{
		oneGeneration();
		for (int r = 0; r < grid.length; r++) {
			for (int c = 0; c < grid[0].length; c++) {
				grid[r][c].setAliveNow(grid[r][c].isAliveNext());
				grid[r][c].setAliveNext(false);
			}
		}
		myView.updateView(grid);
	}

	/** main logic method for updating the state of the grid / simulation */
	private void oneGeneration()
	{
		//Riddle answer: phone, stone, drone
		for (int r = 0; r < grid.length; r++) {
			for (int c = 0; c < grid[0].length; c++) {
				grid[r][c].setAliveNext(aliveNext(r, c));
			}
		}
	}

	private boolean aliveNext(int r, int c) {
		int count = 0;

		for (int i = r - 1; i < r + 2; i++) {
			for (int j = c - 1; j < c + 2; j++) {
				if (i >= 0 && i < grid.length && j >= 0 && j < grid[0].length && !(i == r && j == c)) {
					count += grid[i][j].isAliveNow() ? 1 : 0;
				}
			}
		}
		//check: [up][left], [up][c], [up][right], [r][left], [r][right], [down][left], [down][c], [down][right]
		//if corner, check 3. if edge, check 5. else check all 
		if (grid[r][c].isAliveNow()) {
			return (count == 2 || count == 3);
		} else {
			return (count == 3);
		}

	}
}

