package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSL;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.EmptyArrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ReferenceCountedOpenSslEngine$2 extends ExtendedOpenSslSession {
    private String[] peerSupportedSignatureAlgorithms;
    private List requestedServerNames;
    final /* synthetic */ ReferenceCountedOpenSslEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferenceCountedOpenSslEngine$2(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, OpenSslSession openSslSession) {
        super(openSslSession);
        this.this$0 = referenceCountedOpenSslEngine;
    }

    @Override // io.netty.handler.ssl.ExtendedOpenSslSession, javax.net.ssl.ExtendedSSLSession
    public String[] getPeerSupportedSignatureAlgorithms() {
        String[] strArr;
        synchronized (this.this$0) {
            try {
                String[] strArr2 = this.peerSupportedSignatureAlgorithms;
                if (strArr2 == null) {
                    if (ReferenceCountedOpenSslEngine.access$400(this.this$0)) {
                        strArr2 = EmptyArrays.EMPTY_STRINGS;
                        this.peerSupportedSignatureAlgorithms = strArr2;
                    } else {
                        String[] sigAlgs = SSL.getSigAlgs(ReferenceCountedOpenSslEngine.access$500(this.this$0));
                        if (sigAlgs == null) {
                            strArr2 = EmptyArrays.EMPTY_STRINGS;
                            this.peerSupportedSignatureAlgorithms = strArr2;
                        } else {
                            LinkedHashSet linkedHashSet = new LinkedHashSet(sigAlgs.length);
                            for (String str : sigAlgs) {
                                String javaName = SignatureAlgorithmConverter.toJavaName(str);
                                if (javaName != null) {
                                    linkedHashSet.add(javaName);
                                }
                            }
                            strArr2 = (String[]) linkedHashSet.toArray(new String[0]);
                            this.peerSupportedSignatureAlgorithms = strArr2;
                        }
                    }
                }
                strArr = (String[]) strArr2.clone();
            } catch (Throwable th) {
                throw th;
            }
        }
        return strArr;
    }

    @Override // io.netty.handler.ssl.ExtendedOpenSslSession, javax.net.ssl.ExtendedSSLSession
    public List getRequestedServerNames() {
        List sniHostName;
        boolean zAccess$200 = ReferenceCountedOpenSslEngine.access$200(this.this$0);
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = this.this$0;
        if (zAccess$200) {
            return Java8SslUtils.getSniHostNames((List<String>) ReferenceCountedOpenSslEngine.access$300(referenceCountedOpenSslEngine));
        }
        synchronized (referenceCountedOpenSslEngine) {
            try {
                sniHostName = this.requestedServerNames;
                if (sniHostName == null) {
                    if (ReferenceCountedOpenSslEngine.access$400(this.this$0)) {
                        sniHostName = Collections.EMPTY_LIST;
                        this.requestedServerNames = sniHostName;
                    } else if (SSL.getSniHostname(ReferenceCountedOpenSslEngine.access$500(this.this$0)) == null) {
                        sniHostName = Collections.EMPTY_LIST;
                        this.requestedServerNames = sniHostName;
                    } else {
                        sniHostName = Java8SslUtils.getSniHostName(SSL.getSniHostname(ReferenceCountedOpenSslEngine.access$500(this.this$0)).getBytes(CharsetUtil.UTF_8));
                        this.requestedServerNames = sniHostName;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sniHostName;
    }

    @Override // io.netty.handler.ssl.ExtendedOpenSslSession
    public List<byte[]> getStatusResponses() {
        byte[] ocspResponse = null;
        if (ReferenceCountedOpenSslEngine.access$600(this.this$0) && ReferenceCountedOpenSslEngine.access$200(this.this$0)) {
            synchronized (this.this$0) {
                try {
                    ocspResponse = ReferenceCountedOpenSslEngine.access$400(this.this$0) ? null : SSL.getOcspResponse(ReferenceCountedOpenSslEngine.access$500(this.this$0));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ocspResponse == null ? Collections.EMPTY_LIST : Collections.singletonList(ocspResponse);
    }
}
