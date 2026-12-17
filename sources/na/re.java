package na;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class re {
    public static AbstractList a(List list, pa.mg mgVar) {
        return list instanceof RandomAccess ? new pa.r(list, mgVar) : new pa.s(list, mgVar);
    }
}
