package androidx.media3.ui;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class AspectRatioFrameLayout$c implements Runnable {
    public float a;
    public float b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ AspectRatioFrameLayout e;

    public AspectRatioFrameLayout$c(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.e = aspectRatioFrameLayout;
    }

    public void a(float f, float f2, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = z;
        if (this.d) {
            return;
        }
        this.d = true;
        this.e.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.d = false;
        AspectRatioFrameLayout.a(this.e);
    }

    public /* synthetic */ AspectRatioFrameLayout$c(AspectRatioFrameLayout aspectRatioFrameLayout, AspectRatioFrameLayout$a aspectRatioFrameLayout$a) {
        this(aspectRatioFrameLayout);
    }
}
