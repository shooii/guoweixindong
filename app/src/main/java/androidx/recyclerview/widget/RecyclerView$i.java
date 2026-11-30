package androidx.recyclerview.widget;

import android.database.Observable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$i extends Observable {
    public boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView$j) ((Observable) this).mObservers.get(size)).a();
        }
    }

    public void c(int i, int i2) {
        d(i, i2, null);
    }

    public void d(int i, int i2, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView$j) ((Observable) this).mObservers.get(size)).c(i, i2, obj);
        }
    }
}
