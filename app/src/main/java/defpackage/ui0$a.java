package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Xml;
import androidx.constraintlayout.widget.d;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ui0$a {
    public int a;
    public ArrayList b = new ArrayList();
    public int c;
    public d d;

    public ui0$a(Context context, XmlPullParser xmlPullParser) {
        this.c = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), t24.A5);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == t24.B5) {
                this.a = typedArrayObtainStyledAttributes.getResourceId(index, this.a);
            } else if (index == t24.C5) {
                this.c = typedArrayObtainStyledAttributes.getResourceId(index, this.c);
                String resourceTypeName = context.getResources().getResourceTypeName(this.c);
                context.getResources().getResourceName(this.c);
                if ("layout".equals(resourceTypeName)) {
                    d dVar = new d();
                    this.d = dVar;
                    dVar.d(context, this.c);
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void a(ui0$b ui0_b) {
        this.b.add(ui0_b);
    }
}
