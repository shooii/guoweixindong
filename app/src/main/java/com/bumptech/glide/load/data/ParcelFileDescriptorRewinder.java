package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ParcelFileDescriptorRewinder implements a {
    public final ParcelFileDescriptorRewinder$InternalRewinder a;

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.a = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public static boolean c() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.a
    public /* bridge */ /* synthetic */ Object a() {
        return d();
    }

    public ParcelFileDescriptor d() {
        return this.a.rewind();
    }

    @Override // com.bumptech.glide.load.data.a
    public void b() {
    }
}
