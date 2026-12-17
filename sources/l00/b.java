package l00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26900c;

    public b(a aVar) {
        String str = aVar.f26895b;
        this.f26898a = aVar.f26896c;
        int i11 = aVar.f26897d;
        this.f26899b = i11 == -1 ? str.equals("http") ? 80 : str.equals("https") ? 443 : -1 : i11;
        this.f26900c = aVar.toString();
    }

    public static int a(char c8) {
        if (c8 >= '0' && c8 <= '9') {
            return c8 - '0';
        }
        if (c8 >= 'a' && c8 <= 'f') {
            return c8 - 'W';
        }
        if (c8 < 'A' || c8 > 'F') {
            return -1;
        }
        return c8 - '7';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f26900c.equals(this.f26900c);
    }

    public final int hashCode() {
        return this.f26900c.hashCode();
    }

    public final String toString() {
        return this.f26900c;
    }
}
