package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.t24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$d {
    public boolean a = false;
    public int b = 0;
    public int c = 0;
    public float d = 1.0f;
    public float e = Float.NaN;

    public void a(d$d d_d) {
        this.a = d_d.a;
        this.b = d_d.b;
        this.d = d_d.d;
        this.e = d_d.e;
        this.c = d_d.c;
    }

    public void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t24.v5);
        this.a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == t24.x5) {
                this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
            } else if (index == t24.w5) {
                this.b = typedArrayObtainStyledAttributes.getInt(index, this.b);
                this.b = d.b()[this.b];
            } else if (index == t24.z5) {
                this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
            } else if (index == t24.y5) {
                this.e = typedArrayObtainStyledAttributes.getFloat(index, this.e);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
