package f00;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f18828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f18829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f18830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f18831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f18832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f18833g;

    static {
        l lVar = new l("CONNECTING", 0);
        f18828b = lVar;
        l lVar2 = new l("READY", 1);
        f18829c = lVar2;
        l lVar3 = new l("TRANSIENT_FAILURE", 2);
        f18830d = lVar3;
        l lVar4 = new l("IDLE", 3);
        f18831e = lVar4;
        l lVar5 = new l("SHUTDOWN", 4);
        f18832f = lVar5;
        f18833g = new l[]{lVar, lVar2, lVar3, lVar4, lVar5};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f18833g.clone();
    }
}
