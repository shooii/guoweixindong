package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum AgentType implements Const {
    UNKNOWN_TYPE(-1),
    PLUGIN_AGENT(0),
    ZERO_SHOT_REACT(1);

    private final int value;

    AgentType(int i) {
        this.value = i;
    }

    public static AgentType valueOf(int i) {
        if (i == 0) {
            return PLUGIN_AGENT;
        }
        if (i == 1) {
            return ZERO_SHOT_REACT;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.value;
    }
}
