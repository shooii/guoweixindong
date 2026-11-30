package defpackage;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a71$a extends a71$b {
    public final EditText a;
    public final i71 b;

    public a71$a(EditText editText, boolean z) {
        this.a = editText;
        i71 i71Var = new i71(editText, z);
        this.b = i71Var;
        editText.addTextChangedListener(i71Var);
        editText.setEditableFactory(b71.getInstance());
    }

    @Override // defpackage.a71$b
    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof e71) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new e71(keyListener);
    }

    @Override // defpackage.a71$b
    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        return inputConnection instanceof c71 ? inputConnection : new c71(this.a, inputConnection, editorInfo);
    }

    @Override // defpackage.a71$b
    public void c(boolean z) {
        this.b.c(z);
    }
}
