package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l92$a implements l92$c {
    public final InputConfiguration a;

    public l92$a(Object obj) {
        this.a = (InputConfiguration) obj;
    }

    @Override // defpackage.l92$c
    public Object a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l92$c) {
            return Objects.equals(this.a, ((l92$c) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
