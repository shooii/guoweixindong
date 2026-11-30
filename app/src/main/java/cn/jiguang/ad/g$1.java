package cn.jiguang.ad;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.services.core.AMapException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$1 extends cn.jiguang.ah.a {
    final /* synthetic */ g a;

    public g$1(g gVar) {
        this.a = gVar;
    }

    @Override // cn.jiguang.ah.a
    public void a(Message message) {
        if (message != null) {
            int i = message.what;
            if (i == 1011) {
                g gVar = this.a;
                gVar.a(g.a(gVar), "tcp_a14", (Bundle) null);
                return;
            }
            if (i == 1022) {
                g gVar2 = this.a;
                gVar2.a(g.a(gVar2), "tcp_a17", (Bundle) null);
                return;
            }
            switch (i) {
                case 1004:
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("force", true);
                    g gVar3 = this.a;
                    gVar3.a(g.a(gVar3), "tcp_a16", bundle);
                    break;
                case AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT /* 1005 */:
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("force", false);
                    g gVar4 = this.a;
                    gVar4.a(g.a(gVar4), "tcp_a16", bundle2);
                    break;
                case AMapException.CODE_AMAP_INVALID_USER_IP /* 1006 */:
                case AMapException.CODE_AMAP_INVALID_USER_DOMAIN /* 1007 */:
                    g gVar5 = this.a;
                    gVar5.a(g.a(gVar5), "tcp_a2", (Bundle) null);
                    break;
                default:
                    switch (i) {
                        case 2000:
                            j.a().a(g.a(this.a));
                            break;
                        case 2001:
                            boolean zB = g.b(this.a);
                            StringBuilder sb = new StringBuilder("check socket connected=");
                            sb.append(!zB);
                            cn.jiguang.w.f.c("JCoreTCPManager", sb.toString());
                            if (zB) {
                                cn.jiguang.w.f.c("JCoreTCPManager", "socket disconnect,need to restart");
                                g gVar6 = this.a;
                                gVar6.a(g.a(gVar6), "tcp_a25", (Bundle) null);
                            }
                            break;
                        case 2002:
                            if (!g.c(this.a)) {
                                cn.jiguang.w.f.c("JCoreTCPManager", "Send delayed disconnect event");
                                b.a().a(g.a(this.a), -1, -1, "push connect break");
                            } else {
                                cn.jiguang.w.f.c("JCoreTCPManager", "Cancel delayed disconnect event: user logged in");
                            }
                            break;
                    }
                    break;
            }
        }
    }
}
