package androidx.emoji2.text;

import android.view.inputmethod.EditorInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c$a extends c$b {
    public volatile d b;
    public volatile f c;

    public c$a(c cVar) {
        super(cVar);
    }

    @Override // androidx.emoji2.text.c$b
    public void a() {
        try {
            this.a.f.a(new c$a$a(this));
        } catch (Throwable th) {
            this.a.m(th);
        }
    }

    @Override // androidx.emoji2.text.c$b
    public CharSequence b(CharSequence charSequence, int i, int i2, int i3, boolean z) {
        return this.b.h(charSequence, i, i2, i3, z);
    }

    @Override // androidx.emoji2.text.c$b
    public void c(EditorInfo editorInfo) {
        editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.c.e());
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.a.g);
    }

    public void d(f fVar) {
        if (fVar == null) {
            this.a.m(new IllegalArgumentException("metadataRepo cannot be null"));
            return;
        }
        this.c = fVar;
        f fVar2 = this.c;
        c$i c_i = new c$i();
        c$d c_dA = c.a(this.a);
        c cVar = this.a;
        this.b = new d(fVar2, c_i, c_dA, cVar.h, cVar.i);
        this.a.n();
    }
}
