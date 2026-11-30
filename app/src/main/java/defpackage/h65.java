package defpackage;

import android.net.Uri;
import com.google.common.collect.p;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h65 extends rp3 {
    public final p sniffFailures;
    public final Uri uri;

    public h65(String str, Uri uri, List<? extends qj4> list) {
        super(str, null, false, 1);
        this.uri = uri;
        this.sniffFailures = p.copyOf(list);
    }

    @Override // defpackage.rp3, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.sniffFailures.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + this.sniffFailures;
    }

    @Deprecated
    public h65(String str, Uri uri) {
        this(str, uri, p.of());
    }
}
