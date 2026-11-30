package defpackage;

import java.util.Objects;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class l35 {
    public n35 a;
    public m35 b;
    public sz2 c;

    public String a(String str) {
        try {
            n35 n35Var = this.a;
            if (n35Var != null) {
                return n35Var.a(str);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void b(NodeServiceModel nodeServiceModel) {
        if (!cl4.r(nodeServiceModel)) {
            cl4.n();
        }
        this.a = new n35();
    }

    public final void c(NodeServiceModel nodeServiceModel) {
        if (this.b == null) {
            cl4.k = nodeServiceModel.getNodeEndpoint();
            cl4.l = nodeServiceModel.getNodeKey();
            cl4.j = nodeServiceModel.getNodeDesc();
            this.b = new m35();
        }
    }

    public void d() {
        if (this.a == null) {
            cl4.n();
            this.a = new n35();
        }
    }

    public String e(String str, String str2, String str3) {
        try {
            NodeServiceModel nodeServiceModel = cl4.m;
            if (nodeServiceModel == null) {
                n35 n35Var = this.a;
                if (n35Var == null) {
                    n35Var = new n35();
                    this.a = n35Var;
                }
                return n35Var.b(str3, str, str2);
            }
            if (Objects.equals(nodeServiceModel.getServiceNode(), NodeServiceModel.SERVICE_GPT)) {
                c(nodeServiceModel);
                return this.b.c(0, str2, str3);
            }
            if (Objects.equals(nodeServiceModel.getServiceNode(), NodeServiceModel.SERVICE_DEEPSEEK)) {
                c(nodeServiceModel);
                return this.b.c(1, str2, str3);
            }
            if (Objects.equals(nodeServiceModel.getServiceNode(), NodeServiceModel.SERVICE_GPT_TRANS)) {
                if (this.c == null) {
                    sz2 sz2Var = new sz2();
                    this.c = sz2Var;
                    sz2Var.b(nodeServiceModel.getNodeKey(), nodeServiceModel.getNodeDesc(), nodeServiceModel.getNodeEndpoint());
                }
                return this.c.c(str, str2, str3);
            }
            n35 n35Var2 = this.a;
            if (n35Var2 == null) {
                n35Var2 = new n35();
                this.a = n35Var2;
            }
            return n35Var2.b(str3, str, str2);
        } catch (Exception e) {
            e.toString();
            e.printStackTrace();
            return null;
        }
    }
}
