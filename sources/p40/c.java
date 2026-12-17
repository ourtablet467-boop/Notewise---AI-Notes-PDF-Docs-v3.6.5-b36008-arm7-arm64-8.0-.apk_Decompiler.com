package p40;

import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import na.ee;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends d implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f34251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34253d;

    public c(d list, int i11, int i12) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f34251b = list;
        this.f34252c = i11;
        ee.b(i11, i12, list.a());
        this.f34253d = i12 - i11;
    }

    @Override // p40.a
    public final int a() {
        return this.f34253d;
    }

    @Override // p40.d, java.util.List
    public final List subList(int i11, int i12) {
        ee.b(i11, i12, this.f34253d);
        int i13 = this.f34252c;
        return new c(this.f34251b, i11 + i13, i13 + i12);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        int i12 = this.f34253d;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, pXMeoIIoiRI.WlwVzQOQtDUgIQB, i12, ", size: "));
        }
        return this.f34251b.get(this.f34252c + i11);
    }
}
