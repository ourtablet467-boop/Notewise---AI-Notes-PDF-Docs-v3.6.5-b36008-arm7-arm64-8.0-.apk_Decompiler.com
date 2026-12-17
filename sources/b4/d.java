package b4;

import android.util.SparseArray;
import j3.a0;
import j3.i;
import j3.y;
import j3.z;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f2387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f2388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2390d;

    public d(SparseArray sparseArray, long j11, int i11, long j12, long j13) {
        i iVar;
        int i12;
        this.f2388b = sparseArray;
        this.f2389c = j11;
        this.f2390d = i11;
        List list = (List) sparseArray.get(i11);
        if (list == null || list.isEmpty()) {
            iVar = null;
        } else {
            int size = list.size();
            int[] iArrCopyOf = new int[size];
            long[] jArrCopyOf = new long[size];
            long[] jArrCopyOf2 = new long[size];
            long[] jArrCopyOf3 = new long[size];
            int i13 = 0;
            for (int i14 = 0; i14 < size; i14++) {
                c cVar = (c) list.get(i14);
                jArrCopyOf3[i14] = cVar.f2384b;
                jArrCopyOf[i14] = cVar.f2385c;
            }
            while (true) {
                i12 = size - 1;
                if (i13 >= i12) {
                    break;
                }
                int i15 = i13 + 1;
                iArrCopyOf[i13] = (int) (jArrCopyOf[i15] - jArrCopyOf[i13]);
                jArrCopyOf2[i13] = jArrCopyOf3[i15] - jArrCopyOf3[i13];
                i13 = i15;
            }
            int i16 = i12;
            while (i16 > 0 && jArrCopyOf3[i16] >= j11) {
                i16--;
            }
            iArrCopyOf[i16] = (int) ((j12 + j13) - jArrCopyOf[i16]);
            jArrCopyOf2[i16] = j11 - jArrCopyOf3[i16];
            if (i16 < i12) {
                n2.a.u("Discarding trailing cue points with timestamps greater than total duration.");
                int i17 = i16 + 1;
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i17);
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i17);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i17);
                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i17);
            }
            iVar = new i(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
        }
        this.f2387a = iVar;
    }

    @Override // j3.z
    public final boolean c() {
        List list = (List) this.f2388b.get(this.f2390d);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // j3.z
    public final y e(long j11) {
        i iVar = this.f2387a;
        if (iVar != null) {
            return iVar.e(j11);
        }
        a0 a0Var = a0.f24552c;
        return new y(a0Var, a0Var);
    }

    @Override // j3.z
    public final long g() {
        return this.f2389c;
    }
}
