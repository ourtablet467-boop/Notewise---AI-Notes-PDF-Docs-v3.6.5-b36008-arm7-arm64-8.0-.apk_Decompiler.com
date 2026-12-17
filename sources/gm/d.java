package gm;

import kotlin.NoWhenBranchMatchedException;
import oa.sa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v9 gm.d[], still in use, count: 1, list:
  (r7v9 gm.d[]) from 0x0047: INVOKE (r7v9 gm.d[]) STATIC call: oa.sa.a(java.lang.Enum[]):w40.b A[MD:(java.lang.Enum[]):w40.b (m)] (LINE:48)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20646b;

    static {
        sa.a(dVarArr);
    }

    public d(int i11) {
        super(str, i);
        this.f20646b = i11;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f20645g.clone();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final h a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return h.k;
        }
        if (iOrdinal == 1) {
            return h.f20657l;
        }
        if (iOrdinal == 2) {
            return h.f20659n;
        }
        if (iOrdinal == 3) {
            return h.f20655i;
        }
        throw new NoWhenBranchMatchedException();
    }
}
