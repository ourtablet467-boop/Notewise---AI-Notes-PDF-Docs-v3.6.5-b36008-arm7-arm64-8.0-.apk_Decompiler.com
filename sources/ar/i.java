package ar;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f1426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f1427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f1428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f1429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f1430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ i[] f1431g;

    static {
        i iVar = new i("TEXT", 0);
        f1426b = iVar;
        i iVar2 = new i("QUIZ", 1);
        f1427c = iVar2;
        i iVar3 = new i("QUIZ_EVALUATION", 2);
        f1428d = iVar3;
        i iVar4 = new i("PODCAST", 3);
        f1429e = iVar4;
        i iVar5 = new i("ERROR", 4);
        f1430f = iVar5;
        f1431g = new i[]{iVar, iVar2, iVar3, iVar4, iVar5};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f1431g.clone();
    }
}
