package qq;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f36872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f36873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f36874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f36875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f36876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f36877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f36878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f36879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f36880j;
    public static final d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f36881l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ d[] f36882m;

    static {
        d dVar = new d("ArchAbove", 0);
        f36872b = dVar;
        d dVar2 = new d("ArchBelow", 1);
        f36873c = dVar2;
        d dVar3 = new d("CaretAbove", 2);
        f36874d = dVar3;
        d dVar4 = new d("CaretBelow", 3);
        f36875e = dVar4;
        d dVar5 = new d("Circle", 4);
        f36876f = dVar5;
        d dVar6 = new d("CornerDownLeft", 5);
        f36877g = dVar6;
        d dVar7 = new d("Scribble", 6);
        f36878h = dVar7;
        d dVar8 = new d("Strike", 7);
        f36879i = dVar8;
        d dVar9 = new d("VerticalBar", 8);
        f36880j = dVar9;
        d dVar10 = new d("Writing", 9);
        k = dVar10;
        d dVar11 = new d("Unrecognized", 10);
        f36881l = dVar11;
        f36882m = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f36882m.clone();
    }
}
