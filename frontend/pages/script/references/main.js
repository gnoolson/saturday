import { createApp } from "vue"

import Footer from "@/components/Footer.vue"
import ScriptRestApi from "@/rest_api/ScriptRestApi.js"

const app = {
    components: {
        "s-footer": Footer,
    },
    mounted() {
        this.loadTable(this.script.id);
        this.loadScript(this.script.id);
    },
    data() {
        return {
            script: {
                id: scriptId
            },
            table: {
                parentScripts: [],
                errorHandlers: [],
                dashboards: [],
                clientConnections: [],
                clientDisconnections: [],
                subscriptions: [],
                schedules: [],
                scriptCodes: []
            }
        }
    },
    methods: {
        loadTable() {
            ScriptRestApi.getScriptReferences(this.script.id, (data) => {
                this.table = data;
            });
        },
        loadScript() {
            ScriptRestApi.get(this.script.id, (data) => {
                this.script = data;
            })
        }
    },
    computed: {
        isTableEmpty() {
            if (this.table.parentScripts.length) return false;
            if (this.table.errorHandlers.length) return false;
            if (this.table.dashboards.length) return false;
            if (this.table.clientConnections.length) return false;
            if (this.table.clientDisconnections.length) return false;
            if (this.table.subscriptions.length) return false;
            if (this.table.schedules.length) return false;
            if (this.table.scriptCodes.length) return false;

            return true;
        }
    }
};

createApp(app).mount("#app");
