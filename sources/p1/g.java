package p1;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import n1.j;
import na.be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f34087a;

    public g(TextView textView) {
        this.f34087a = new f(textView);
    }

    @Override // na.be
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(j.k != null) ? inputFilterArr : this.f34087a.a(inputFilterArr);
    }

    @Override // na.be
    public final boolean b() {
        return this.f34087a.f34086c;
    }

    @Override // na.be
    public final void c(boolean z5) {
        if (j.k != null) {
            this.f34087a.c(z5);
        }
    }

    @Override // na.be
    public final void d(boolean z5) {
        f fVar = this.f34087a;
        if (j.k != null) {
            fVar.d(z5);
        } else {
            fVar.f34086c = z5;
        }
    }

    @Override // na.be
    public final TransformationMethod e(TransformationMethod transformationMethod) {
        return !(j.k != null) ? transformationMethod : this.f34087a.e(transformationMethod);
    }
}
