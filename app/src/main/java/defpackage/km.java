package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class km {
    public static Executor a;

    public static synchronized Executor a() {
        Executor executorP0;
        executorP0 = a;
        if (executorP0 == null) {
            executorP0 = f85.P0("ExoPlayer:BackgroundExecutor");
            a = executorP0;
        }
        return executorP0;
    }
}
