package cn.jiguang.ad;

import cn.jiguang.api.ReportCallBack;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$c {
    JSONObject a;
    cn.jiguang.y.g$a b;
    File c;
    Set<String> d;
    int e = -1;
    cn.jiguang.ab.g f;
    LinkedHashSet<cn.jiguang.ab.g> g;
    boolean h;
    transient ReportCallBack i;
    transient String j;

    public String toString() {
        return "TcpReportData{types=" + this.d + ", seqId=" + this.e + ", ipPort=" + this.f + ", restUrls=" + this.g + '}';
    }
}
