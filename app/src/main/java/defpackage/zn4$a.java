package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zn4$a extends ByteArrayOutputStream {
    public final /* synthetic */ zn4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn4$a(zn4 zn4Var, int i) {
        super(i);
        this.a = zn4Var;
    }

    @Override // java.io.ByteArrayOutputStream
    public String toString() {
        int i = ((ByteArrayOutputStream) this).count;
        if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
            i--;
        }
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, i, zn4.a(this.a).name());
        } catch (UnsupportedEncodingException e) {
            nj5.a(e);
            return null;
        }
    }
}
