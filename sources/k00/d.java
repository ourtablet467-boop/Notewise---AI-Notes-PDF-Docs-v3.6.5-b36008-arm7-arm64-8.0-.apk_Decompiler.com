package k00;

import com.google.android.material.datepicker.n;
import com.huawei.hms.network.embedded.p9;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f25400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f25401e;

    public d(int i11, int i12) {
        this(IntCompanionObject.MIN_VALUE, i11, i12);
    }

    public void a() {
        int i11 = this.f25399c;
        this.f25399c = i11 == Integer.MIN_VALUE ? this.f25397a : i11 + this.f25398b;
        this.f25401e = ((String) this.f25400d) + this.f25399c;
    }

    public void b(b bVar) {
        int i11;
        int i12 = bVar.f25388c;
        if (i12 > 4096) {
            Arrays.fill((b[]) this.f25401e, (Object) null);
            this.f25398b = ((b[]) this.f25401e).length - 1;
            this.f25397a = 0;
            this.f25399c = 0;
            return;
        }
        int i13 = (this.f25399c + i12) - p9.b.k;
        if (i13 > 0) {
            int length = ((b[]) this.f25401e).length - 1;
            int i14 = 0;
            while (true) {
                i11 = this.f25398b;
                if (length < i11 || i13 <= 0) {
                    break;
                }
                int i15 = ((b[]) this.f25401e)[length].f25388c;
                i13 -= i15;
                this.f25399c -= i15;
                this.f25397a--;
                i14++;
                length--;
            }
            b[] bVarArr = (b[]) this.f25401e;
            int i16 = i11 + 1;
            System.arraycopy(bVarArr, i16, bVarArr, i16 + i14, this.f25397a);
            this.f25398b += i14;
        }
        int i17 = this.f25397a + 1;
        b[] bVarArr2 = (b[]) this.f25401e;
        if (i17 > bVarArr2.length) {
            b[] bVarArr3 = new b[bVarArr2.length * 2];
            System.arraycopy(bVarArr2, 0, bVarArr3, bVarArr2.length, bVarArr2.length);
            this.f25398b = ((b[]) this.f25401e).length - 1;
            this.f25401e = bVarArr3;
        }
        int i18 = this.f25398b;
        this.f25398b = i18 - 1;
        ((b[]) this.f25401e)[i18] = bVar;
        this.f25397a++;
        this.f25399c += i12;
    }

    public void c() {
        if (this.f25399c == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public void d(l60.k kVar) {
        e(kVar.d(), 127, 0);
        ((l60.h) this.f25400d).T0(kVar);
    }

    public void e(int i11, int i12, int i13) {
        l60.h hVar = (l60.h) this.f25400d;
        if (i11 < i12) {
            hVar.V0(i11 | i13);
            return;
        }
        hVar.V0(i13 | i12);
        int i14 = i11 - i12;
        while (i14 >= 128) {
            hVar.V0(128 | (i14 & 127));
            i14 >>>= 7;
        }
        hVar.V0(i14);
    }

    public d(int i11, int i12, int i13) {
        String str;
        if (i11 != Integer.MIN_VALUE) {
            str = i11 + AgentHeaderCreator.AGENT_DIVIDER;
        } else {
            str = "";
        }
        this.f25400d = str;
        this.f25397a = i12;
        this.f25398b = i13;
        this.f25399c = IntCompanionObject.MIN_VALUE;
        this.f25401e = "";
    }

    public d(l60.h hVar) {
        this.f25401e = new b[8];
        this.f25398b = 7;
        this.f25400d = hVar;
    }

    public d(sd.d surfaceControl, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        this.f25400d = surfaceControl;
        this.f25397a = i11;
        this.f25398b = i12;
        this.f25399c = i13;
        n nVar = new n();
        nVar.f8945f = new float[16];
        this.f25401e = nVar;
    }
}
