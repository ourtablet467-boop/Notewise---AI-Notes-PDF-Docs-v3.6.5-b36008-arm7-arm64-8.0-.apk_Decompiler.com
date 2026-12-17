package tc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class v implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f40218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ v[] f40219c;

    static {
        r rVar = new r();
        f40218b = rVar;
        f40219c = new v[]{rVar, new v() { // from class: tc.s
            @Override // tc.p
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new v() { // from class: tc.t
            @Override // tc.p
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new v() { // from class: tc.u
            @Override // tc.p
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f40219c.clone();
    }
}
