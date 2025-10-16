public class Maze
{
	private char[][] Grid;
	private int Width;
	private int Height;
	private char[][] Solution;
	
	public Maze() //The example from the notes
	{
		Width = 8; Height = 8;
		char[][] temp = {
		{'x','o','o','o','x','o','o','o'},
		{'o','o','x','o','o','o','x','o'},
		{'o','x','x','x','x','x','x','o'},
		{'o','o','o','o','o','o','x','o'},
		{'x','o','o','o','x','o','x','o'},
		{'o','o','o','o','x','o','x','o'},
		{'f','x','x','x','x','x','x','o'},
		{'x','o','o','o','o','o','o','s'}};
		Grid = temp.clone();
		Solution = new char[Height][Width];
	}
	
	public Maze(int x) //The recitation questions
	{
		Width = 12; Height = 12;
		if(x == 1)
		{
			Width = 12; Height = 12;
			char[][] temp = {
			{'s', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x'},
			{'o', 'o', 'o', 'o', 'x', 'o', 'o', 'o', 'o', 'o', 'o', 'x'},
			{'x', 'x', 'x', 'o', 'x', 'o', 'x', 'x', 'x', 'x', 'o', 'x'},
			{'x', 'o', 'x', 'o', 'o', 'o', 'x', 'o', 'o', 'x', 'o', 'x'},
			{'x', 'o', 'x', 'x', 'x', 'x', 'x', 'o', 'x', 'x', 'o', 'x'},
			{'x', 'o', 'o', 'o', 'o', 'o', 'o', 'o', 'x', 'o', 'o', 'x'},
			{'x', 'x', 'x', 'x', 'x', 'x', 'x', 'o', 'x', 'o', 'x', 'x'},
			{'x', 'o', 'o', 'o', 'o', 'o', 'x', 'o', 'x', 'o', 'x', 'f'},
			{'x', 'o', 'x', 'x', 'x', 'o', 'x', 'o', 'x', 'o', 'x', 'o'},
			{'x', 'o', 'x', 'o', 'x', 'o', 'x', 'o', 'x', 'o', 'x', 'o'},
			{'x', 'o', 'x', 'o', 'x', 'o', 'x', 'o', 'o', 'o', 'o', 'o'},
			{'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x'}
			};
			Grid = temp.clone();
			Solution = new char[Height][Width];
		}
		
		else
		{
			Width = 10; Height = 10;	
			char[][] temp = {
			{'s', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x'},
			{'o', 'o', 'x', 'o', 'o', 'o', 'o', 'o', 'o', 'x'},
			{'x', 'o', 'x', 'o', 'x', 'x', 'x', 'x', 'o', 'x'},
			{'x', 'o', 'x', 'o', 'o', 'o', 'o', 'x', 'o', 'x'},
			{'x', 'o', 'x', 'o', 'x', 'x', 'o', 'x', 'o', 'x'},
			{'x', 'o', 'o', 'o', 'o', 'x', 'o', 'x', 'o', 'x'},
			{'x', 'o', 'x', 'x', 'o', 'x', 'x', 'x', 'o', 'x'},
			{'x', 'o', 'x', 'f', 'o', 'o', 'o', 'x', 'o', 'x'},
			{'x', 'o', 'x', 'x', 'x', 'x', 'o', 'x', 'o', 'x'},
			{'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x'}
			};
			Grid = temp.clone();
			Solution = new char[Height][Width];
		}
	}
	
	public void printMaze()
	{
		System.out.println("\nThe Maze:\n");
		for(int i = 0; i < Height; i++)
		{
			for(int j = 0; j < Width; j++)
				System.out.print(Grid[i][j]+ "\t");
			System.out.println();
		}
		System.out.println();
	}
	
	public void printSolution()
	{
		System.out.println("\nThe Solution:\n");
		for(int i = 0; i < Height; i++)
		{
			for(int j = 0; j < Width; j++)
				System.out.print(Solution[i][j]+ "\t");
			System.out.println();
		}
		System.out.println();
	}
	
	public boolean findPath(int y, int x)
	{
		if(y >= Height || y < 0 || x >= Width || x < 0) return false;
		if(Grid[y][x] == 's') Solution[y][x] = '@';
		if(Grid[y][x] == 'f') 
		{
			Solution[y][x]= '#';
			return true;
		}
		else if(Grid[y][x] == 'x') return false;
		else 
		{
			System.out.println("("+y+","+x+")");
			Grid[y][x] = 'x';
			if(findPath(y-1,x) || findPath(y+1,x) || findPath(y,x-1) || findPath(y,x+1))
			{
				if(Solution[y][x] != '@') Solution[y][x]= '*';
				return true;
			}	
			else return false;
		}
	}
	
	
	public static void main(String[] args)
	{
		Maze temp = new Maze(0);
		temp.printMaze();
		//System.out.println(temp.findPath(7,7)); //Start for lecture example
		System.out.println(temp.findPath(0,0)); //Start for recitation problems
		temp.printSolution();
	}
	
}