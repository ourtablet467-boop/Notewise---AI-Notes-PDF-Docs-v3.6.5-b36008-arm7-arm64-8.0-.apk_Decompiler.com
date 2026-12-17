package w50;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f43959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f43960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f43961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f43962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f43963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f43964g;

    static {
        b bVar = new b("CPU_ACQUIRED", 0);
        f43959b = bVar;
        b bVar2 = new b("BLOCKING", 1);
        f43960c = bVar2;
        b bVar3 = new b("PARKING", 2);
        f43961d = bVar3;
        b bVar4 = new b("DORMANT", 3);
        f43962e = bVar4;
        b bVar5 = new b("TERMINATED", 4);
        f43963f = bVar5;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
        f43964g = bVarArr;
        sa.a(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f43964g.clone();
    }
}
