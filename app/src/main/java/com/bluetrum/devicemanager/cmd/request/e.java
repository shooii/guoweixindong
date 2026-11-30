package com.bluetrum.devicemanager.cmd.request;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e extends HashMap {
    public e(MusicControlRequest musicControlRequest) {
        byte b = musicControlRequest.d;
        if (b == 1) {
            put(Byte.valueOf(b), Byte.valueOf(musicControlRequest.e));
        } else {
            put(Byte.valueOf(b), musicControlRequest.emptyByteArray());
        }
    }
}
