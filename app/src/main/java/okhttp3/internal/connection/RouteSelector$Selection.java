package okhttp3.internal.connection;

import defpackage.gv;
import java.util.List;
import okhttp3.Route;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RouteSelector$Selection {
    private int nextRouteIndex;
    private final List<Route> routes;

    public RouteSelector$Selection(List<Route> list) {
        list.getClass();
        this.routes = list;
    }

    public final List<Route> getRoutes() {
        return this.routes;
    }

    public final boolean hasNext() {
        return this.nextRouteIndex < this.routes.size();
    }

    public final Route next() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        List<Route> list = this.routes;
        int i = this.nextRouteIndex;
        this.nextRouteIndex = i + 1;
        return list.get(i);
    }
}
