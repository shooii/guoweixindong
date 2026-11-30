package defpackage;

import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Build$VERSION;
import android.telephony.TelephonyManager;
import com.amap.api.services.district.DistrictSearchQuery;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map$Entry;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a90 implements p35 {
    public final gn0 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final hc0 e;
    public final hc0 f;
    public final int g;

    public a90(Context context, hc0 hc0Var, hc0 hc0Var2, int i) {
        this.a = gp.b();
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = m(fv.c);
        this.e = hc0Var2;
        this.f = hc0Var;
        this.g = i;
    }

    public static /* synthetic */ a90$b c(a90 a90Var, a90$a a90_a) {
        return a90Var.d(a90_a);
    }

    public static int e(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return e43$b.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return e43$b.COMBINED.getValue();
        }
        if (e43$b.forNumber(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    public static int f(NetworkInfo networkInfo) {
        return networkInfo == null ? e43$c.NONE.getValue() : networkInfo.getType();
    }

    public static int g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager$NameNotFoundException e) {
            bo2.c("CctTransportBackend", "Unable to find version code for package", e);
            return -1;
        }
    }

    public static TelephonyManager i(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    public static long j() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    public static /* synthetic */ a90$a k(a90$a a90_a, a90$b a90_b) {
        URL url = a90_b.b;
        if (url == null) {
            return null;
        }
        bo2.a("CctTransportBackend", "Following redirect to: %s", url);
        return a90_a.a(a90_b.b);
    }

    public static InputStream l(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    public static URL m(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            cm4.a("Invalid url: ", str, e);
            return null;
        }
    }

    @Override // defpackage.p35
    public q91 a(q91 q91Var) {
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        return q91Var.l().a("sdk-version", Build$VERSION.SDK_INT).c("model", Build.MODEL).c("hardware", Build.HARDWARE).c("device", Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c("manufacturer", Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", j()).a("net-type", f(activeNetworkInfo)).a("mobile-subtype", e(activeNetworkInfo)).c(DistrictSearchQuery.KEYWORDS_COUNTRY, Locale.getDefault().getCountry()).c("locale", Locale.getDefault().getLanguage()).c("mcc_mnc", i(this.c).getSimOperator()).c("application_build", Integer.toString(g(this.c))).d();
    }

    @Override // defpackage.p35
    public im b(hm hmVar) {
        gp gpVarH = h(hmVar);
        URL urlM = this.d;
        String strD = null;
        if (hmVar.c() != null) {
            try {
                fv fvVarC = fv.c(hmVar.c());
                strD = fvVarC.d() != null ? fvVarC.d() : null;
                if (fvVarC.e() != null) {
                    urlM = m(fvVarC.e());
                }
            } catch (IllegalArgumentException unused) {
                return im.a();
            }
        }
        try {
            a90$b a90_b = (a90$b) b84.a(5, new a90$a(urlM, gpVarH, strD), y80.a(this), z80.b());
            int i = a90_b.a;
            if (i == 200) {
                return im.d(a90_b.c);
            }
            if (i < 500 && i != 404) {
                return im.a();
            }
            return im.e();
        } catch (IOException e) {
            bo2.c("CctTransportBackend", "Could not make request to the backend", e);
            return im.e();
        }
    }

    public final a90$b d(a90$a a90_a) throws IOException {
        bo2.a("CctTransportBackend", "Making request to: %s", a90_a.a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) a90_a.a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "2.3.3"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = a90_a.c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.a.a(a90_a.b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    bo2.e("CctTransportBackend", "Status Code: " + responseCode);
                    bo2.e("CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    bo2.e("CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new a90$b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new a90$b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamL = l(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            a90$b a90_b = new a90$b(responseCode, null, rn2.b(new BufferedReader(new InputStreamReader(inputStreamL))).c());
                            if (inputStreamL != null) {
                                inputStreamL.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return a90_b;
                        } catch (Throwable th) {
                            if (inputStreamL != null) {
                                try {
                                    inputStreamL.close();
                                } catch (Throwable unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th4;
            }
        } catch (ConnectException | UnknownHostException e) {
            bo2.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new a90$b(500, null, 0L);
        } catch (k81 | IOException e2) {
            bo2.c("CctTransportBackend", "Couldn't encode request, returning with 400", e2);
            return new a90$b(400, null, 0L);
        }
    }

    public final gp h(hm hmVar) {
        on2$a on2_aJ;
        HashMap map = new HashMap();
        for (q91 q91Var : hmVar.b()) {
            String strJ = q91Var.j();
            if (map.containsKey(strJ)) {
                ((List) map.get(strJ)).add(q91Var);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(q91Var);
                map.put(strJ, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map$Entry map$Entry : map.entrySet()) {
            q91 q91Var2 = (q91) ((List) map$Entry.getValue()).get(0);
            qn2$a qn2_aB = qn2.a().f(sz3.DEFAULT).g(this.f.a()).h(this.e.a()).b(yb0.a().c(yb0$b.ANDROID_FIREBASE).b(j9.a().m(Integer.valueOf(q91Var2.g("sdk-version"))).j(q91Var2.b("model")).f(q91Var2.b("hardware")).d(q91Var2.b("device")).l(q91Var2.b("product")).k(q91Var2.b("os-uild")).h(q91Var2.b("manufacturer")).e(q91Var2.b("fingerprint")).c(q91Var2.b(DistrictSearchQuery.KEYWORDS_COUNTRY)).g(q91Var2.b("locale")).i(q91Var2.b("mcc_mnc")).b(q91Var2.b("application_build")).a()).a());
            try {
                qn2_aB.i(Integer.parseInt((String) map$Entry.getKey()));
            } catch (NumberFormatException unused) {
                qn2_aB.j((String) map$Entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (q91 q91Var3 : (List) map$Entry.getValue()) {
                c81 c81VarE = q91Var3.e();
                i81 i81VarB = c81VarE.b();
                if (i81VarB.equals(i81.b("proto"))) {
                    on2_aJ = on2.j(c81VarE.a());
                } else if (i81VarB.equals(i81.b("json"))) {
                    on2_aJ = on2.i(new String(c81VarE.a(), Charset.forName("UTF-8")));
                } else {
                    bo2.f("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", i81VarB);
                }
                on2_aJ.c(q91Var3.f()).d(q91Var3.k()).h(q91Var3.h("tz-offset")).e(e43.a().c(e43$c.forNumber(q91Var3.g("net-type"))).b(e43$b.forNumber(q91Var3.g("mobile-subtype"))).a());
                if (q91Var3.d() != null) {
                    on2_aJ.b(q91Var3.d());
                }
                arrayList3.add(on2_aJ.a());
            }
            qn2_aB.c(arrayList3);
            arrayList2.add(qn2_aB.a());
        }
        return gp.a(arrayList2);
    }

    public a90(Context context, hc0 hc0Var, hc0 hc0Var2) {
        this(context, hc0Var, hc0Var2, 40000);
    }
}
