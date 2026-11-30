package cn.jiguang.av;

import android.util.Base64;
import cn.jiguang.w.f;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.KeyAgreement;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class h {
    private static final String a = k.b(new byte[]{77, 85});
    private static final String b = k.b(new byte[]{84, 115, 100, 81});
    private static final String c = k.b(new byte[]{101, 116, 83, 80, 43, 61, 32, 99, 1});
    private static final String d = t.d;
    private static final String e = t.e;

    public static KeyPair a(String str) {
        if (str == null || str.isEmpty()) {
            f.i("ECCUtils", "Curve name cannot be null or empty");
            return null;
        }
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(a);
            keyPairGenerator.initialize(new ECGenParameterSpec(str), new SecureRandom());
            return keyPairGenerator.generateKeyPair();
        } catch (Throwable th) {
            f.b("ECCUtils", "Failed to generate ECC key pair: " + th.getMessage(), th);
            return null;
        }
    }

    public static PublicKey b(String str) {
        if (str == null || str.isEmpty()) {
            f.i("ECCUtils", "Public key string cannot be null or empty");
            return null;
        }
        try {
            return KeyFactory.getInstance(a).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2)));
        } catch (Throwable th) {
            f.b("ECCUtils", "Failed to restore public key from Base64: " + th.getMessage(), th);
            return null;
        }
    }

    public static h$a c(String str) {
        try {
            KeyPair keyPairA = a();
            if (keyPairA == null) {
                f.i("ECCUtils", "Failed to generate temporary key pair");
                return null;
            }
            PrivateKey privateKey = keyPairA.getPrivate();
            byte[] encoded = keyPairA.getPublic().getEncoded();
            String strEncodeToString = Base64.encodeToString(encoded, 2);
            PublicKey publicKeyB = b(str);
            if (publicKeyB == null) {
                f.i("ECCUtils", "Failed to restore public key from Base64");
                return null;
            }
            byte[] bArrA = a(privateKey, publicKeyB);
            if (bArrA == null) {
                return null;
            }
            return new h$a(bArrA, strEncodeToString, encoded);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static KeyPair a() {
        return a(c);
    }

    public static byte[] a(PrivateKey privateKey, PublicKey publicKey) {
        if (privateKey == null || publicKey == null) {
            f.i("ECCUtils", "Private key and public key cannot be null");
            return null;
        }
        try {
            KeyAgreement keyAgreement = KeyAgreement.getInstance(b);
            keyAgreement.init(privateKey);
            keyAgreement.doPhase(publicKey, true);
            return keyAgreement.generateSecret();
        } catch (Throwable th) {
            f.b("ECCUtils", "Failed to generate shared secret: " + th.getMessage(), th);
            return null;
        }
    }
}
