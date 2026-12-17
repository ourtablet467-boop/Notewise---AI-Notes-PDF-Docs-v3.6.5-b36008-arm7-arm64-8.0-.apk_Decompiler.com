package g60;

import oa.sa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 g60.a0[], still in use, count: 1, list:
  (r0v1 g60.a0[]) from 0x0036: INVOKE (r0v1 g60.a0[]) STATIC call: oa.sa.a(java.lang.Enum[]):w40.b A[MD:(java.lang.Enum[]):w40.b (m), WRAPPED] (LINE:55)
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
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ w40.b f20297i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f20298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f20299c;

    static {
        f20297i = sa.a(a0VarArr);
    }

    public a0(char c8, char c11) {
        super(str, i);
        this.f20298b = c8;
        this.f20299c = c11;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f20296h.clone();
    }
}
