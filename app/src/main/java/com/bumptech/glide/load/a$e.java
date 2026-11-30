package com.bumptech.glide.load;

import defpackage.od;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$e implements a$g {
    public final /* synthetic */ InputStream a;
    public final /* synthetic */ od b;

    public a$e(InputStream inputStream, od odVar) {
        this.a = inputStream;
        this.b = odVar;
    }

    @Override // com.bumptech.glide.load.a$g
    public int a(ImageHeaderParser imageHeaderParser) throws IOException {
        try {
            return imageHeaderParser.a(this.a, this.b);
        } finally {
            this.a.reset();
        }
    }
}
