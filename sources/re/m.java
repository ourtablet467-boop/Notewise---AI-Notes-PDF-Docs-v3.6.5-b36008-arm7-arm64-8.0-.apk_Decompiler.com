package re;

import com.google.android.gms.internal.p000firebaseauthapi.e9;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FirebaseFirestore f38127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final we.h f38128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final we.k f38129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m0 f38130d;

    public m(FirebaseFirestore firebaseFirestore, we.h hVar, we.k kVar, boolean z5, boolean z11) {
        firebaseFirestore.getClass();
        this.f38127a = firebaseFirestore;
        hVar.getClass();
        this.f38128b = hVar;
        this.f38129c = kVar;
        this.f38130d = new m0(z11, z5);
    }

    public final boolean a() {
        return this.f38129c != null;
    }

    public HashMap b() {
        a2.b.o(n2.q.f29705a, "Provided serverTimestampBehavior value must not be null.");
        i0.j jVar = new i0.j(this.f38127a, 29);
        we.k kVar = this.f38129c;
        if (kVar == null) {
            return null;
        }
        return jVar.d(kVar.f44218e.c().H().o());
    }

    public final String c() {
        return this.f38128b.f44207b.f();
    }

    public Object d(Class cls) {
        return e(cls);
    }

    public Object e(Class cls) {
        la.b0.a(cls, "Provided POJO type must not be null.");
        a2.b.o(n2.q.f29705a, "Provided serverTimestampBehavior value must not be null.");
        HashMap mapB = b();
        if (mapB == null) {
            return null;
        }
        l lVar = new l(this.f38128b, this.f38127a);
        ConcurrentHashMap concurrentHashMap = cf.o.f4241a;
        boolean z5 = false;
        return cf.o.c(mapB, cls, new e9(cf.n.f4237d, lVar, z5, 4));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        we.k kVar = mVar.f38129c;
        if (this.f38127a.equals(mVar.f38127a) && this.f38128b.equals(mVar.f38128b) && this.f38130d.equals(mVar.f38130d)) {
            we.k kVar2 = this.f38129c;
            if (kVar2 == null) {
                if (kVar == null) {
                    return true;
                }
            } else if (kVar != null && kVar2.f44218e.equals(kVar.f44218e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f38128b.f44207b.hashCode() + (this.f38127a.hashCode() * 31)) * 31;
        int iHashCode2 = 0;
        we.k kVar = this.f38129c;
        int iHashCode3 = (iHashCode + (kVar != null ? kVar.f44214a.f44207b.hashCode() : 0)) * 31;
        if (kVar != null) {
            iHashCode2 = kVar.f44218e.hashCode();
        }
        return this.f38130d.hashCode() + ((iHashCode3 + iHashCode2) * 31);
    }

    public final String toString() {
        return "DocumentSnapshot{key=" + this.f38128b + ", metadata=" + this.f38130d + ", doc=" + this.f38129c + '}';
    }
}
