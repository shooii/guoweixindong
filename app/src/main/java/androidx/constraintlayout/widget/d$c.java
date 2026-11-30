package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import defpackage.t24;
import defpackage.y51;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$c {
    public static SparseIntArray o;
    public boolean a = false;
    public int b = -1;
    public int c = 0;
    public String d = null;
    public int e = -1;
    public int f = 0;
    public float g = Float.NaN;
    public int h = -1;
    public float i = Float.NaN;
    public float j = Float.NaN;
    public int k = -1;
    public String l = null;
    public int m = -3;
    public int n = -1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.append(t24.o5, 1);
        o.append(t24.q5, 2);
        o.append(t24.u5, 3);
        o.append(t24.n5, 4);
        o.append(t24.m5, 5);
        o.append(t24.l5, 6);
        o.append(t24.p5, 7);
        o.append(t24.t5, 8);
        o.append(t24.s5, 9);
        o.append(t24.r5, 10);
    }

    public void a(d$c d_c) {
        this.a = d_c.a;
        this.b = d_c.b;
        this.d = d_c.d;
        this.e = d_c.e;
        this.f = d_c.f;
        this.i = d_c.i;
        this.g = d_c.g;
        this.h = d_c.h;
    }

    public void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t24.k5);
        this.a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            switch (o.get(index)) {
                case 1:
                    this.i = typedArrayObtainStyledAttributes.getFloat(index, this.i);
                    break;
                case 2:
                    this.e = typedArrayObtainStyledAttributes.getInt(index, this.e);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.d = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.d = y51.c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.b = d.a(typedArrayObtainStyledAttributes, index, this.b);
                    break;
                case 6:
                    this.c = typedArrayObtainStyledAttributes.getInteger(index, this.c);
                    break;
                case 7:
                    this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                    break;
                case 8:
                    this.k = typedArrayObtainStyledAttributes.getInteger(index, this.k);
                    break;
                case 9:
                    this.j = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                    break;
                case 10:
                    int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i2 == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.n = resourceId;
                        if (resourceId != -1) {
                            this.m = -2;
                        }
                    } else if (i2 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.l = string;
                        if (string.indexOf("/") > 0) {
                            this.n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.m = -2;
                        } else {
                            this.m = -1;
                        }
                    } else {
                        this.m = typedArrayObtainStyledAttributes.getInteger(index, this.n);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
