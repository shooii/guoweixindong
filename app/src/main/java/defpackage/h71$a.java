package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h71$a extends h71$b {
    public final TextView a;
    public final d71 b;
    public boolean c = true;

    public h71$a(TextView textView) {
        this.a = textView;
        this.b = new d71(textView);
    }

    @Override // defpackage.h71$b
    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return !this.c ? f(inputFilterArr) : d(inputFilterArr);
    }

    @Override // defpackage.h71$b
    public void b(boolean z) {
        if (z) {
            j();
        }
    }

    @Override // defpackage.h71$b
    public void c(boolean z) {
        this.c = z;
        j();
        i();
    }

    public final InputFilter[] d(InputFilter[] inputFilterArr) {
        int length = inputFilterArr.length;
        for (InputFilter inputFilter : inputFilterArr) {
            if (inputFilter == this.b) {
                return inputFilterArr;
            }
        }
        InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
        System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
        inputFilterArr2[length] = this.b;
        return inputFilterArr2;
    }

    public final SparseArray e(InputFilter[] inputFilterArr) {
        SparseArray sparseArray = new SparseArray(1);
        for (int i = 0; i < inputFilterArr.length; i++) {
            InputFilter inputFilter = inputFilterArr[i];
            if (inputFilter instanceof d71) {
                sparseArray.put(i, inputFilter);
            }
        }
        return sparseArray;
    }

    public final InputFilter[] f(InputFilter[] inputFilterArr) {
        SparseArray sparseArrayE = e(inputFilterArr);
        if (sparseArrayE.size() == 0) {
            return inputFilterArr;
        }
        int length = inputFilterArr.length;
        InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayE.size()];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (sparseArrayE.indexOfKey(i2) < 0) {
                inputFilterArr2[i] = inputFilterArr[i2];
                i++;
            }
        }
        return inputFilterArr2;
    }

    public void g(boolean z) {
        this.c = z;
    }

    public final TransformationMethod h(TransformationMethod transformationMethod) {
        return transformationMethod instanceof j71 ? ((j71) transformationMethod).a() : transformationMethod;
    }

    public final void i() {
        this.a.setFilters(a(this.a.getFilters()));
    }

    public void j() {
        this.a.setTransformationMethod(l(this.a.getTransformationMethod()));
    }

    public final TransformationMethod k(TransformationMethod transformationMethod) {
        return ((transformationMethod instanceof j71) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new j71(transformationMethod);
    }

    public TransformationMethod l(TransformationMethod transformationMethod) {
        return this.c ? k(transformationMethod) : h(transformationMethod);
    }
}
