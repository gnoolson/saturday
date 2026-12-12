<template>

    <span class="id" @click="copyId()">
        {{ uuid }}
        <!-- <img src="../../public/img/id-id-svgrepo-com.svg" class="s-svg-icon s-pointer" @click="copyId()"/> -->
    </span>

</template>

<script>

export default {
    props: ["id"],
    methods: {
        async copyId() {
            try {
                if (navigator.clipboard && window.isSecureContext) {
                    await navigator.clipboard.writeText(this.id);
                } else {
                    const textArea = document.createElement("textarea");
                    textArea.value = this.id;
                    textArea.style.position = "fixed";
                    textArea.style.left = "-9999px";
                    document.body.appendChild(textArea);
                    textArea.focus();
                    textArea.select();
                    document.execCommand("copy");
                    textArea.remove();
                }
                alert('Id copied to clipboard!');
            } catch (e) {
                console.error(e);
            }
        }
    },
    computed: {
        uuid() {
            return "id:" + this.id.slice(-4)
        }
    }
}

</script>


<style scoped>
.id {
    cursor: pointer;
    color: #201a12;
    border: 1px solid #bcbaba;
    margin-left: 10px;
    padding: 1px;
    font-size: 11px;
}
</style>