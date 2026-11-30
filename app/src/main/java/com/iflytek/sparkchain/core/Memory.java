package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Memory {
    public static Memory tokenMemory(int i) {
        return new Memory$TokenMemory(i);
    }

    public static Memory windowMemory(int i) {
        return new Memory$WindowMemory(i);
    }

    public String getType() {
        return "Memory";
    }
}
