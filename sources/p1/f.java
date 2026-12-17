package p1;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import na.be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f34084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f34085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34086c = true;

    public f(TextView textView) {
        this.f34084a = textView;
        this.f34085b = new d(textView);
    }

    @Override // na.be
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        if (!this.f34086c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i11 = 0; i11 < inputFilterArr.length; i11++) {
                InputFilter inputFilter = inputFilterArr[i11];
                if (inputFilter instanceof d) {
                    sparseArray.put(i11, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i12 = 0;
            for (int i13 = 0; i13 < length; i13++) {
                if (sparseArray.indexOfKey(i13) < 0) {
                    inputFilterArr2[i12] = inputFilterArr[i13];
                    i12++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i14 = 0;
        while (true) {
            d dVar = this.f34085b;
            if (i14 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i14] == dVar) {
                return inputFilterArr;
            }
            i14++;
        }
    }

    @Override // na.be
    public final boolean b() {
        return this.f34086c;
    }

    @Override // na.be
    public final void c(boolean z5) {
        if (z5) {
            TextView textView = this.f34084a;
            textView.setTransformationMethod(e(textView.getTransformationMethod()));
        }
    }

    @Override // na.be
    public final void d(boolean z5) {
        this.f34086c = z5;
        TextView textView = this.f34084a;
        textView.setTransformationMethod(e(textView.getTransformationMethod()));
        textView.setFilters(a(textView.getFilters()));
    }

    @Override // na.be
    public final TransformationMethod e(TransformationMethod transformationMethod) {
        if (this.f34086c) {
            if (transformationMethod instanceof i) {
                return transformationMethod;
            }
            return transformationMethod instanceof PasswordTransformationMethod ? transformationMethod : new i(transformationMethod);
        }
        if (transformationMethod instanceof i) {
            transformationMethod = ((i) transformationMethod).f34091b;
        }
        return transformationMethod;
    }
}
