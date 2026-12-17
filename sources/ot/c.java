package ot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f33546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f33547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f33548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f33549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f33550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f33551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f33552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f33553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ c[] f33554j;

    static {
        c cVar = new c("TOP_LEFT", 0);
        f33546b = cVar;
        c cVar2 = new c("TOP", 1);
        f33547c = cVar2;
        c cVar3 = new c("TOP_RIGHT", 2);
        f33548d = cVar3;
        c cVar4 = new c("RIGHT", 3);
        f33549e = cVar4;
        c cVar5 = new c("BOTTOM_RIGHT", 4);
        f33550f = cVar5;
        c cVar6 = new c("BOTTOM", 5);
        f33551g = cVar6;
        c cVar7 = new c("BOTTOM_LEFT", 6);
        f33552h = cVar7;
        c cVar8 = new c("LEFT", 7);
        f33553i = cVar8;
        f33554j = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f33554j.clone();
    }
}
