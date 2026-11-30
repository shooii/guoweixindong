package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ea$b extends AnimatorListenerAdapter {
    public final /* synthetic */ ea a;

    public ea$b(ea eaVar) {
        this.a = eaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ArrayList arrayList = new ArrayList(this.a.g);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((y9) arrayList.get(i)).b(this.a);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator) {
        ArrayList arrayList = new ArrayList(this.a.g);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((y9) arrayList.get(i)).c(this.a);
        }
    }
}
