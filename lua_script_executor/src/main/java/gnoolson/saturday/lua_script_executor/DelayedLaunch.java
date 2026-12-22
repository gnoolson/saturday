package gnoolson.saturday.lua_script_executor;

import java.util.Timer;
import java.util.TimerTask;

public class DelayedLaunch {

    private Timer timer;
    private long delay;
    private Runnable action;

    /*
     *
     *
     * */
    public void schedule(Runnable action, long delay) {
        this.action = action;
        this.delay = delay;
    }

    public void start() {
        if (timer != null) {
            stop();
        }
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (action != null) {
                    action.run();
                }
            }
        }, delay);
    }

    public void stop() {
        if (timer != null) {
            timer.cancel();
            timer.purge();
            timer = null;
        }
    }

}