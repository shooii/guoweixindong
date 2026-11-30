package defpackage;

import com.amap.api.maps2d.AMapException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sq5 extends Exception {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private int f;
    private int g;
    private volatile boolean h;
    private String i;
    private Map<String, List<String>> j;

    /* JADX WARN: Code duplicated, block: B:55:0x0136  */
    /* JADX WARN: Code duplicated, block: B:80:0x018d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0190  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:86:0x0199  */
    /* JADX WARN: Code duplicated, block: B:88:0x019f  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b7  */
    public sq5(String str) {
        int i;
        String str2;
        String str3;
        super(str);
        this.a = AMapException.ERROR_UNKNOWN;
        this.b = "";
        this.c = "";
        this.d = "1900";
        this.e = "UnknownError";
        this.f = -1;
        this.g = -1;
        this.h = false;
        this.a = str;
        if (!"IO 操作异常 - IOException".equals(str)) {
            if (AMapException.ERROR_SOCKET.equals(str)) {
                i = 22;
            } else if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
                this.f = 23;
                this.d = "1802";
                str3 = "SocketTimeoutException";
            } else if ("无效的参数 - IllegalArgumentException".equals(str)) {
                this.f = 24;
                this.d = "1901";
                str3 = "IllegalArgumentException";
            } else if ("空指针异常 - NullPointException".equals(str)) {
                this.f = 25;
                this.d = "1903";
                str3 = "NullPointException";
            } else if ("url异常 - MalformedURLException".equals(str)) {
                this.f = 26;
                this.d = "1803";
                str3 = "MalformedURLException";
            } else if ("未知主机 - UnKnowHostException".equals(str)) {
                this.f = 27;
                this.d = "1804";
                str3 = "UnknownHostException";
            } else {
                if (!AMapException.ERROR_UNKNOW_SERVICE.equals(str)) {
                    if ("协议解析错误 - ProtocolException".equals(str)) {
                        this.f = 29;
                        this.d = "1801";
                        str3 = "ProtocolException";
                    } else {
                        if (AMapException.ERROR_CONNECTION.equals(str)) {
                            this.f = 30;
                            str2 = "1806";
                        } else if ("服务QPS超限".equalsIgnoreCase(str)) {
                            this.f = 30;
                            str2 = "2001";
                        } else if (AMapException.ERROR_UNKNOWN.equals(str)) {
                            i = 31;
                        } else if (AMapException.ERROR_FAILURE_AUTH.equals(str)) {
                            i = 32;
                        } else if ("限制访问的接口".equals(str)) {
                            i = 33;
                        } else if ("requeust is null".equals(str)) {
                            i = 1;
                        } else if ("request url is empty".equals(str)) {
                            this.f = 2;
                        } else if ("response is null".equals(str)) {
                            this.f = 3;
                        } else if ("thread pool has exception".equals(str)) {
                            i = 4;
                        } else if ("sdk name is invalid".equals(str)) {
                            i = 5;
                        } else if ("sdk info is null".equals(str)) {
                            this.f = 6;
                        } else if ("sdk packages is null".equals(str)) {
                            this.f = 7;
                        } else if ("线程池为空".equals(str)) {
                            i = 8;
                        } else if ("获取对象错误".equals(str)) {
                            i = 101;
                        } else if ("DNS解析失败".equals(str)) {
                            this.f = 3;
                        } else {
                            i = -1;
                        }
                        this.d = str2;
                        this.e = "ConnectionException";
                    }
                    if ("IO 操作异常 - IOException".equals(str)) {
                        this.g = 7;
                        return;
                    }
                    if (AMapException.ERROR_SOCKET.equals(str)) {
                        this.g = 6;
                        return;
                    }
                    if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
                        this.g = 2;
                        return;
                    }
                    if (!"未知主机 - UnKnowHostException".equals(str)) {
                        if (AMapException.ERROR_CONNECTION.equals(str)) {
                            this.g = 6;
                            return;
                        } else if (!AMapException.ERROR_UNKNOWN.equals(str) && "DNS解析失败".equals(str)) {
                            this.g = 3;
                            return;
                        }
                    }
                    this.g = 9;
                }
                this.f = 28;
                this.d = "1805";
                str3 = "CannotConnectToHostException";
            }
            this.f = i;
            if ("IO 操作异常 - IOException".equals(str)) {
                this.g = 7;
                return;
            }
            if (AMapException.ERROR_SOCKET.equals(str)) {
                this.g = 6;
                return;
            }
            if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
                this.g = 2;
                return;
            }
            if (!"未知主机 - UnKnowHostException".equals(str)) {
                if (AMapException.ERROR_CONNECTION.equals(str)) {
                    this.g = 6;
                    return;
                } else if (!AMapException.ERROR_UNKNOWN.equals(str)) {
                    this.g = 3;
                    return;
                }
            }
            this.g = 9;
        }
        this.f = 21;
        this.d = "1902";
        str3 = "IOException";
        this.e = str3;
        if ("IO 操作异常 - IOException".equals(str)) {
            this.g = 7;
            return;
        }
        if (AMapException.ERROR_SOCKET.equals(str)) {
            this.g = 6;
            return;
        }
        if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.g = 2;
            return;
        }
        if (!"未知主机 - UnKnowHostException".equals(str)) {
            if (AMapException.ERROR_CONNECTION.equals(str)) {
                this.g = 6;
                return;
            } else if (!AMapException.ERROR_UNKNOWN.equals(str)) {
                this.g = 3;
                return;
            }
        }
        this.g = 9;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.b;
    }

    public final String e() {
        return this.c;
    }

    public final int f() {
        return this.f;
    }

    public final int g() {
        return this.g;
    }

    public final int h() {
        this.g = 10;
        return 10;
    }

    public final boolean i() {
        return this.h;
    }

    public final void j() {
        this.h = true;
    }

    public final void a(String str) {
        this.i = str;
    }

    public final void a(Map<String, List<String>> map) {
        this.j = map;
    }

    public sq5(String str, String str2, String str3) {
        this(str);
        this.b = str2;
        this.c = str3;
    }
}
