package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cc {
    private static final String a = "HttpClient";
    private static HostnameVerifier f;
    private String b;
    private cc$a c;
    private Map<String, String> d;
    private cd e;

    public cc(String str, cc$a cc_a, Map<String, String> map, cd cdVar) {
        this.b = str;
        this.c = cc_a;
        this.d = map;
        this.e = cdVar;
    }

    public String a(int i, String str) {
        HttpsURLConnection httpsURLConnection;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(this.b).openConnection();
            try {
                com.umeng.commonsdk.statistics.common.f.a(httpsURLConnection);
                httpsURLConnection.setHostnameVerifier(a());
                Map<String, String> map = this.d;
                if (map != null && !map.isEmpty()) {
                    for (String str2 : this.d.keySet()) {
                        if (!TextUtils.isEmpty(str2)) {
                            httpsURLConnection.setRequestProperty(str2, this.d.get(str2));
                        }
                    }
                }
                httpsURLConnection.setConnectTimeout(i);
                httpsURLConnection.setReadTimeout(i);
                if (this.c == cc$a.POST) {
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setDefaultUseCaches(false);
                    if (!TextUtils.isEmpty(str)) {
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream());
                        outputStreamWriter.write(str);
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                    }
                    httpsURLConnection.connect();
                } else {
                    httpsURLConnection.setRequestMethod("GET");
                }
                if (httpsURLConnection.getResponseCode() == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                    String str3 = "";
                    if (streamToByteArray != null) {
                        try {
                            if (streamToByteArray.length > 1) {
                                str3 = new String(streamToByteArray);
                            }
                        } catch (Throwable th) {
                            HelperUtils.safeClose(inputStream);
                            throw th;
                        }
                    }
                    cd cdVar = this.e;
                    if (cdVar != null) {
                        cdVar.a(str3);
                    }
                    HelperUtils.safeClose(inputStream);
                    httpsURLConnection.disconnect();
                    return str3;
                }
            } catch (MalformedURLException unused) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (SocketTimeoutException unused2) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (UnknownHostException unused3) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (SSLHandshakeException unused4) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (IOException unused5) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (Throwable unused6) {
                if (httpsURLConnection != null) {
                }
                return null;
            }
        } catch (MalformedURLException unused7) {
            httpsURLConnection = null;
        } catch (SocketTimeoutException unused8) {
            httpsURLConnection = null;
        } catch (UnknownHostException unused9) {
            httpsURLConnection = null;
        } catch (SSLHandshakeException unused10) {
            httpsURLConnection = null;
        } catch (IOException unused11) {
            httpsURLConnection = null;
        } catch (Throwable unused12) {
            httpsURLConnection = null;
        }
        httpsURLConnection.disconnect();
        return null;
    }

    private static HostnameVerifier a() {
        HostnameVerifier hostnameVerifier = f;
        if (hostnameVerifier != null) {
            return hostnameVerifier;
        }
        cc$1 cc_1 = new cc$1();
        f = cc_1;
        return cc_1;
    }
}
