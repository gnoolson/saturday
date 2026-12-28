package gnoolson.saturday.script.port.inbound;

import gnoolson.saturday.script.model.vo.Code;


public interface GetDefaultScriptCodeUseCase {

    Code execute();

    /*
     *
     *
     * */
    interface CodeProvider {
        Code execute();
    }

}
