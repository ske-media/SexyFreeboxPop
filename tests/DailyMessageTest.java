package dev.salontv;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.*;

public final class DailyMessageTest {
    static void check(boolean ok,String what){if(!ok)throw new AssertionError(what);}
    public static void main(String[] args){
        int n=DailyMessage.ALL.length;
        check(n==100,"Expected 100 messages, got "+n);
        check(new HashSet<>(Arrays.asList(DailyMessage.ALL)).size()==n,"Duplicate message");
        for(String m:DailyMessage.ALL){check(m.length()<=100,"Too long for one line: "+m);check(m.split("Hélène",-1).length==2,"Name must appear once: "+m);}
        LocalDate start=LocalDate.ofEpochDay(Math.floorDiv(LocalDate.of(2026,12,16).toEpochDay(),(long)n)*n);
        for(int round=0;round<200;round++){
            Set<String> seen=new HashSet<>();
            for(int i=0;i<n;i++){
                LocalDate day=start.plusDays(round*(long)n+i);String message=DailyMessage.on(day);
                check(message.equals(DailyMessage.on(day)),"Message changed within a day");
                check(!message.equals(DailyMessage.on(day.plusDays(1))),"Same message two days running: "+day);
                check(seen.add(message),"Repeated within a round: "+day);
            }
        }
        check(DailyMessage.revealDay(ZonedDateTime.parse("2026-12-17T00:30:00+01:00")).equals("2026-12-16"),"After midnight is still the same evening");
        check(DailyMessage.revealDay(ZonedDateTime.parse("2026-12-17T05:00:00+01:00")).equals("2026-12-17"),"New morning");
        check(DailyMessage.revealDay(ZonedDateTime.parse("2026-07-01T03:30:00Z")).equals("2026-07-01"),"Summer time");
        System.out.println("PASS: 100 unique messages, stable daily, no repeat within a round or on consecutive days");
    }
}
