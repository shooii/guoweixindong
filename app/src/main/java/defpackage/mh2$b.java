package defpackage;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class mh2$b implements i85 {
    public static final DateFormat a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public mh2$b() {
    }

    @Override // defpackage.d81
    public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        b((Date) obj, (j85) obj2);
    }

    public void b(Date date, j85 j85Var) {
        j85Var.b(a.format(date));
    }

    public /* synthetic */ mh2$b(mh2$a mh2_a) {
        this();
    }
}
