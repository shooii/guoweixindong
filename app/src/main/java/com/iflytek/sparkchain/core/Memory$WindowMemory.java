package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Memory$WindowMemory extends Memory {
    int maxWindows;

    public Memory$WindowMemory(int i) {
        this.maxWindows = i;
    }

    @Override // com.iflytek.sparkchain.core.Memory
    public String getType() {
        return "WindowMemory";
    }
}
