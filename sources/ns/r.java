package ns;

import java.util.Map;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements ToIntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30976b;

    public /* synthetic */ r(Object obj, int i11) {
        this.f30975a = i11;
        this.f30976b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.f30975a) {
            case 0:
                ((s) this.f30976b).getClass();
                int iOrdinal = ((yx.c) obj).f47187c.f47184f.ordinal();
                int i11 = 4;
                if (iOrdinal != 1) {
                    int i12 = 2;
                    if (iOrdinal != 2) {
                        i12 = 3;
                        if (iOrdinal != 3) {
                            return iOrdinal != 4 ? 0 : 1;
                        }
                    }
                    i11 = i12;
                }
                return i11;
            default:
                Integer num = (Integer) ((Map) this.f30976b).getOrDefault(((eh.b) obj).f18089c, 0);
                num.getClass();
                return num.intValue();
        }
    }
}
