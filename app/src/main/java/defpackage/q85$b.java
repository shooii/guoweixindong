package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q85$b extends q85$f {
    public q85$b() {
    }

    private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
        String string = typedArray.getString(0);
        if (string != null) {
            this.b = string;
        }
        String string2 = typedArray.getString(1);
        if (string2 != null) {
            this.a = aq3.d(string2);
        }
        this.c = e55.k(typedArray, xmlPullParser, "fillType", 2, 0);
    }

    @Override // defpackage.q85$f
    public boolean c() {
        return true;
    }

    public void e(Resources resources, AttributeSet attributeSet, Resources$Theme resources$Theme, XmlPullParser xmlPullParser) {
        if (e55.p(xmlPullParser, "pathData")) {
            TypedArray typedArrayQ = e55.q(resources, resources$Theme, attributeSet, u9.d);
            f(typedArrayQ, xmlPullParser);
            typedArrayQ.recycle();
        }
    }

    public q85$b(q85$b q85_b) {
        super(q85_b);
    }
}
