package z8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f47805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f47806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f47807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c[] f47808e;

    static {
        c cVar = new c("NETWORK_UNMETERED", 0);
        f47805b = cVar;
        c cVar2 = new c("DEVICE_IDLE", 1);
        f47806c = cVar2;
        c cVar3 = new c("DEVICE_CHARGING", 2);
        f47807d = cVar3;
        f47808e = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f47808e.clone();
    }
}
