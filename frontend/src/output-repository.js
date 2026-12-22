import axios from "@/rest_api/api"
import timeout from "./timeout";

const outputRepository = {
    scriptId: null,
    outputSessionId: null,
    onMessageCallback: null,
    errorCallback: null,
    setupCompleted: false,

    setup(scriptId, outputSessionId, onMessageCallback, errorCallback) {
        if (!scriptId)
            throw new Error("scriptId is required");
        if (!outputSessionId)
            throw new Error("outputSessionId is required");
        if (!onMessageCallback)
            throw new Error("onMessageCallback is required");

        this.scriptId = scriptId;
        this.outputSessionId = outputSessionId;

        this.onMessageCallback = onMessageCallback;
        this.errorCallback = errorCallback;
        this.setupCompleted = true;

        this.sendGetRequest();
    },

    sendGetRequest() {
        axios.get("/api/script/" + this.scriptId + "/dev/" + this.outputSessionId).then((response) => {
            if (response.status == 200){
                response.data.forEach(item=>{
                   this.onMessageCallback(item);
                });
            }

            timeout.exec("long_polling_2", () => { this.sendGetRequest(); }, 0);
        }, (error) => {
            if (this.errorCallback)
                this.errorCallback(error.response);

            timeout.exec("long_polling_2", () => { this.sendGetRequest(); }, 1000);
        });
    }
}

export default outputRepository;