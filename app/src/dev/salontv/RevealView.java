package dev.salontv;

import android.content.Context;
import android.graphics.*;
import android.os.SystemClock;
import android.text.*;
import android.view.View;
import java.util.Random;

/**
 * Full-screen daily message: gold dust gathers, then the words light up letter by letter.
 * It keeps shimmering until dismissed, because a television may take several seconds to show a picture.
 */
final class RevealView extends View {
    private static final int WIDTH=1920,HEIGHT=1080,DUST=90;
    private static final int GOLD=0xffffd98a,IVORY=0xfffffaf0;
    private static final long TEXT_AT=1600,STAGGER=48,LETTER=800,EXIT=1300,SEEN=12000,AUTO=60000;
    private final String message;
    private final Runnable seen,leave,done;
    private final StaticLayout layout;
    private final TextPaint ink=new TextPaint(Paint.ANTI_ALIAS_FLAG);
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
    private final Bitmap night,halo,spark;
    private final RectF box=new RectF();
    private final float[] x=new float[DUST],y=new float[DUST],size=new float[DUST],phase=new float[DUST],speed=new float[DUST];
    private final long start=SystemClock.uptimeMillis();
    private long exit;
    private boolean reported,finished;

    RevealView(Context context,String text,Runnable onSeen,Runnable onLeave,Runnable onDone){
        super(context);seen=onSeen;leave=onLeave;done=onDone;message=typeset(text);
        ink.setTypeface(Typeface.create("serif",Typeface.NORMAL));ink.setTextSize(message.length()>60?82:96);
        layout=StaticLayout.Builder.obtain(message,0,message.length(),ink,1480)
            .setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(0,1.18f)
            .setBreakStrategy(Layout.BREAK_STRATEGY_BALANCED).build();
        // Soft backgrounds are rendered once, small, then stretched: the Player GPU cannot afford them per frame.
        Paint wash=new Paint();
        night=Bitmap.createBitmap(16,270,Bitmap.Config.ARGB_8888);
        wash.setShader(new LinearGradient(0,0,0,270,new int[]{0xff0b1030,0xff24173f,0xff3a1d3f},new float[]{0,.62f,1},Shader.TileMode.CLAMP));new Canvas(night).drawPaint(wash);
        halo=Bitmap.createBitmap(256,256,Bitmap.Config.ARGB_8888);
        wash.setShader(new RadialGradient(128,128,128,new int[]{0x66ffc978,0x22ff9e8a,0x00ff9e8a},new float[]{0,.5f,1},Shader.TileMode.CLAMP));new Canvas(halo).drawPaint(wash);
        spark=Bitmap.createBitmap(64,64,Bitmap.Config.ARGB_8888);
        Paint dot=new Paint(Paint.ANTI_ALIAS_FLAG);
        dot.setShader(new RadialGradient(32,32,32,new int[]{0xffffffff,0xccffe2a0,0x33ffc060,0x00ffc060},new float[]{0,.16f,.45f,1},Shader.TileMode.CLAMP));
        new Canvas(spark).drawCircle(32,32,32,dot);
        Random random=new Random();
        for(int i=0;i<DUST;i++){
            x[i]=random.nextFloat()*WIDTH;y[i]=random.nextFloat()*HEIGHT;phase[i]=random.nextFloat()*6.283f;
            size[i]=8+random.nextFloat()*random.nextFloat()*38;speed[i]=8+random.nextFloat()*22;
        }
        setContentDescription(text);
    }
    /** French punctuation must never start a line on its own. */
    static String typeset(String text){return text.replaceAll(" ([:;!?»])"," $1").replace("« ","« ");}
    /** The key that woke the television must not also hide the message. */
    boolean dismissible(){return SystemClock.uptimeMillis()-start>TEXT_AT+1200;}
    void dismiss(){if(exit==0){exit=SystemClock.uptimeMillis();report();leave.run();invalidate();}}
    private void report(){if(!reported){reported=true;seen.run();}}
    private static float ease(float t){t=Math.max(0,Math.min(1,t));return 1-(1-t)*(1-t)*(1-t);}
    private static int mix(int a,int b,float t){
        return Color.rgb(Math.round(Color.red(a)+(Color.red(b)-Color.red(a))*t),Math.round(Color.green(a)+(Color.green(b)-Color.green(a))*t),Math.round(Color.blue(a)+(Color.blue(b)-Color.blue(a))*t));
    }
    @Override protected void onDraw(Canvas c){
        long now=SystemClock.uptimeMillis(),t=now-start;float seconds=t/1000f;
        if(t>SEEN)report();
        if(exit==0 && t>AUTO)dismiss();
        float leaving=exit==0?0:Math.min(1,(now-exit)/(float)EXIT),keep=1-leaving*leaving;
        c.save();c.scale(getWidth()/(float)WIDTH,getHeight()/(float)HEIGHT);
        paint.setAlpha(Math.round(255*keep));box.set(0,0,WIDTH,HEIGHT);c.drawBitmap(night,null,box,paint);
        float bloom=ease(t/2600f);
        float hw=(820+35*(float)Math.sin(seconds*.9f))*bloom,hh=(430+20*(float)Math.sin(seconds*.9f))*bloom;
        paint.setAlpha(Math.round(255*bloom*keep));box.set(WIDTH/2f-hw,HEIGHT/2f-hh,WIDTH/2f+hw,HEIGHT/2f+hh);c.drawBitmap(halo,null,box,paint);
        // Dust is drawn toward the words, then keeps floating and twinkling around them.
        float gather=ease((t-200)/3200f),burst=leaving*leaving*260;
        for(int i=0;i<DUST;i++){
            float dx=x[i]-WIDTH/2f,dy=y[i]-HEIGHT/2f,spread=1.65f-.65f*gather,swirl=(1-gather)*1.5f;
            float cos=(float)Math.cos(swirl),sin=(float)Math.sin(swirl);
            float px=WIDTH/2f+(dx*cos-dy*sin)*spread+(float)Math.sin(seconds*.5f+phase[i])*26+Math.signum(dx)*burst;
            float py=HEIGHT/2f+(dx*sin+dy*cos)*spread-seconds*speed[i]+Math.signum(dy)*burst;
            py=((py+60)%(HEIGHT+120)+(HEIGHT+120))%(HEIGHT+120)-60;
            float twinkle=.35f+.65f*Math.abs((float)Math.sin(seconds*1.3f+phase[i]*2)),s=size[i]*(.7f+.5f*twinkle);
            paint.setAlpha(Math.round(255*twinkle*ease(t/1200f)*keep));
            box.set(px-s,py-s,px+s,py+s);c.drawBitmap(spark,null,box,paint);
        }
        // A band of light crosses the text every seven seconds.
        float sweep=((t-TEXT_AT)%7000)/7000f*3.2f*WIDTH-WIDTH*.5f;
        float top=HEIGHT/2f-layout.getHeight()/2f,left=(WIDTH-1480)/2f;int order=0;
        for(int i=0;i<message.length();i++){
            char letter=message.charAt(i);if(Character.isWhitespace(letter)||letter==' ')continue;
            float in=ease((t-TEXT_AT-order++*STAGGER)/(float)LETTER);if(in<=0)break;
            int line=layout.getLineForOffset(i);
            float lx=left+layout.getPrimaryHorizontal(i),ly=top+layout.getLineBaseline(line)+(1-in)*34-leaving*30;
            float light=Math.max(0,1-Math.abs(lx-sweep)/240f);
            ink.setColor(mix(IVORY,GOLD,Math.max(1-in,light)));ink.setAlpha(Math.round(255*in*(1-leaving)));
            c.drawText(message,i,i+1,lx,ly,ink);
            if(in<1){float s=46*(1-in)+8;paint.setAlpha(Math.round(255*(1-in)));box.set(lx+20-s,ly-30-s,lx+20+s,ly-30+s);c.drawBitmap(spark,null,box,paint);}
        }
        c.restore();
        if(leaving>=1){if(!finished){finished=true;post(done);}}else postInvalidateOnAnimation();
    }
}
