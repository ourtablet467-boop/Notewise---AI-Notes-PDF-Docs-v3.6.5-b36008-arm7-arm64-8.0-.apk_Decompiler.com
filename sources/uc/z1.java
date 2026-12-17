package uc;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z1 extends e5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f41361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Iterator f41362d;

    public z1(e5 e5Var) {
        this.f41362d = e5Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41360b > 0 || this.f41362d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f41360b <= 0) {
            q3 q3Var = (q3) this.f41362d.next();
            this.f41361c = q3Var.b();
            this.f41360b = q3Var.a();
        }
        this.f41360b--;
        Object obj = this.f41361c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
