package gm;

import oa.sa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v6 gm.p[], still in use, count: 1, list:
  (r5v6 gm.p[]) from 0x002d: INVOKE (r5v6 gm.p[]) STATIC call: oa.sa.a(java.lang.Enum[]):w40.b A[MD:(java.lang.Enum[]):w40.b (m)] (LINE:31)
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
public final class p {
    PROTO_2("proto2"),
    PROTO_3("proto3");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20682b;

    static {
        sa.a(pVarArr);
    }

    public p(String str) {
        super(str, i);
        this.f20682b = str;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f20681e.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f20682b;
    }
}
