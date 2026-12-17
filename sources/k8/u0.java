package k8;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 extends w0 implements v0, t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f26103i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashSet f26104j = null;
    public String k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashSet f26105l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashSet f26106m = null;

    @Override // k8.t0
    public final Set a() {
        return null;
    }

    @Override // k8.t0
    public final String b() {
        return this.k;
    }

    @Override // k8.t0
    public final void d(HashSet hashSet) {
        this.f26104j = hashSet;
    }

    @Override // k8.t0
    public final Set e() {
        return this.f26104j;
    }

    @Override // k8.t0
    public final void f(HashSet hashSet) {
        this.f26106m = hashSet;
    }

    @Override // k8.t0
    public final void g(String str) {
        this.k = str;
    }

    @Override // k8.v0
    public final List getChildren() {
        return this.f26103i;
    }

    @Override // k8.t0
    public final void h(HashSet hashSet) {
        this.f26105l = hashSet;
    }

    @Override // k8.t0
    public final void i(HashSet hashSet) {
    }

    public void k(z0 z0Var) {
        this.f26103i.add(z0Var);
    }

    @Override // k8.t0
    public final Set l() {
        return this.f26105l;
    }

    @Override // k8.t0
    public final Set m() {
        return this.f26106m;
    }
}
