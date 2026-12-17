package na;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class rc {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static o40.e a(o40.f mode, Function0 initializer) {
        o40.t tVar = o40.t.f31513a;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        int iOrdinal = mode.ordinal();
        if (iOrdinal == 0) {
            return new o40.l(initializer);
        }
        if (iOrdinal == 1) {
            Intrinsics.checkNotNullParameter(initializer, "initializer");
            o40.k kVar = new o40.k();
            kVar.f31496b = initializer;
            kVar.f31497c = tVar;
            return kVar;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        o40.x xVar = new o40.x();
        xVar.f31518b = initializer;
        xVar.f31519c = tVar;
        return xVar;
    }

    public static o40.l b(Function0 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return new o40.l(initializer);
    }
}
