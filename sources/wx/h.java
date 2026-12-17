package wx;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f44750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f44751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f44752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f44753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ h[] f44754f;

    static {
        h hVar = new h("CREATE_NEW_NOTE", 0);
        f44750b = hVar;
        h hVar2 = new h("POSSIBLY_REQUEST_APP_REVIEW", 1);
        f44751c = hVar2;
        h hVar3 = new h("SHOW_PURCHASE_CONGRATS_DIALOG", 2);
        f44752d = hVar3;
        h hVar4 = new h("DATA_NOT_SET", 3);
        f44753e = hVar4;
        f44754f = new h[]{hVar, hVar2, hVar3, hVar4};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f44754f.clone();
    }
}
