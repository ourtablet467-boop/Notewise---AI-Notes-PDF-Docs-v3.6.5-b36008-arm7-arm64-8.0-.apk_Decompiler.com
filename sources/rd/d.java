package rd;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.g0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends q9.a implements qd.o {
    public static final Parcelable.Creator<d> CREATOR = new b(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g0 f38026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f38027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f38028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f38029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f38030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f38031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f38032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f38033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f38034j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public qd.t f38035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l f38036m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f38037n;

    public d(dd.h hVar, ArrayList arrayList) {
        e0.g(hVar);
        hVar.a();
        this.f38028d = hVar.f16865b;
        this.f38029e = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.f38032h = "2";
        l(arrayList);
    }

    @Override // qd.o
    public final Uri a() {
        return this.f38027c.a();
    }

    @Override // qd.o
    public final String c() {
        return this.f38027c.f38080h;
    }

    @Override // qd.o
    public final String d() {
        return this.f38027c.f38076d;
    }

    @Override // qd.o
    public final String e() {
        return this.f38027c.f38075c;
    }

    public final String g() {
        String str;
        Map map;
        g0 g0Var = this.f38026b;
        if (g0Var == null || (str = g0Var.f5168c) == null || (map = (Map) j.a(str).f36707b.get("firebase")) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    @Override // qd.o
    public final String getEmail() {
        return this.f38027c.f38079g;
    }

    @Override // qd.o
    public final String getUid() {
        return this.f38027c.f38074b;
    }

    public final boolean h() {
        String str;
        Boolean bool = this.f38033i;
        if (bool == null || bool.booleanValue()) {
            g0 g0Var = this.f38026b;
            if (g0Var != null) {
                Map map = (Map) j.a(g0Var.f5168c).f36707b.get("firebase");
                str = map != null ? (String) map.get("sign_in_provider") : null;
            } else {
                str = "";
            }
            boolean z5 = true;
            if (this.f38030f.size() > 1 || (str != null && str.equals(rk.c.PAYLOAD_OS_ROOT_CUSTOM))) {
                z5 = false;
            }
            this.f38033i = Boolean.valueOf(z5);
        }
        return this.f38033i.booleanValue();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized d l(List list) {
        try {
            e0.g(list);
            this.f38030f = new ArrayList(list.size());
            this.f38031g = new ArrayList(list.size());
            for (int i11 = 0; i11 < list.size(); i11++) {
                qd.o oVar = (qd.o) list.get(i11);
                if (oVar.e().equals("firebase")) {
                    this.f38027c = (v) oVar;
                } else {
                    this.f38031g.add(oVar.e());
                }
                this.f38030f.add((v) oVar);
            }
            if (this.f38027c == null) {
                this.f38027c = (v) this.f38030f.get(0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    public final void m(ArrayList arrayList) {
        l lVar;
        if (arrayList.isEmpty()) {
            lVar = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            int i11 = 0;
            loop0: while (true) {
                while (true) {
                    if (i11 >= size) {
                        break loop0;
                    }
                    Object obj = arrayList.get(i11);
                    i11++;
                    qd.i iVar = (qd.i) obj;
                    if (iVar instanceof qd.k) {
                        arrayList2.add((qd.k) iVar);
                    } else if (iVar instanceof qd.m) {
                        arrayList3.add((qd.m) iVar);
                    }
                }
            }
            lVar = new l(arrayList2, arrayList3);
        }
        this.f38036m = lVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.g(parcel, 1, this.f38026b, i11);
        tf.g(parcel, 2, this.f38027c, i11);
        tf.h(parcel, 3, this.f38028d);
        tf.h(parcel, 4, this.f38029e);
        tf.k(parcel, 5, this.f38030f);
        tf.i(parcel, 6, this.f38031g);
        tf.h(parcel, 7, this.f38032h);
        boolean zH = h();
        tf.l(parcel, 8, 4);
        parcel.writeInt(zH ? 1 : 0);
        tf.g(parcel, 9, this.f38034j, i11);
        boolean z5 = this.k;
        tf.l(parcel, 10, 4);
        parcel.writeInt(z5 ? 1 : 0);
        tf.g(parcel, 11, this.f38035l, i11);
        tf.g(parcel, 12, this.f38036m, i11);
        tf.k(parcel, 13, this.f38037n);
        tf.n(iM, parcel);
    }
}
