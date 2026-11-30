package com.bumptech.glide.load;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a implements a$h {
    public final /* synthetic */ InputStream a;

    public a$a(InputStream inputStream) {
        this.a = inputStream;
    }

    @Override // com.bumptech.glide.load.a$h
    public ImageHeaderParser$ImageType a(ImageHeaderParser imageHeaderParser) throws IOException {
        try {
            return imageHeaderParser.c(this.a);
        } finally {
            this.a.reset();
        }
    }
}
