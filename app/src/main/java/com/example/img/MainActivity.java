package com.example.img;

import static com.example.img.MainActivity.CIRCLE;
import static com.example.img.MainActivity.LINE;
import static com.example.img.MainActivity.RECTANGLE;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    final static int LINE = 1, CIRCLE = 2, RECTANGLE = 3;
    static int curShape = LINE;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(new MyGraphicView(this));
        setTitle("간단 그림판");
    }

    private static class MyGraphicView extends View {
        int startX = -1, startY = -1, stopX = -1, stopY = -1;
        List<Shape> shapeList= new ArrayList<>();
        private Paint paint;

        public MyGraphicView(Context context) {
            super(context);
            init();
        }

        private void init(){
            paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStrokeWidth(5);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(Color.RED);
        }

        @Override
        public boolean onTouchEvent(MotionEvent event){
            switch(event.getAction()){
                case MotionEvent.ACTION_DOWN:
                    startX=(int) event.getX();
                    startY=(int) event.getY();
                    break;
                case MotionEvent.ACTION_MOVE:
                    stopX=(int) event.getX();
                    stopY=(int) event.getY();
                    this.invalidate();
                    break;
                case MotionEvent.ACTION_UP:
                    stopX=(int) event.getX();
                    stopY=(int) event.getY();
                    switch(curShape){
                        case LINE:
                            shapeList.add(new Line(startX,startY,stopX,stopY));
                            break;
                        case CIRCLE:
                            shapeList.add(new Circle(startX,startY,stopX,stopY));
                            break;
                        case RECTANGLE:
                            shapeList.add(new Rectangle(startX,startY,stopX,stopY));
                            break;
                    }
                    this.invalidate();
                    break;
            }
            return true;
        }

        @Override
        protected void onDraw(Canvas canvas){
            super.onDraw(canvas);
            for (Shape shape : shapeList){

                switch(shape.shapeType){
                    case LINE:
                        canvas.drawLine(shape.startX,shape.startY,shape.stopX,shape.stopY,paint);
                        break;
                    case CIRCLE:
                        int radius = (int) Math.sqrt(Math.pow(shape.stopX-shape.startX,2)
                                + Math.pow(shape.stopY-shape.startY,2));
                        canvas.drawCircle(shape.startX, shape.startY,radius, paint);
                        break;
                    case RECTANGLE:
                        canvas.drawRect(shape.startX,shape.startY,shape.stopX,shape.stopY,paint);
                        break;
                }

            }


        }

    }

    public boolean onCreateOptionsMenu(Menu menu){
        super.onCreateOptionsMenu(menu);
        menu.add(0,1,0,"선 그리기");
        menu.add(0,2,0,"원 그리기");
        menu.add(0,3,0,"사각형 그리기");
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item){
        switch (item.getItemId()){
            case 1:
                curShape = LINE;
                return true;
            case 2:
                curShape = CIRCLE;
                return true;
            case 3:
                curShape = RECTANGLE;
                return true;
        }
        return super.onOptionsItemSelected(item);

    }


}


class Shape{
    int startX, startY, stopX, stopY;
    int shapeType;
    public Shape(int shapeType,int startX, int startY, int stopX, int stopY){
        this.startX = startX;
        this.startY = startY;
        this.stopX = stopX;
        this.stopY = stopY;
        this.shapeType = shapeType;
    }
}

class Line extends Shape{
    public Line(int startX, int startY, int stopX, int stopY){
        super(LINE,startX, startY, stopX, stopY);
    }
}
class Circle extends Shape{
    public Circle(int startX, int startY, int stopX, int stopY){
        super(CIRCLE,startX, startY, stopX, stopY);
    }
}
class Rectangle extends Shape{
    public Rectangle(int startX, int startY, int stopX, int stopY){
        super(RECTANGLE,startX, startY, stopX, stopY);
    }
}

