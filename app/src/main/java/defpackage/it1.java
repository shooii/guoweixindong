package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater$Factory2;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class it1 implements LayoutInflater$Factory2 {
    public final qt1 a;

    public it1(qt1 qt1Var) {
        this.a = qt1Var;
    }

    @Override // android.view.LayoutInflater$Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        yt1 yt1VarT;
        if (et1.class.getName().equals(str)) {
            return new et1(context, attributeSet, this.a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v24.a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(v24.b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(v24.c, -1);
        String string = typedArrayObtainStyledAttributes.getString(v24.d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !gt1.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        ws1 ws1VarE0 = resourceId != -1 ? this.a.e0(resourceId) : null;
        if (ws1VarE0 == null && string != null) {
            ws1VarE0 = this.a.f0(string);
        }
        if (ws1VarE0 == null && id != -1) {
            ws1VarE0 = this.a.e0(id);
        }
        if (ws1VarE0 == null) {
            ws1VarE0 = this.a.r0().a(context.getClassLoader(), attributeValue);
            ws1VarE0.o = true;
            ws1VarE0.x = resourceId != 0 ? resourceId : id;
            ws1VarE0.y = id;
            ws1VarE0.z = string;
            ws1VarE0.p = true;
            qt1 qt1Var = this.a;
            ws1VarE0.t = qt1Var;
            ws1VarE0.u = qt1Var.t0();
            ws1VarE0.F0(this.a.t0().k(), attributeSet, ws1VarE0.b);
            yt1VarT = this.a.h(ws1VarE0);
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "Fragment " + ws1VarE0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (ws1VarE0.p) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            ws1VarE0.p = true;
            qt1 qt1Var2 = this.a;
            ws1VarE0.t = qt1Var2;
            ws1VarE0.u = qt1Var2.t0();
            ws1VarE0.F0(this.a.t0().k(), attributeSet, ws1VarE0.b);
            yt1VarT = this.a.t(ws1VarE0);
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + ws1VarE0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        bu1.f(ws1VarE0, viewGroup);
        ws1VarE0.H = viewGroup;
        yt1VarT.m();
        yt1VarT.j();
        View view2 = ws1VarE0.I;
        if (view2 == null) {
            em2.a("Fragment ", attributeValue, " did not create a view.");
            return null;
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (ws1VarE0.I.getTag() == null) {
            ws1VarE0.I.setTag(string);
        }
        ws1VarE0.I.addOnAttachStateChangeListener(new it1$a(this, yt1VarT));
        return ws1VarE0.I;
    }

    @Override // android.view.LayoutInflater$Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
