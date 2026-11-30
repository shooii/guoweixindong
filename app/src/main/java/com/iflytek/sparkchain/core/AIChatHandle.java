package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AIChatHandle {
    String abilityId;
    int handleId;
    Object usrContext;
    private int usrContextIndex = 0;

    public AIChatHandle(Object obj, String str, int i) {
        this.usrContext = obj;
        this.abilityId = str;
        this.handleId = i;
    }

    public String getAbilityId() {
        return this.abilityId;
    }

    public int getHandleId() {
        return this.handleId;
    }

    public Object getUsrContext() {
        return this.usrContext;
    }

    public int getUsrContextIndex() {
        return this.usrContextIndex;
    }

    public AIChatHandle setUsrContextIndex(int i) {
        this.usrContextIndex = i;
        return this;
    }
}
