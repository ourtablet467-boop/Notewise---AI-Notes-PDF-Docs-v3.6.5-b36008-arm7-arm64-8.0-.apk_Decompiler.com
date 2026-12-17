package u8;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f41015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c9.a f41016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c9.a f41017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f41018d;

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public b(Context context, c9.a aVar, c9.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f41015a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f41016b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f41017c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f41018d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            b bVar = (b) ((c) obj);
            if (this.f41015a.equals(bVar.f41015a) && this.f41016b.equals(bVar.f41016b) && this.f41017c.equals(bVar.f41017c) && this.f41018d.equals(bVar.f41018d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f41015a.hashCode() ^ 1000003) * 1000003) ^ this.f41016b.hashCode()) * 1000003) ^ this.f41017c.hashCode()) * 1000003) ^ this.f41018d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f41015a);
        sb2.append(", wallClock=");
        sb2.append(this.f41016b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f41017c);
        sb2.append(", backendName=");
        return a2.b.k(sb2, this.f41018d, "}");
    }
}
