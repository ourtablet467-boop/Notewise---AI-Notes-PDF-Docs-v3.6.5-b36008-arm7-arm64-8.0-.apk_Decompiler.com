package na;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f30182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ i[] f30183c;

    static {
        i iVar = new i("DEFAULT", 0);
        f30182b = iVar;
        f30183c = new i[]{iVar, new i("SIGNED", 1), new i("FIXED", 2)};
    }

    public static i[] values() {
        return (i[]) f30183c.clone();
    }
}
