package cv;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f15686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f15687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c[] f15688d;

    static {
        c cVar = new c("CIRCLE_TO_LASSO", 0);
        f15686b = cVar;
        c cVar2 = new c("SCRIBBLE_ERASE", 1);
        f15687c = cVar2;
        f15688d = new c[]{cVar, cVar2};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f15688d.clone();
    }
}
