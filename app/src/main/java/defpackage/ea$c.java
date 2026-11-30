package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$Callback;
import android.graphics.drawable.Drawable$ConstantState;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ea$c extends Drawable$ConstantState {
    public int a;
    public q85 b;
    public AnimatorSet c;
    public ArrayList d;
    public nd e;

    public ea$c(Context context, ea$c ea_c, Drawable$Callback drawable$Callback, Resources resources) {
        q85 q85Var;
        if (ea_c != null) {
            this.a = ea_c.a;
            q85 q85Var2 = ea_c.b;
            if (q85Var2 != null) {
                Drawable$ConstantState constantState = q85Var2.getConstantState();
                if (resources != null) {
                    q85Var = (q85) constantState.newDrawable(resources);
                    this.b = q85Var;
                } else {
                    q85Var = (q85) constantState.newDrawable();
                    this.b = q85Var;
                }
                q85 q85Var3 = (q85) q85Var.mutate();
                this.b = q85Var3;
                q85Var3.setCallback(drawable$Callback);
                this.b.setBounds(ea_c.b.getBounds());
                this.b.g(false);
            }
            ArrayList arrayList = ea_c.d;
            if (arrayList != null) {
                int size = arrayList.size();
                this.d = new ArrayList(size);
                this.e = new nd(size);
                for (int i = 0; i < size; i++) {
                    Animator animator = (Animator) ea_c.d.get(i);
                    Animator animatorClone = animator.clone();
                    String str = (String) ea_c.e.get(animator);
                    animatorClone.setTarget(this.b.c(str));
                    this.d.add(animatorClone);
                    this.e.put(animatorClone, str);
                }
                a();
            }
        }
    }

    public void a() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet == null) {
            animatorSet = new AnimatorSet();
            this.c = animatorSet;
        }
        animatorSet.playTogether(this.d);
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
