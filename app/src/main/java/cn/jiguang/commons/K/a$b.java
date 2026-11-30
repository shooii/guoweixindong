package cn.jiguang.commons.K;

import android.net.ConnectivityManager;
import android.net.ConnectivityManager$NetworkCallback;
import android.net.Network;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$b extends ConnectivityManager$NetworkCallback {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ JSONObject c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;
    final /* synthetic */ ConnectivityManager f;
    final /* synthetic */ a g;

    public a$b(a aVar, String str, String str2, JSONObject jSONObject, String str3, String str4, ConnectivityManager connectivityManager) {
        this.g = aVar;
        this.a = str;
        this.b = str2;
        this.c = jSONObject;
        this.d = str3;
        this.e = str4;
        this.f = connectivityManager;
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public void onAvailable(Network network) {
        try {
            try {
                cn.jiguang.commons.w.a.a("JUaidManager", "Network available: " + network);
                cn.jiguang.commons.A.a.f().m(1049);
                a.a(this.g, network, this.a, this.b, this.c, this.d, this.e);
            } catch (Throwable unused) {
                a.a(this.g);
            }
        } finally {
            this.f.unregisterNetworkCallback(this);
        }
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public void onUnavailable() {
        try {
            try {
                cn.jiguang.commons.w.a.a("JUaidManager", "Network unavailable");
                a.a(this.g, this.a, this.b, this.c, this.d, this.e);
                cn.jiguang.commons.A.a.f().m(1050);
            } catch (Throwable unused) {
                a.a(this.g);
            }
        } finally {
            this.f.unregisterNetworkCallback(this);
        }
    }
}
