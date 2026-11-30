package com.alibaba.fastjson.support.spring;

import defpackage.ig2;
import defpackage.qh1;
import defpackage.td2;
import defpackage.xf2$d;
import java.io.InputStream;
import org.springframework.web.socket.sockjs.frame.AbstractSockJsMessageCodec;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class FastjsonSockJsMessageCodec extends AbstractSockJsMessageCodec {
    private qh1 fastJsonConfig = new qh1();

    public char[] applyJsonQuoting(String str) {
        return str.toCharArray();
    }

    public String[] decode(String str) {
        return (String[]) td2.e(str, String[].class);
    }

    public String[] decodeInputStream(InputStream inputStream) {
        return (String[]) td2.i(inputStream, String[].class, new xf2$d[0]);
    }

    public String encode(String... strArr) {
        ig2 ig2VarS0 = ig2.s0(this.fastJsonConfig.a());
        if (ig2VarS0.b) {
            ig2VarS0.M1(new byte[]{97});
        } else {
            ig2VarS0.N1(new char[]{'a'});
        }
        ig2VarS0.C0();
        for (int i = 0; i < strArr.length; i++) {
            if (i != 0) {
                ig2VarS0.T0();
            }
            ig2VarS0.S1(strArr[i]);
        }
        ig2VarS0.e();
        return ig2VarS0.toString();
    }

    public qh1 getFastJsonConfig() {
        return this.fastJsonConfig;
    }

    public void setFastJsonConfig(qh1 qh1Var) {
        this.fastJsonConfig = qh1Var;
    }
}
