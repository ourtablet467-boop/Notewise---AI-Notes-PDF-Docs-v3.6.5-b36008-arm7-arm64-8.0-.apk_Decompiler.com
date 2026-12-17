package am;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f403g;

    static {
        b bVar = new b("BOTTOM", 0);
        f399c = bVar;
        b bVar2 = new b("TOP", 1);
        f400d = bVar2;
        b bVar3 = new b("START", 2);
        f401e = bVar3;
        b bVar4 = new b("END", 3);
        f402f = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f403g = bVarArr;
        sa.a(bVarArr);
        f398b = new a();
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f403g.clone();
    }
}
