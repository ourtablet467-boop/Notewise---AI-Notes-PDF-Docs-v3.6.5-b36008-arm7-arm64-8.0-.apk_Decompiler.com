package uc;

import java.util.ListIterator;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class s1 extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41306d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f1 f41307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x0 f41308f;

    public s1(v1 v1Var, f1 f1Var) {
        this.f41307e = f1Var;
        this.f41308f = v1Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.v0
    public x0 I() {
        switch (this.f41306d) {
            case 0:
                return (v1) this.f41308f;
            default:
                return this.f41308f;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.f1, uc.x0
    public int b(Object[] objArr, int i11) {
        switch (this.f41306d) {
            case 1:
                return this.f41307e.b(objArr, i11);
            default:
                return super.b(objArr, i11);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.x0
    public Object[] c() {
        switch (this.f41306d) {
            case 1:
                return this.f41307e.c();
            default:
                return super.c();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.x0
    public int d() {
        switch (this.f41306d) {
            case 1:
                return this.f41307e.d();
            default:
                return super.d();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.x0
    public int e() {
        switch (this.f41306d) {
            case 1:
                return this.f41307e.e();
            default:
                return super.e();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.f1, java.lang.Iterable
    public void forEach(Consumer consumer) {
        switch (this.f41306d) {
            case 1:
                this.f41307e.forEach(consumer);
                break;
            default:
                super.forEach(consumer);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final Object get(int i11) {
        switch (this.f41306d) {
            case 0:
                return ((Map.Entry) this.f41307e.get(i11)).getValue();
            default:
                return this.f41307e.get(i11);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.f1, java.util.List
    public ListIterator listIterator(int i11) {
        switch (this.f41306d) {
            case 1:
                return this.f41307e.listIterator(i11);
            default:
                return super.listIterator(i11);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.f1
    /* JADX INFO: renamed from: p */
    public a listIterator(int i11) {
        switch (this.f41306d) {
            case 1:
                return this.f41307e.listIterator(i11);
            default:
                return super.listIterator(i11);
        }
    }

    public s1(x0 x0Var, f1 f1Var) {
        this.f41308f = x0Var;
        this.f41307e = f1Var;
    }

    public s1(x0 x0Var, Object[] objArr) {
        this(x0Var, f1.h(objArr, objArr.length));
    }
}
