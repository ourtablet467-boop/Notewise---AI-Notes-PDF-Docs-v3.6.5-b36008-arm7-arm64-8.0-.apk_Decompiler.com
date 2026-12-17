package k8;

import android.graphics.Matrix;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class z extends w0 implements b0, t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashSet f26152i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f26153j = null;
    public HashSet k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashSet f26154l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashSet f26155m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Matrix f26156n;

    @Override // k8.t0
    public final Set a() {
        return this.k;
    }

    @Override // k8.t0
    public final String b() {
        return this.f26153j;
    }

    @Override // k8.t0
    public final void d(HashSet hashSet) {
        this.f26152i = hashSet;
    }

    @Override // k8.t0
    public final Set e() {
        return this.f26152i;
    }

    @Override // k8.t0
    public final void f(HashSet hashSet) {
        this.f26155m = hashSet;
    }

    @Override // k8.t0
    public final void g(String str) {
        this.f26153j = str;
    }

    @Override // k8.t0
    public final void h(HashSet hashSet) {
        this.f26154l = hashSet;
    }

    @Override // k8.t0
    public final void i(HashSet hashSet) {
        this.k = hashSet;
    }

    @Override // k8.b0
    public final void j(Matrix matrix) {
        this.f26156n = matrix;
    }

    @Override // k8.t0
    public final Set l() {
        return this.f26154l;
    }

    @Override // k8.t0
    public final Set m() {
        return this.f26155m;
    }
}
