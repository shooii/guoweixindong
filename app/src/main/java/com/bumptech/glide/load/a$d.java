package com.bumptech.glide.load;

import defpackage.od;
import defpackage.wu;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$d implements a$g {
    public final /* synthetic */ ByteBuffer a;
    public final /* synthetic */ od b;

    public a$d(ByteBuffer byteBuffer, od odVar) {
        this.a = byteBuffer;
        this.b = odVar;
    }

    @Override // com.bumptech.glide.load.a$g
    public int a(ImageHeaderParser imageHeaderParser) {
        try {
            return imageHeaderParser.d(this.a, this.b);
        } finally {
            wu.d(this.a);
        }
    }
}
