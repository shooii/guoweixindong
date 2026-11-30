package defpackage;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c71$a {
    public boolean a(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        return c.e(inputConnection, editable, i, i2, z);
    }

    public void b(EditorInfo editorInfo) {
        if (c.h()) {
            c.b().u(editorInfo);
        }
    }
}
