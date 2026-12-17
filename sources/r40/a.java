package r40;

import com.huawei.hms.support.sms.common.IRf.AWAT;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f37676c = new a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f37677d = new a(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37678b;

    public /* synthetic */ a(int i11) {
        this.f37678b = i11;
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f37678b) {
            case 0:
                return f37677d;
            default:
                return f37676c;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f37678b) {
            case 0:
                Comparable a3 = (Comparable) obj;
                Comparable b11 = (Comparable) obj2;
                Intrinsics.checkNotNullParameter(a3, "a");
                Intrinsics.checkNotNullParameter(b11, "b");
                return a3.compareTo(b11);
            default:
                Comparable comparable = (Comparable) obj;
                Comparable b12 = (Comparable) obj2;
                Intrinsics.checkNotNullParameter(comparable, AWAT.fTx);
                Intrinsics.checkNotNullParameter(b12, "b");
                return b12.compareTo(comparable);
        }
    }
}
