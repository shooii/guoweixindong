package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ParcelFileDescriptorRewinder$a implements a$a {
    @Override // com.bumptech.glide.load.data.a$a
    public Class a() {
        return ParcelFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.a$a
    public /* bridge */ /* synthetic */ a b(Object obj) {
        return c((ParcelFileDescriptor) obj);
    }

    public a c(ParcelFileDescriptor parcelFileDescriptor) {
        return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
    }
}
