package gnoolson.saturday.lua_script_executor;

import java.util.UUID;

public class Output {

    private final DelayedLaunch delayedLaunch = new DelayedLaunch();
    private final StringBuilder buffer = new StringBuilder();

    /*
     *
     *
     * */
    public Output(UUID outputSessionId, SendOutputGateway sendOutputGateway) {
        delayedLaunch.schedule(() -> {
            sendOutputGateway.execute(outputSessionId, buffer.toString());
            buffer.setLength(0);
        }, 200L);
    }

    public void println(String value) {
        if (value == null)
            value = "nil";

        buffer.append(value);
        buffer.append('\n');
        delayedLaunch.start();
    }

    public void println() {
        buffer.append('\n');
        delayedLaunch.start();
    }

    /*
     *
     *
     * */
    public interface SendOutputGateway {
        void execute(UUID outputSessionId, String text);
    }

}
