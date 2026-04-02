package com.route.tictactoe;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView player1ScoreTextview;
    TextView player2ScoreTextview;
   // Button plyagnbtn;
    ConstraintLayout rootLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        player1ScoreTextview=findViewById(R.id.player_1_score);
        player2ScoreTextview=findViewById(R.id.player_2_score);
        rootLayout=findViewById(R.id.root_element);
       Button plyagnbtn=findViewById(R.id.play_again_button);
      //  plyagnbtn=findViewById(R.id.play_again_button);
      //  plyagnbtn.setOnClickListener(new View.OnClickListener());
        initializeBoardState();

    }
    int counter=0;
    int player1Score=0;
    int player2Score=0;
    String playerSympol;
    ArrayList<String> boardState;
    void initializeBoardState()
    {
        //setting wininng lines invisible

        View winline147 = findViewById(R.id.winline147);
        winline147.setVisibility(View.INVISIBLE);
        View winline159 = findViewById(R.id.winline159);
        winline159.setVisibility(View.INVISIBLE);
        View winline258 = findViewById(R.id.winline258);
        winline258.setVisibility(View.INVISIBLE);
        View winline357 = findViewById(R.id.winline357);
        winline357.setVisibility(View.INVISIBLE);
        View winline369 = findViewById(R.id.winline369);
        winline369.setVisibility(View.INVISIBLE);
        View winline123 = findViewById(R.id.winline123);
        winline123.setVisibility(View.INVISIBLE);
        View winline456 = findViewById(R.id.winline456);
        winline456.setVisibility(View.INVISIBLE);
        View winline789 = findViewById(R.id.winline789);
        winline789.setVisibility(View.INVISIBLE);

        boardState=new ArrayList<>();
        for(int i=0;i<9;i++)
        {
            boardState.add("");
        }
        for(int i=0;i<rootLayout.getChildCount();i++)
        {
          View view=  rootLayout.getChildAt(i);
          if(view instanceof Button)
          {
              ((Button) view).setText("");
          }
        }
    }
    public void onPlayerClick(View view)
    {
        Button clickedButton = (Button) view;
        if(!clickedButton.getText().toString().isEmpty())
        {
            return;
        }
        if(counter%2==0)//player x turn
     {//write  x
         playerSympol="X";
        clickedButton.setText("X");
     }else
     {//write o
       playerSympol="O";
      clickedButton.setText("O");
     }
        counter++;
      writePlayerSympolInState(view.getId(),playerSympol);
     if (checkWinner("X"))
     {   //X is winner
         //increase score
         //reinitialise game
         //toast says x won
         //change colour for buttons



         Toast.makeText(this,"X won",Toast.LENGTH_SHORT).show();
        player1Score+=1;
        // initializeBoardState();
        counter=0;
     }
     else if (checkWinner("O"))
      {
          //O is winner
          //increase score
          //reinitialise game
          //toast says o won
          Toast.makeText(this,"O won",Toast.LENGTH_SHORT).show();
          player2Score+=1;
          //initializeBoardState();
          counter=0;
      }else if(counter==9){
         //draw
         //toast says draw
         Toast.makeText(this,"Draw",Toast.LENGTH_SHORT).show();
        // initializeBoardState();
         counter=0;
     }
        player1ScoreTextview.setText(""+player1Score);
        player2ScoreTextview.setText(""+player2Score);
 

    }
    //["x","x","x",
    //"","","",
    //"","",""]



    boolean checkWinner(String playerCode)
    {
        //check rows
        for(int i=0;i<9;i+=3)
        {
            if (    boardState.get(i).equals(playerCode)&&
                    boardState.get(i+1).equals(playerCode)&&
                    boardState.get(i+2).equals(playerCode))
            {

                if (i<=2)
                {

                    Button btn1= findViewById(R.id.btn1);
                    btn1.setTextColor(Color.GREEN);

                    Button btn2= findViewById(R.id.btn2);
                    btn2.setTextColor(Color.GREEN);

                    Button btn3= findViewById(R.id.btn3);
                    btn3.setTextColor(Color.GREEN);

                    Button btn4= findViewById(R.id.btn4);
                    btn4.setClickable(false);

                    Button btn5= findViewById(R.id.btn5);
                    btn5.setClickable(false);

                    Button btn6= findViewById(R.id.btn6);
                    btn6.setClickable(false);

                    Button btn7= findViewById(R.id.btn7);
                    btn7.setClickable(false);

                    Button btn8= findViewById(R.id.btn8);
                    btn8.setClickable(false);

                    Button btn9= findViewById(R.id.btn9);
                    btn9.setClickable(false);

                    View winline123 = findViewById(R.id.winline123);
                    winline123.setVisibility(View.VISIBLE);

                }  if (i>=3 &&i<=5) {
                    Button btn4= findViewById(R.id.btn4);
                    btn4.setTextColor(Color.GREEN);

                    Button btn5= findViewById(R.id.btn5);
                    btn5.setTextColor(Color.GREEN);

                    Button btn6= findViewById(R.id.btn6);
                    btn6.setTextColor(Color.GREEN);

                    Button btn1= findViewById(R.id.btn1);
                    btn1.setClickable(false);

                    Button btn2= findViewById(R.id.btn2);
                    btn2.setClickable(false);

                    Button btn3= findViewById(R.id.btn3);
                    btn3.setClickable(false);

                    Button btn7= findViewById(R.id.btn7);
                    btn7.setClickable(false);

                    Button btn8= findViewById(R.id.btn8);
                    btn8.setClickable(false);

                    Button btn9= findViewById(R.id.btn9);
                    btn9.setClickable(false);

                    View winline456 = findViewById(R.id.winline456);
                    winline456.setVisibility(View.VISIBLE);

                }
                 if(i>5)
                {
                    Button btn7= findViewById(R.id.btn7);
                    btn7.setTextColor(Color.GREEN);

                    Button btn8= findViewById(R.id.btn8);
                    btn8.setTextColor(Color.GREEN);

                    Button btn9= findViewById(R.id.btn9);
                    btn9.setTextColor(Color.GREEN);

                    Button btn4= findViewById(R.id.btn4);
                    btn4.setClickable(false);

                    Button btn5= findViewById(R.id.btn5);
                    btn5.setClickable(false);

                    Button btn6= findViewById(R.id.btn6);
                    btn6.setClickable(false);

                    Button btn1= findViewById(R.id.btn1);
                    btn1.setClickable(false);

                    Button btn2= findViewById(R.id.btn2);
                    btn2.setClickable(false);

                    Button btn3= findViewById(R.id.btn3);
                    btn3.setClickable(false);

                    View winline789 = findViewById(R.id.winline789);
                    winline789.setVisibility(View.VISIBLE);

                }



                // ((Button) btn1).setBackgroundColor(Color.GREEN);
                //view.invalidate();

             return true;
            }
        }
        //check coulmns
        for(int i=0;i<3;i+=1)
        {
            if (    boardState.get(i).equals(playerCode)&&
                    boardState.get(i+3).equals(playerCode)&&
                    boardState.get(i+6).equals(playerCode))
            {
                /*
                 x , ,
                 x , ,
                 x , ,
                 */
                if (i==0)
                {
                    Button btn1= findViewById(R.id.btn1);
                    btn1.setTextColor(Color.GREEN);

                    Button btn4= findViewById(R.id.btn4);
                    btn4.setTextColor(Color.GREEN);

                    Button btn7= findViewById(R.id.btn7);
                    btn7.setTextColor(Color.GREEN);

                    Button btn2= findViewById(R.id.btn2);
                    btn2.setClickable(false);

                    Button btn5= findViewById(R.id.btn5);
                    btn5.setClickable(false);

                    Button btn6= findViewById(R.id.btn6);
                    btn6.setClickable(false);

                    Button btn3= findViewById(R.id.btn3);
                    btn3.setClickable(false);

                    Button btn8= findViewById(R.id.btn8);
                    btn8.setClickable(false);

                    Button btn9= findViewById(R.id.btn9);
                    btn9.setClickable(false);

                     View winline147 = findViewById(R.id.winline147);
                     winline147.setVisibility(View.VISIBLE);

                }  if (i==1) {
                Button btn2= findViewById(R.id.btn2);
                btn2.setTextColor(Color.GREEN);

                Button btn5= findViewById(R.id.btn5);
                btn5.setTextColor(Color.GREEN);

                Button btn8= findViewById(R.id.btn8);
                btn8.setTextColor(Color.GREEN);

                Button btn1= findViewById(R.id.btn1);
                btn1.setClickable(false);

                Button btn4= findViewById(R.id.btn4);
                btn4.setClickable(false);

                Button btn3= findViewById(R.id.btn3);
                btn3.setClickable(false);

                Button btn7= findViewById(R.id.btn7);
                btn7.setClickable(false);

                Button btn6= findViewById(R.id.btn6);
                btn6.setClickable(false);

                Button btn9= findViewById(R.id.btn9);
                btn9.setClickable(false);

                View winline258 = findViewById(R.id.winline258);
                winline258.setVisibility(View.VISIBLE);

            }
                if(i==2)
                {
                    Button btn3= findViewById(R.id.btn3);
                    btn3.setTextColor(Color.GREEN);

                    Button btn6= findViewById(R.id.btn6);
                    btn6.setTextColor(Color.GREEN);

                    Button btn9= findViewById(R.id.btn9);
                    btn9.setTextColor(Color.GREEN);

                    Button btn4= findViewById(R.id.btn4);
                    btn4.setClickable(false);

                    Button btn5= findViewById(R.id.btn5);
                    btn5.setClickable(false);

                    Button btn7= findViewById(R.id.btn7);
                    btn7.setClickable(false);

                    Button btn1= findViewById(R.id.btn1);
                    btn1.setClickable(false);

                    Button btn2= findViewById(R.id.btn2);
                    btn2.setClickable(false);

                    Button btn8= findViewById(R.id.btn8);
                    btn8.setClickable(false);

                    View winline369 = findViewById(R.id.winline369);
                    winline369.setVisibility(View.VISIBLE);

                }


                return true;
            }
        }
        //check diagonal
        /*
       {  x , ,
          , x ,
          , , x }
        */
        if (    boardState.get(0).equals(playerCode)&&
                boardState.get(4).equals(playerCode)&&
                boardState.get(8).equals(playerCode))
        {

                Button btn1= findViewById(R.id.btn1);
                btn1.setTextColor(Color.GREEN);

                Button btn5= findViewById(R.id.btn5);
                btn5.setTextColor(Color.GREEN);

                Button btn9= findViewById(R.id.btn9);
                btn9.setTextColor(Color.GREEN);

                Button btn4= findViewById(R.id.btn4);
                btn4.setClickable(false);

                Button btn3= findViewById(R.id.btn3);
                btn3.setClickable(false);

                Button btn7= findViewById(R.id.btn7);
                btn7.setClickable(false);

                Button btn6= findViewById(R.id.btn6);
                btn6.setClickable(false);

                Button btn2= findViewById(R.id.btn2);
                btn2.setClickable(false);

                Button btn8= findViewById(R.id.btn8);
                btn8.setClickable(false);


                View winline159 = findViewById(R.id.winline159);
                winline159.setVisibility(View.VISIBLE);



            return true;
        }
        //check other diagonal
        /*
        {
          , , x
          , x ,
          x , ,
         }

         */
        if (    boardState.get(2).equals(playerCode)&&
                boardState.get(4).equals(playerCode)&&
                boardState.get(6).equals(playerCode))
        {

                Button btn3= findViewById(R.id.btn3);
                btn3.setTextColor(Color.GREEN);

                Button btn5= findViewById(R.id.btn5);
                btn5.setTextColor(Color.GREEN);

                Button btn7= findViewById(R.id.btn7);
                btn7.setTextColor(Color.GREEN);

                Button btn4= findViewById(R.id.btn4);
                btn4.setClickable(false);

                Button btn6= findViewById(R.id.btn6);
                btn6.setClickable(false);

                Button btn9= findViewById(R.id.btn9);
                btn9.setClickable(false);

                Button btn1= findViewById(R.id.btn1);
                btn1.setClickable(false);

                Button btn2= findViewById(R.id.btn2);
                btn2.setClickable(false);

                Button btn8= findViewById(R.id.btn8);
                btn8.setClickable(false);

                View winline357 = findViewById(R.id.winline357);
                winline357.setVisibility(View.VISIBLE);


            return true;
        }
        return false;
    }
    public void PlayAgainButtononClick(View view)
    {
        //play again
        View line147 = findViewById(R.id.winline147);
        line147.setVisibility(View.INVISIBLE);
        View line258 = findViewById(R.id.winline258);
        line258.setVisibility(View.INVISIBLE);
        View line369 = findViewById(R.id.winline369);
        line369.setVisibility(View.INVISIBLE);
        View line123 = findViewById(R.id.winline123);
        line123.setVisibility(View.INVISIBLE);
        View line456 = findViewById(R.id.winline456);
        line456.setVisibility(View.INVISIBLE);
        View line789 = findViewById(R.id.winline789);
        line789.setVisibility(View.INVISIBLE);
        View line357 = findViewById(R.id.winline357);
        line357.setVisibility(View.INVISIBLE);
        View line159 = findViewById(R.id.winline159);
        line159.setVisibility(View.INVISIBLE);

        initializeBoardState();
        Button btn1= findViewById(R.id.btn1);
        btn1.setTextColor(Color.WHITE);
        btn1.setClickable(true);

        Button btn2= findViewById(R.id.btn2);
        btn2.setTextColor(Color.WHITE);
        btn2.setClickable(true);

        Button btn3= findViewById(R.id.btn3);
        btn3.setTextColor(Color.WHITE);
        btn3.setClickable(true);

        Button btn4= findViewById(R.id.btn4);
        btn4.setTextColor(Color.WHITE);
        btn4.setClickable(true);

        Button btn5= findViewById(R.id.btn5);
        btn5.setTextColor(Color.WHITE);
        btn5.setClickable(true);

        Button btn6= findViewById(R.id.btn6);
        btn6.setTextColor(Color.WHITE);
        btn6.setClickable(true);

        Button btn7= findViewById(R.id.btn7);
        btn7.setTextColor(Color.WHITE);
        btn7.setClickable(true);

        Button btn8= findViewById(R.id.btn8);
        btn8.setTextColor(Color.WHITE);
        btn8.setClickable(true);

        Button btn9= findViewById(R.id.btn9);
        btn9.setTextColor(Color.WHITE);
        btn9.setClickable(true);



    }
  /*  public void onPlayAgainbtn (View view)
    {
        Button clickedButton = (Button) view;
        if
        initializeBoardState();
    }*/
  void writePlayerSympolInState(int id, String playerSympol)
  {
      if(id==R.id.btn1){
          boardState.set(0,playerSympol);
      }else if(id==R.id.btn2){
          boardState.set(1,playerSympol);
      }else if(id==R.id.btn3){
          boardState.set(2,playerSympol);
      }else if(id==R.id.btn4){
          boardState.set(3,playerSympol);
      }else if(id==R.id.btn5){
          boardState.set(4,playerSympol);
      }else if(id==R.id.btn6){
          boardState.set(5,playerSympol);
      }else if(id==R.id.btn7){
          boardState.set(6,playerSympol);
      }else if(id==R.id.btn8){
          boardState.set(7,playerSympol);
      }else if(id==R.id.btn9){
          boardState.set(8,playerSympol);
      }
  }

}