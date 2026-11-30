package com.google.android.libraries.barhopper;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.util.Log;
import defpackage.da6;
import defpackage.in;
import defpackage.jn;
import defpackage.nc6;
import defpackage.uk5;
import defpackage.xm5;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BarhopperV3 implements Closeable {
    public static final String b = "BarhopperV3";
    public long a;

    public BarhopperV3() {
        System.loadLibrary("barhopper_v3");
    }

    private native void closeNative(long j);

    private native long createNativeWithClientOptions(byte[] bArr);

    public static in j(byte[] bArr) {
        bArr.getClass();
        try {
            return in.G(bArr, da6.a());
        } catch (nc6 e) {
            wk0.a("Received unexpected BarhopperResponse buffer: {0}", e);
            return null;
        }
    }

    private native byte[] recognizeBitmapNative(long j, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native byte[] recognizeBufferNative(long j, int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeNative(long j, int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions);

    public void a(jn jnVar) {
        if (this.a != 0) {
            Log.w(b, "Native pointer already exists.");
            return;
        }
        long jCreateNativeWithClientOptions = createNativeWithClientOptions(jnVar.h());
        this.a = jCreateNativeWithClientOptions;
        if (jCreateNativeWithClientOptions != 0) {
            return;
        }
        xm5.a("Failed to create native pointer with client options.");
    }

    public in b(int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions) {
        long j = this.a;
        if (j != 0) {
            return j(recognizeBufferNative(j, i, i2, byteBuffer, recognitionOptions));
        }
        uk5.a("Native pointer does not exist.");
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.a;
        if (j != 0) {
            closeNative(j);
            this.a = 0L;
        }
    }

    public in e(int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions) {
        long j = this.a;
        if (j != 0) {
            return j(recognizeNative(j, i, i2, bArr, recognitionOptions));
        }
        uk5.a("Native pointer does not exist.");
        return null;
    }

    public in i(Bitmap bitmap, RecognitionOptions recognitionOptions) {
        if (this.a == 0) {
            uk5.a("Native pointer does not exist.");
            return null;
        }
        Bitmap$Config config = bitmap.getConfig();
        Bitmap$Config bitmap$Config = Bitmap$Config.ARGB_8888;
        if (config != bitmap$Config) {
            "Input bitmap config is not ARGB_8888. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmap.getConfig()));
            bitmap = bitmap.copy(bitmap$Config, bitmap.isMutable());
        }
        return j(recognizeBitmapNative(this.a, bitmap, recognitionOptions));
    }
}
