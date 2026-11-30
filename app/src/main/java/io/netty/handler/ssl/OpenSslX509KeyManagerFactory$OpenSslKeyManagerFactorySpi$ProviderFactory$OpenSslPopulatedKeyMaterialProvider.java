package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.UnpooledByteBufAllocator;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.X509KeyManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory$OpenSslPopulatedKeyMaterialProvider extends OpenSslKeyMaterialProvider {
    private final Map<String, Object> materialMap;

    public OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory$OpenSslPopulatedKeyMaterialProvider(X509KeyManager x509KeyManager, String str, Iterable<String> iterable) {
        super(x509KeyManager, str);
        this.materialMap = new HashMap();
        try {
            for (String str2 : iterable) {
                if (str2 != null && !this.materialMap.containsKey(str2)) {
                    try {
                        this.materialMap.put(str2, super.chooseKeyMaterial(UnpooledByteBufAllocator.DEFAULT, str2));
                    } catch (Exception e) {
                        this.materialMap.put(str2, e);
                    }
                }
            }
            ObjectUtil.checkNonEmpty(this.materialMap, "materialMap");
        } catch (Throwable th) {
            destroy();
            throw th;
        }
    }

    @Override // io.netty.handler.ssl.OpenSslKeyMaterialProvider
    public OpenSslKeyMaterial chooseKeyMaterial(ByteBufAllocator byteBufAllocator, String str) throws Exception {
        Object obj = this.materialMap.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof OpenSslKeyMaterial) {
            return ((OpenSslKeyMaterial) obj).retain();
        }
        throw ((Exception) obj);
    }

    @Override // io.netty.handler.ssl.OpenSslKeyMaterialProvider
    public void destroy() {
        Iterator<Object> it = this.materialMap.values().iterator();
        while (it.hasNext()) {
            ReferenceCountUtil.release(it.next());
        }
        this.materialMap.clear();
    }
}
