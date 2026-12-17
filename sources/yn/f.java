package yn;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements tc.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ uc.h2 f46519c;

    public /* synthetic */ f(uc.h2 h2Var, int i11) {
        this.f46518b = i11;
        this.f46519c = h2Var;
    }

    @Override // tc.k, java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f46518b) {
            case 0:
                return new Pair(this.f46519c, Boolean.TRUE);
            case 1:
                return new Pair(this.f46519c, Boolean.FALSE);
            default:
                return this.f46519c;
        }
    }
}
