package defpackage;

import android.content.ClipData;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fk0 {
    public final fk0$f a;

    public fk0(fk0$f fk0_f) {
        this.a = fk0_f;
    }

    public static String a(int i) {
        return (i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i);
    }

    public static String e(int i) {
        if (i == 0) {
            return "SOURCE_APP";
        }
        if (i == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i != 4) {
            return i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static fk0 g(ContentInfo contentInfo) {
        return new fk0(new fk0$e(contentInfo));
    }

    public ClipData b() {
        return this.a.c();
    }

    public int c() {
        return this.a.getFlags();
    }

    public int d() {
        return this.a.b();
    }

    public ContentInfo f() {
        ContentInfo contentInfoA = this.a.a();
        Objects.requireNonNull(contentInfoA);
        ek0.a(contentInfoA);
        return contentInfoA;
    }

    public String toString() {
        return this.a.toString();
    }
}
