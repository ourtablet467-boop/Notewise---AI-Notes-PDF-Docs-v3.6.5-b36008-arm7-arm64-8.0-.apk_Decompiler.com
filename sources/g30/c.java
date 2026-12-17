package g30;

import c30.d;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f19869a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f19873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f19874f;

    public c(String str, String str2, d dVar, b bVar) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f19871c = str;
        if (str2 == null) {
            throw new NullPointerException("Null description");
        }
        this.f19872d = str2;
        this.f19873e = dVar;
        this.f19874f = bVar;
    }

    public static c a(d dVar, f30.b bVar, b bVar2) {
        c cVar = new c(bVar2.f19863b, bVar2.f19864c, dVar, bVar2);
        cVar.f19869a.set(bVar);
        return cVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f19871c.equalsIgnoreCase(cVar.f19871c) && this.f19872d.equals(cVar.f19872d) && this.f19873e.equals(cVar.f19873e) && this.f19874f.equals(cVar.f19874f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.f19870b;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = ((((((this.f19871c.toLowerCase(Locale.ROOT).hashCode() ^ 1000003) * 1000003) ^ this.f19872d.hashCode()) * 1000003) ^ this.f19873e.hashCode()) * 1000003) ^ this.f19874f.hashCode();
        this.f19870b = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return "MetricDescriptor{name=" + this.f19871c + ", description=" + this.f19872d + ", view=" + this.f19873e + ", sourceInstrument=" + this.f19874f + "}";
    }
}
