package bx;

import java.util.function.Supplier;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Supplier {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f3773c;

    public /* synthetic */ s(int i11, f1 f1Var) {
        this.f3772b = i11;
        this.f3773c = f1Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f3772b) {
            case 0:
                break;
        }
        return (dx.c) this.f3773c.get(0);
    }
}
