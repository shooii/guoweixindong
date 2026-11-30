package cn.jiguang.ae;

import android.content.Context;
import android.util.Pair;
import cn.jiguang.al.d;
import cn.jiguang.al.e;
import cn.jiguang.w.f;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a implements Callable<InetAddress[]> {
    private Context a;
    private String b;
    private b c;

    public b$a(Context context, String str, b bVar) {
        this.a = context;
        this.b = str;
        this.c = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    public InetAddress[] a() {
        InetAddress[] inetAddressArr;
        InetAddress[] allByName;
        boolean z;
        String strA = d.a().a(this.b);
        long jA = e.a(this.a, 5);
        try {
            allByName = InetAddress.getAllByName(this.b);
            try {
                e.a(this.a, 5, jA);
                d.a().a(strA, 0);
            } catch (UnknownHostException e) {
                e = e;
                inetAddressArr = allByName;
                e.a(this.a, 5, jA, -1, "UnknownHostException");
                d.a().a(strA, 1);
                f.i("DNSLoader", "dns resolve failed:" + e);
                allByName = inetAddressArr;
            }
        } catch (UnknownHostException e2) {
            e = e2;
            inetAddressArr = null;
        }
        if (allByName == null || allByName.length <= 0) {
            return allByName;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        for (InetAddress inetAddress : allByName) {
            if (i >= 3 || !(inetAddress instanceof Inet4Address)) {
                if (i2 >= 3 || !(inetAddress instanceof Inet6Address)) {
                    z = false;
                } else {
                    i2++;
                }
                if (z) {
                    arrayList.add(inetAddress);
                    sb.append(inetAddress.getHostAddress());
                    sb.append(",");
                }
                if (i != 3 && i2 == 3) {
                    break;
                }
            } else {
                i++;
            }
            z = true;
            if (z) {
                arrayList.add(inetAddress);
                sb.append(inetAddress.getHostAddress());
                sb.append(",");
            }
            if (i != 3) {
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        InetAddress[] inetAddressArr2 = (InetAddress[]) arrayList.toArray(new InetAddress[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        f.c("DNSLoader", "update dns cache url=" + this.b + " resolved=" + Arrays.toString(inetAddressArr2));
        b.a(this.c).put(this.b, new Pair(inetAddressArr2, Long.valueOf(jCurrentTimeMillis)));
        try {
            sb.deleteCharAt(sb.length() - 1);
            cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.b(this.b).a(sb.toString()), cn.jiguang.e.a.c(this.b).a(Long.valueOf(jCurrentTimeMillis))});
            return inetAddressArr2;
        } catch (Throwable unused) {
            return inetAddressArr2;
        }
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ InetAddress[] call() {
        return a();
    }
}
