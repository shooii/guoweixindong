package defpackage;

import android.app.Notification$Action$Builder;
import android.app.Notification$Builder;
import android.app.Person;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i53$f {
    public static Notification$Builder a(Notification$Builder notification$Builder, Person person) {
        return notification$Builder.addPerson(person);
    }

    public static Notification$Action$Builder b(Notification$Action$Builder notification$Action$Builder, int i) {
        return notification$Action$Builder.setSemanticAction(i);
    }
}
