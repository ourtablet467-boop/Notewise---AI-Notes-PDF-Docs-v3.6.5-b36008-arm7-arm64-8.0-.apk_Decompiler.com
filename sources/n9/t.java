package n9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f29984c = new t(true, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f29986b;

    public t(boolean z5, String str, Exception exc) {
        this.f29985a = z5;
        this.f29986b = exc;
    }

    public static t b(String str) {
        return new t(false, str, null);
    }

    public static t c(String str, Exception exc) {
        return new t(false, str, exc);
    }

    public void a() {
    }
}
