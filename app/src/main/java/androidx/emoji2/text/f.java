package androidx.emoji2.text;

import android.graphics.Typeface;
import com.iflytek.sparkchain.utils.DataUtil;
import defpackage.f71;
import defpackage.gy2;
import defpackage.hw3;
import defpackage.hy2;
import defpackage.y15;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f {
    public final gy2 a;
    public final char[] b;
    public final f$a c = new f$a(DataUtil.SIZE_1K);
    public final Typeface d;

    public f(Typeface typeface, gy2 gy2Var) {
        this.d = typeface;
        this.a = gy2Var;
        this.b = new char[gy2Var.k() * 2];
        a(gy2Var);
    }

    public static f b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            y15.a("EmojiCompat.MetadataRepo.create");
            return new f(typeface, hy2.b(byteBuffer));
        } finally {
            y15.b();
        }
    }

    public final void a(gy2 gy2Var) {
        int iK = gy2Var.k();
        for (int i = 0; i < iK; i++) {
            f71 f71Var = new f71(this, i);
            Character.toChars(f71Var.f(), this.b, i * 2);
            h(f71Var);
        }
    }

    public char[] c() {
        return this.b;
    }

    public gy2 d() {
        return this.a;
    }

    public int e() {
        return this.a.l();
    }

    public f$a f() {
        return this.c;
    }

    public Typeface g() {
        return this.d;
    }

    public void h(f71 f71Var) {
        hw3.h(f71Var, "emoji metadata cannot be null");
        hw3.b(f71Var.c() > 0, "invalid metadata codepoint length");
        this.c.c(f71Var, 0, f71Var.c() - 1);
    }
}
