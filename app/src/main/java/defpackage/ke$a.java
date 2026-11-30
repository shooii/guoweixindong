package defpackage;

import android.graphics.RectF;
import android.util.Rational;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ke$a implements Comparator {
    public final Rational a;
    public final RectF b;
    public final Rational c;

    public ke$a(Rational rational, Rational rational2) {
        this.a = rational;
        this.c = rational2 == null ? new Rational(4, 3) : rational2;
        this.b = d(rational);
    }

    public int a(Rational rational, Rational rational2) {
        if (rational.equals(rational2)) {
            return 0;
        }
        RectF rectFD = d(rational);
        RectF rectFD2 = d(rational2);
        boolean zE = e(rectFD, this.b);
        boolean zE2 = e(rectFD2, this.b);
        if (zE && zE2) {
            return (int) Math.signum(b(rectFD) - b(rectFD2));
        }
        if (zE) {
            return -1;
        }
        if (zE2) {
            return 1;
        }
        return -((int) Math.signum(c(rectFD, this.b) - c(rectFD2, this.b)));
    }

    public final float b(RectF rectF) {
        return rectF.width() * rectF.height();
    }

    public final float c(RectF rectF, RectF rectF2) {
        return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((Rational) obj, (Rational) obj2);
    }

    public final RectF d(Rational rational) {
        if (rational.floatValue() == this.c.floatValue()) {
            return new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, this.c.getNumerator(), this.c.getDenominator());
        }
        return rational.floatValue() > this.c.floatValue() ? new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, this.c.getNumerator(), (rational.getDenominator() * this.c.getNumerator()) / rational.getNumerator()) : new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (rational.getNumerator() * this.c.getDenominator()) / rational.getDenominator(), this.c.getDenominator());
    }

    public final boolean e(RectF rectF, RectF rectF2) {
        return rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height();
    }
}
