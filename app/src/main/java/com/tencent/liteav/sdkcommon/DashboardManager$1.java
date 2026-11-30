package com.tencent.liteav.sdkcommon;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DashboardManager$1 implements g$a {
    final /* synthetic */ DashboardManager a;

    public DashboardManager$1(DashboardManager dashboardManager) {
        this.a = dashboardManager;
    }

    @Override // com.tencent.liteav.sdkcommon.g$a
    public final void a(int i) {
        if (DashboardManager.access$000(this.a).size() <= i) {
            return;
        }
        DashboardManager dashboardManager = this.a;
        DashboardManager.access$102(dashboardManager, (String) DashboardManager.access$000(dashboardManager).get(i));
        if (DashboardManager.access$000(this.a).contains(DashboardManager.access$100(this.a))) {
            DashboardManager.access$300(this.a).b((String) DashboardManager.access$200(this.a).get(DashboardManager.access$100(this.a)));
            StringBuilder sb = (StringBuilder) DashboardManager.access$400(this.a).get(DashboardManager.access$100(this.a));
            DashboardManager dashboardManager2 = this.a;
            if (sb != null) {
                DashboardManager.access$300(dashboardManager2).a(sb.toString());
            } else {
                DashboardManager.access$300(dashboardManager2).a("");
            }
        }
    }
}
