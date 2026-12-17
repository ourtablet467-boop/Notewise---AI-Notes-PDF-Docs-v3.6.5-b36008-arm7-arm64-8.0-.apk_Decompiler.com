package h00;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f21408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f21409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f21410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f21411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ t[] f21412f;

    static {
        t tVar = new t("PROCESSED", 0);
        f21408b = tVar;
        t tVar2 = new t("REFUSED", 1);
        f21409c = tVar2;
        t tVar3 = new t("DROPPED", 2);
        f21410d = tVar3;
        t tVar4 = new t("MISCARRIED", 3);
        f21411e = tVar4;
        f21412f = new t[]{tVar, tVar2, tVar3, tVar4};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f21412f.clone();
    }
}
