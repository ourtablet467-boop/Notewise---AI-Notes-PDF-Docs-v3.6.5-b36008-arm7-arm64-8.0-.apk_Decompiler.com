package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47476b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47477c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47478d = -1;

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final d clone() {
        try {
            return (d) super.clone();
        } catch (Exception unused) {
            return null;
        }
    }

    public abstract h d(a2 a2Var);

    public int e() {
        return this.f47476b;
    }

    public int f() {
        return this.f47476b;
    }
}
