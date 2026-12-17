package c4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4058c;

    public e(int i11, float f10, int i12) {
        this.f4056a = i11;
        this.f4057b = i12;
        this.f4058c = f10;
    }

    public static e a(int i11) {
        int i12 = (i11 >> 13) & 7;
        if (i12 == 0) {
            return null;
        }
        return new e(i12, ((i11 & 511) * ((i11 & 512) != 0 ? -1 : 1)) / 10.0f, (i11 >> 10) & 7);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f4056a == eVar.f4056a && this.f4057b == eVar.f4057b && Float.compare(this.f4058c, eVar.f4058c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4058c) + (((this.f4056a * 31) + this.f4057b) * 31);
    }

    public final String toString() {
        return "GainField{name=" + this.f4056a + ", originator=" + this.f4057b + ", gain=" + this.f4058c + '}';
    }
}
