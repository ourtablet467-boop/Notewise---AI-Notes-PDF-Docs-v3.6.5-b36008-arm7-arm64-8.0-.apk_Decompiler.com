package tg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o1 f40429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o1 f40430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o1 f40431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o1 f40432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o1[] f40433f;

    static {
        o1 o1Var = new o1("COMPOSITE_FILTER", 0);
        f40429b = o1Var;
        o1 o1Var2 = new o1("FIELD_FILTER", 1);
        f40430c = o1Var2;
        o1 o1Var3 = new o1("UNARY_FILTER", 2);
        f40431d = o1Var3;
        o1 o1Var4 = new o1("FILTERTYPE_NOT_SET", 3);
        f40432e = o1Var4;
        f40433f = new o1[]{o1Var, o1Var2, o1Var3, o1Var4};
    }

    public static o1 valueOf(String str) {
        return (o1) Enum.valueOf(o1.class, str);
    }

    public static o1[] values() {
        return (o1[]) f40433f.clone();
    }
}
