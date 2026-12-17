package c30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f3982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f3983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f3984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f3985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f3986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n[] f3987g;

    static {
        n nVar = new n("COUNTER", 0);
        f3982b = nVar;
        n nVar2 = new n("UP_DOWN_COUNTER", 1);
        f3983c = nVar2;
        n nVar3 = new n("HISTOGRAM", 2);
        f3984d = nVar3;
        n nVar4 = new n("OBSERVABLE_COUNTER", 3);
        n nVar5 = new n("OBSERVABLE_UP_DOWN_COUNTER", 4);
        n nVar6 = new n("OBSERVABLE_GAUGE", 5);
        f3985e = nVar6;
        n nVar7 = new n("GAUGE", 6);
        f3986f = nVar7;
        f3987g = new n[]{nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f3987g.clone();
    }
}
