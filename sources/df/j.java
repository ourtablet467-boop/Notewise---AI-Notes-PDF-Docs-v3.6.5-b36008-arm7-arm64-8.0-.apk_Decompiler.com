package df;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements ef.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f16929b;

    public /* synthetic */ j(Object obj, int i11) {
        this.f16928a = i11;
        this.f16929b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static j a(Object obj) {
        if (obj != null) {
            return new j(obj, 2);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // n40.a
    public final Object get() {
        switch (this.f16928a) {
            case 0:
                dd.i options = (dd.i) ((j) this.f16929b).f16929b;
                Intrinsics.checkNotNullParameter(options, "options");
                return options.f16880g;
            case 1:
                return new k((l) ((j) this.f16929b).f16929b);
            default:
                return this.f16929b;
        }
    }
}
