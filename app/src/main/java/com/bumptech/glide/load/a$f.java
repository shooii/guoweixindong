package com.bumptech.glide.load;

import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import defpackage.d44;
import defpackage.od;
import java.io.FileInputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$f implements a$g {
    public final /* synthetic */ ParcelFileDescriptorRewinder a;
    public final /* synthetic */ od b;

    public a$f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, od odVar) {
        this.a = parcelFileDescriptorRewinder;
        this.b = odVar;
    }

    @Override // com.bumptech.glide.load.a$g
    public int a(ImageHeaderParser imageHeaderParser) throws Throwable {
        d44 d44Var = null;
        try {
            d44 d44Var2 = new d44(new FileInputStream(this.a.d().getFileDescriptor()), this.b);
            try {
                int iA = imageHeaderParser.a(d44Var2, this.b);
                d44Var2.e();
                this.a.d();
                return iA;
            } catch (Throwable th) {
                th = th;
                d44Var = d44Var2;
                if (d44Var != null) {
                    d44Var.e();
                }
                this.a.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
