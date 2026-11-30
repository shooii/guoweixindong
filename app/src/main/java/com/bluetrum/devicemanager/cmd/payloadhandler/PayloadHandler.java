package com.bluetrum.devicemanager.cmd.payloadhandler;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class PayloadHandler<T> implements Callable<T> {
    public final byte[] a;

    public PayloadHandler(byte[] bArr) {
        this.a = bArr;
    }

    public byte[] getPayload() {
        return this.a;
    }
}
