package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.d;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ui0$b {
    public float a;
    public float b;
    public float c;
    public float d;
    public int e;
    public d f;

    public ui0$b(Context context, XmlPullParser xmlPullParser) {
        this.a = Float.NaN;
        this.b = Float.NaN;
        this.c = Float.NaN;
        this.d = Float.NaN;
        this.e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), t24.Q5);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == t24.R5) {
                this.e = typedArrayObtainStyledAttributes.getResourceId(index, this.e);
                String resourceTypeName = context.getResources().getResourceTypeName(this.e);
                context.getResources().getResourceName(this.e);
                if ("layout".equals(resourceTypeName)) {
                    d dVar = new d();
                    this.f = dVar;
                    dVar.d(context, this.e);
                }
            } else if (index == t24.S5) {
                this.d = typedArrayObtainStyledAttributes.getDimension(index, this.d);
            } else if (index == t24.T5) {
                this.b = typedArrayObtainStyledAttributes.getDimension(index, this.b);
            } else if (index == t24.U5) {
                this.c = typedArrayObtainStyledAttributes.getDimension(index, this.c);
            } else if (index == t24.V5) {
                this.a = typedArrayObtainStyledAttributes.getDimension(index, this.a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
