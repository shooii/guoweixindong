package defpackage;

import androidx.media3.ui.PlayerView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ev3 implements InvocationHandler {
    public final /* synthetic */ PlayerView a;

    public /* synthetic */ ev3(PlayerView playerView) {
        this.a = playerView;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return PlayerView.b(this.a, obj, method, objArr);
    }
}
