package defpackage;

import android.graphics.ColorSpace;
import android.graphics.ColorSpace$Named;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$ImageInfo;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$Source;
import android.util.Log;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class au0 implements ImageDecoder$OnHeaderDecodedListener {
    public final oz1 a = oz1.b();
    public final int b;
    public final int c;
    public final ko0 d;
    public final k31 e;
    public final boolean f;
    public final rw3 g;

    public au0(int i, int i2, jn3 jn3Var) {
        this.b = i;
        this.c = i2;
        this.d = (ko0) jn3Var.c(l31.f);
        this.e = (k31) jn3Var.c(k31.h);
        cn3 cn3Var = l31.j;
        this.f = jn3Var.c(cn3Var) != null && ((Boolean) jn3Var.c(cn3Var)).booleanValue();
        this.g = (rw3) jn3Var.c(l31.g);
    }

    @Override // android.graphics.ImageDecoder$OnHeaderDecodedListener
    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder$ImageInfo imageDecoder$ImageInfo, ImageDecoder$Source imageDecoder$Source) {
        if (this.a.e(this.b, this.c, this.f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.d == ko0.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new au0$a(this));
        Size size = imageDecoder$ImageInfo.getSize();
        int width = this.b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        rw3 rw3Var = this.g;
        if (rw3Var != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((rw3Var == rw3.DISPLAY_P3 && imageDecoder$ImageInfo.getColorSpace() != null && imageDecoder$ImageInfo.getColorSpace().isWideGamut()) ? ColorSpace$Named.DISPLAY_P3 : ColorSpace$Named.SRGB));
        }
    }
}
