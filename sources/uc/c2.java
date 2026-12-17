package uc;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class c2 extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.datastore.preferences.protobuf.k f41143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f41144b;

    public c2(int i11) {
        if (i11 > 0) {
            this.f41143a = new g2(i11);
        } else {
            this.f41143a = e2.f41173d;
        }
    }

    @Override // uc.w0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c2 a(Object obj) {
        Objects.requireNonNull(this.f41143a);
        obj.getClass();
        if (this.f41144b) {
            h();
            this.f41144b = false;
        }
        this.f41143a = this.f41143a.a(obj);
        return this;
    }

    public c2 e(h2 h2Var) {
        b(h2Var);
        return this;
    }

    public h2 f() {
        Objects.requireNonNull(this.f41143a);
        this.f41144b = true;
        androidx.datastore.preferences.protobuf.k kVarB = this.f41143a.B();
        this.f41143a = kVarB;
        return kVarB.c();
    }

    public c2 g(c2 c2Var) {
        Objects.requireNonNull(this.f41143a);
        Objects.requireNonNull(c2Var.f41143a);
        if (this.f41144b) {
            h();
            this.f41144b = false;
        }
        androidx.datastore.preferences.protobuf.k kVarA = this.f41143a;
        androidx.datastore.preferences.protobuf.k kVar = c2Var.f41143a;
        kVarA.getClass();
        for (int i11 = 0; i11 < kVar.f876b; i11++) {
            Object obj = ((Object[]) kVar.f877c)[i11];
            Objects.requireNonNull(obj);
            kVarA = kVarA.a(obj);
        }
        this.f41143a = kVarA;
        return this;
    }

    public void h() {
        Objects.requireNonNull(this.f41143a);
        this.f41143a = this.f41143a.e();
    }
}
