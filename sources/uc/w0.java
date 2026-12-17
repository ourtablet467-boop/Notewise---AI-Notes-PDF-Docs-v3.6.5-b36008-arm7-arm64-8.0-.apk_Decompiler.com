package uc;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int c(int i11, int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i12 <= i11) {
            return i11;
        }
        int iHighestOneBit = i11 + (i11 >> 1) + 1;
        if (iHighestOneBit < i12) {
            iHighestOneBit = Integer.highestOneBit(i12 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            iHighestOneBit = Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public abstract w0 a(Object obj);

    public final void b(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }
}
