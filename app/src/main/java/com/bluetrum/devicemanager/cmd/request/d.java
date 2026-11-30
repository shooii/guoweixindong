package com.bluetrum.devicemanager.cmd.request;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d extends HashMap {
    public d(MultipointRequest multipointRequest) {
        put((byte) 1, multipointRequest.d);
        put((byte) 2, MultipointRequest.a(multipointRequest.e));
        put((byte) 3, MultipointRequest.a(multipointRequest.f));
        put((byte) 4, MultipointRequest.a(multipointRequest.g));
    }
}
