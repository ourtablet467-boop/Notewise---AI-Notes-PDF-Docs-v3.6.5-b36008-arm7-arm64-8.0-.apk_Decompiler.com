package vo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f43516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f43517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f43518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f43519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f43520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f43521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ n[] f43522h;

    static {
        n nVar = new n("MAIN_NOTE", 0);
        f43516b = nVar;
        n nVar2 = new n("PAGE", 1);
        f43517c = nVar2;
        n nVar3 = new n("PDF", 2);
        f43518d = nVar3;
        n nVar4 = new n("IMAGE", 3);
        f43519e = nVar4;
        n nVar5 = new n("AUDIO_RECORDING", 4);
        f43520f = nVar5;
        n nVar6 = new n("VIDEO", 5);
        f43521g = nVar6;
        f43522h = new n[]{nVar, nVar2, nVar3, nVar4, nVar5, nVar6};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f43522h.clone();
    }
}
