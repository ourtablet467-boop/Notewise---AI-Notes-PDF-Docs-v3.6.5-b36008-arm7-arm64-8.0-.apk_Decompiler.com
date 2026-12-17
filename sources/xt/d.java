package xt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f45574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f45575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f45576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f45577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f45578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f45579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f45580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d[] f45581i;

    static {
        d dVar = new d("GLOBAL_CORNER_RADIUS", 0);
        f45574b = dVar;
        d dVar2 = new d("TOP", 1);
        f45575c = dVar2;
        d dVar3 = new d("BOTTOM", 2);
        f45576d = dVar3;
        d dVar4 = new d("LEFT_TOP", 3);
        f45577e = dVar4;
        d dVar5 = new d("LEFT_BOTTOM", 4);
        f45578f = dVar5;
        d dVar6 = new d("RIGHT_TOP", 5);
        f45579g = dVar6;
        d dVar7 = new d("RIGHT_BOTTOM", 6);
        f45580h = dVar7;
        f45581i = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f45581i.clone();
    }
}
