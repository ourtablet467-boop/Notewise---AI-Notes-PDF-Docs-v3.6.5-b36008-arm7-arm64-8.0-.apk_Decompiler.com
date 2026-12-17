package l2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f26949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f26950b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f26951c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26952d;

    public g(f1 f1Var) {
        this.f26949a = f1Var;
        h hVar = h.f26953e;
        this.f26952d = false;
    }

    public final void a() {
        i iVar = i.f26958b;
        ArrayList arrayList = this.f26950b;
        arrayList.clear();
        this.f26952d = false;
        long jG = iVar.f26959a;
        int i11 = 0;
        while (true) {
            f1 f1Var = this.f26949a;
            if (i11 >= f1Var.size()) {
                break;
            }
            j jVar = (j) f1Var.get(i11);
            jVar.f(new i(jG));
            if (jVar.isActive()) {
                jG = jVar.g(jG);
                tc.b.q(jG >= 0);
                arrayList.add(jVar);
            }
            i11++;
        }
        this.f26951c = new ByteBuffer[arrayList.size()];
        for (int i12 = 0; i12 <= b(); i12++) {
            this.f26951c[i12] = ((j) arrayList.get(i12)).b();
        }
    }

    public final int b() {
        return this.f26951c.length - 1;
    }

    public final boolean c() {
        return this.f26952d && ((j) this.f26950b.get(b())).a() && !this.f26951c[b()].hasRemaining();
    }

    public final boolean d() {
        return !this.f26950b.isEmpty();
    }

    public final void e(ByteBuffer byteBuffer) {
        boolean z5;
        for (boolean z11 = true; z11; z11 = z5) {
            z5 = false;
            for (int i11 = 0; i11 <= b(); i11++) {
                if (!this.f26951c[i11].hasRemaining()) {
                    ArrayList arrayList = this.f26950b;
                    j jVar = (j) arrayList.get(i11);
                    if (!jVar.a()) {
                        ByteBuffer byteBuffer2 = i11 > 0 ? this.f26951c[i11 - 1] : byteBuffer.hasRemaining() ? byteBuffer : j.f26960a;
                        long jRemaining = byteBuffer2.remaining();
                        jVar.d(byteBuffer2);
                        this.f26951c[i11] = jVar.b();
                        z5 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f26951c[i11].hasRemaining();
                    } else if (!this.f26951c[i11].hasRemaining() && i11 < b()) {
                        ((j) arrayList.get(i11 + 1)).e();
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        f1 f1Var = ((g) obj).f26949a;
        f1 f1Var2 = this.f26949a;
        if (f1Var2.size() != f1Var.size()) {
            return false;
        }
        for (int i11 = 0; i11 < f1Var2.size(); i11++) {
            if (f1Var2.get(i11) != f1Var.get(i11)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f26949a.hashCode();
    }
}
