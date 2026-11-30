package defpackage;

import android.content.ClipData;
import android.content.ClipData$Item;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class n92 {
    public static /* synthetic */ boolean a(View view, o92 o92Var, int i, Bundle bundle) {
        if ((i & 1) != 0) {
            try {
                o92Var.d();
                Parcelable parcelable = (Parcelable) o92Var.e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        return va5.T(view, new fk0$a(new ClipData(o92Var.b(), new ClipData$Item(o92Var.a())), 2).d(o92Var.c()).b(bundle).a()) == null;
    }

    public static n92$b b(View view) {
        hw3.g(view);
        return new m92(view);
    }

    public static InputConnection c(View view, InputConnection inputConnection, EditorInfo editorInfo) {
        return d(inputConnection, editorInfo, b(view));
    }

    public static InputConnection d(InputConnection inputConnection, EditorInfo editorInfo, n92$b n92_b) {
        di3.d(inputConnection, "inputConnection must be non-null");
        di3.d(editorInfo, "editorInfo must be non-null");
        di3.d(n92_b, "onCommitContentListener must be non-null");
        return new n92$a(inputConnection, false, n92_b);
    }
}
