package pw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f35958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f35959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f35960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f35961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s f35962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final s f35963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final s f35964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final s f35965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ s[] f35966j;

    static {
        s sVar = new s("SKETCH_OPERATION", 0);
        f35958b = sVar;
        s sVar2 = new s("PENDING_SKETCH_OPERATION", 1);
        f35959c = sVar2;
        s sVar3 = new s("SKETCH_OPERATION_FOR_TEXT_SELECTION", 2);
        f35960d = sVar3;
        s sVar4 = new s("SKETCH_OPERATION_FOR_ZOOMBOX_BOUND", 3);
        f35961e = sVar4;
        s sVar5 = new s("WIDGET_INTERACTION", 4);
        f35962f = sVar5;
        s sVar6 = new s("SCROLL", 5);
        f35963g = sVar6;
        s sVar7 = new s("ZOOM_AND_PAN", 6);
        f35964h = sVar7;
        s sVar8 = new s("IGNORED", 7);
        f35965i = sVar8;
        f35966j = new s[]{sVar, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7, sVar8};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f35966j.clone();
    }
}
