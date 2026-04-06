public class ConnectFour {

    public int checkForWinner(int[][] arr)
    {
        int winNum = 0;
        for(int row = 0; row < arr.length-3; row++)
        {
            for(int column = 0; column < arr[row].length;column++)
            {
                if(arr[row][column] == arr[row+1][column] && arr[row+1][column] == arr[row+2][column] && arr[row+2][column] == arr[row+3][column])
                {
                    winNum++;
                }
            }
        }
        for(int row = 0; row < arr.length; row++)
        {
            for(int column = 0; column < arr[row].length-3;column++)
            {
                if(arr[row][column] == arr[row][column+1] && arr[row][column+1] == arr[row][column+2] && arr[row][column+2] == arr[row][column+3])
                {
                    winNum++;
                }
            }
        }
        for(int row = 0; row < arr.length-3; row++)
        {
            for(int column = 0; column < arr[row].length-3;column++)
            {
                if(arr[row][column] == arr[row+1][column+1] && arr[row+1][column+1] == arr[row+2][column+2] && arr[row+2][column+2] == arr[row+3][column+3])
                {
                    winNum++;
                }
            }
        }
        for(int row = 0; row < arr.length-3; row++)
        {
            for (int column = 3; column < arr[row].length; column++) 
            {
                if (arr[row][column] == arr[row + 1][column - 1] && arr[row + 1][column - 1] == arr[row + 2][column - 2] && arr[row + 2][column - 2] == arr[row + 3][column - 3]) 
                {
                    winNum++;
                }
            }
        }
        return winNum;
    }
}
