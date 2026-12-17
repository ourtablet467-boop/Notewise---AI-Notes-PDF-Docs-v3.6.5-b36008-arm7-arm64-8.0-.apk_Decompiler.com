package f00;

import com.huawei.hms.network.embedded.c4;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f18898c = Logger.getLogger(y0.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f18899d = new i(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final wc.c f18900e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f18901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18902b;

    static {
        wc.c cVar = wc.d.f44180d;
        if (cVar.f44184b != null) {
            wc.a aVar = cVar.f44183a;
            cVar.getClass();
            cVar = new wc.c(aVar, (Character) null);
        }
        f18900e = cVar;
    }

    public final void a(v0 v0Var) {
        if (this.f18902b == 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f18902b;
            if (i11 >= i13) {
                Arrays.fill(this.f18901a, i12 * 2, i13 * 2, (Object) null);
                this.f18902b = i12;
                return;
            }
            if (!Arrays.equals(v0Var.f18890b, e(i11))) {
                byte[] bArrE = e(i11);
                Object[] objArr = this.f18901a;
                int i14 = i12 * 2;
                objArr[i14] = bArrE;
                Object obj = objArr[(i11 * 2) + 1];
                if (objArr instanceof byte[][]) {
                    b(objArr.length);
                }
                this.f18901a[i14 + 1] = obj;
                i12++;
            }
            i11++;
        }
    }

    public final void b(int i11) {
        Object[] objArr = new Object[i11];
        int i12 = this.f18902b;
        if (i12 != 0) {
            System.arraycopy(this.f18901a, 0, objArr, 0, i12 * 2);
        }
        this.f18901a = objArr;
    }

    public final Object c(v0 v0Var) {
        for (int i11 = this.f18902b - 1; i11 >= 0; i11--) {
            if (Arrays.equals(v0Var.f18890b, e(i11))) {
                Object obj = this.f18901a[(i11 * 2) + 1];
                if (obj instanceof byte[]) {
                    return v0Var.a((byte[]) obj);
                }
                throw cg.i.q(obj);
            }
        }
        return null;
    }

    public final void d(y0 y0Var) {
        int i11 = y0Var.f18902b;
        if (i11 == 0) {
            return;
        }
        Object[] objArr = this.f18901a;
        int length = objArr != null ? objArr.length : 0;
        int i12 = this.f18902b;
        int i13 = length - (i12 * 2);
        if (i12 == 0 || i13 < i11 * 2) {
            b((i11 * 2) + (i12 * 2));
        }
        System.arraycopy(y0Var.f18901a, 0, this.f18901a, this.f18902b * 2, y0Var.f18902b * 2);
        this.f18902b += y0Var.f18902b;
    }

    public final byte[] e(int i11) {
        return (byte[]) this.f18901a[i11 * 2];
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    public final void f(v0 v0Var, Object obj) {
        tc.b.k(v0Var, SubscriberAttributeKt.JSON_NAME_KEY);
        tc.b.k(obj, "value");
        int i11 = this.f18902b;
        int i12 = i11 * 2;
        if (i12 == 0) {
            b(Math.max(i11 * 4, 8));
        } else {
            Object[] objArr = this.f18901a;
            if (i12 == (objArr != null ? objArr.length : 0)) {
                b(Math.max(i11 * 4, 8));
            }
        }
        int i13 = this.f18902b;
        this.f18901a[i13 * 2] = v0Var.f18890b;
        this.f18901a[(i13 * 2) + 1] = v0Var.b(obj);
        this.f18902b++;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata(");
        for (int i11 = 0; i11 < this.f18902b; i11++) {
            if (i11 != 0) {
                sb2.append(',');
            }
            byte[] bArrE = e(i11);
            Charset charset = tc.j.f40214a;
            String str = new String(bArrE, charset);
            sb2.append(str);
            sb2.append('=');
            if (str.endsWith("-bin")) {
                Object obj = this.f18901a[(i11 * 2) + 1];
                if (!(obj instanceof byte[])) {
                    a2.b.p(obj);
                    throw null;
                }
                sb2.append(f18900e.c((byte[]) obj));
            } else {
                Object obj2 = this.f18901a[(i11 * 2) + 1];
                if (!(obj2 instanceof byte[])) {
                    a2.b.p(obj2);
                    throw null;
                }
                sb2.append(new String((byte[]) obj2, charset));
            }
        }
        sb2.append(c4.f11940l);
        return sb2.toString();
    }
}
