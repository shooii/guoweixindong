package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t91 {
    public final ByteArrayOutputStream a;
    public final DataOutputStream b;

    public t91() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.a = byteArrayOutputStream;
        this.b = new DataOutputStream(byteArrayOutputStream);
    }

    public static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(r91 r91Var) {
        this.a.reset();
        try {
            b(this.b, r91Var.a);
            String str = r91Var.b;
            if (str == null) {
                str = "";
            }
            b(this.b, str);
            this.b.writeLong(r91Var.c);
            this.b.writeLong(r91Var.d);
            this.b.write(r91Var.e);
            this.b.flush();
            return this.a.toByteArray();
        } catch (IOException e) {
            t42.a(e);
            return null;
        }
    }
}
