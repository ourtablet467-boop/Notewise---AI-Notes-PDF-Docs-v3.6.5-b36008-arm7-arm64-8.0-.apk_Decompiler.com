package o7;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r implements m7.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f31753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f31754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m7.e f31755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f31756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m7.i f31757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f31758j;

    public r(Object obj, m7.e eVar, int i11, int i12, Map map, Class cls, Class cls2, m7.i iVar) {
        i8.f.c(obj, "Argument must not be null");
        this.f31750b = obj;
        this.f31755g = eVar;
        this.f31751c = i11;
        this.f31752d = i12;
        i8.f.c(map, "Argument must not be null");
        this.f31756h = map;
        i8.f.c(cls, "Resource class must not be null");
        this.f31753e = cls;
        i8.f.c(cls2, "Transcode class must not be null");
        this.f31754f = cls2;
        i8.f.c(iVar, "Argument must not be null");
        this.f31757i = iVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f31750b.equals(rVar.f31750b) && this.f31755g.equals(rVar.f31755g) && this.f31752d == rVar.f31752d && this.f31751c == rVar.f31751c && this.f31756h.equals(rVar.f31756h) && this.f31753e.equals(rVar.f31753e) && this.f31754f.equals(rVar.f31754f) && this.f31757i.equals(rVar.f31757i)) {
                return true;
            }
        }
        return false;
    }

    @Override // m7.e
    public final int hashCode() {
        if (this.f31758j == 0) {
            int iHashCode = this.f31750b.hashCode();
            this.f31758j = iHashCode;
            int iHashCode2 = ((((this.f31755g.hashCode() + (iHashCode * 31)) * 31) + this.f31751c) * 31) + this.f31752d;
            this.f31758j = iHashCode2;
            int iHashCode3 = this.f31756h.hashCode() + (iHashCode2 * 31);
            this.f31758j = iHashCode3;
            int iHashCode4 = this.f31753e.hashCode() + (iHashCode3 * 31);
            this.f31758j = iHashCode4;
            int iHashCode5 = this.f31754f.hashCode() + (iHashCode4 * 31);
            this.f31758j = iHashCode5;
            this.f31758j = this.f31757i.f28567b.hashCode() + (iHashCode5 * 31);
        }
        return this.f31758j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f31750b + ", width=" + this.f31751c + ", height=" + this.f31752d + ", resourceClass=" + this.f31753e + ", transcodeClass=" + this.f31754f + ", signature=" + this.f31755g + ", hashCode=" + this.f31758j + ", transformations=" + this.f31756h + ", options=" + this.f31757i + '}';
    }
}
