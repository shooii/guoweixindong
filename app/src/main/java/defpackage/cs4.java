package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface cs4 extends Closeable {
    gs4 F(String str);

    Cursor I(fs4 fs4Var, CancellationSignal cancellationSignal);

    Cursor K(String str);

    boolean O();

    boolean P();

    String getPath();

    boolean isOpen();

    void n();

    Cursor p(fs4 fs4Var);

    List r();

    void t(String str);

    void w();

    void x();

    void y();
}
