package p;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m2 extends n1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33872a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f33873b;

    public m2(EditText editText) {
        this.f33873b = new WeakReference(editText);
    }

    @Override // n1.h
    public void a() {
        switch (this.f33872a) {
            case 0:
                n2 n2Var = (n2) this.f33873b.get();
                if (n2Var != null) {
                    n2Var.c();
                }
                break;
        }
    }

    @Override // n1.h
    public final void b() {
        switch (this.f33872a) {
            case 0:
                n2 n2Var = (n2) this.f33873b.get();
                if (n2Var != null) {
                    n2Var.c();
                }
                break;
            default:
                p1.h.a((EditText) this.f33873b.get(), 1);
                break;
        }
    }

    public m2(n2 n2Var) {
        this.f33873b = new WeakReference(n2Var);
    }
}
