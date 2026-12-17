package cq;

import ay.b0;
import eo.l;
import java.io.File;
import java.util.function.ToLongFunction;
import nz.j1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements ToLongFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15612a;

    public /* synthetic */ b(int i11) {
        this.f15612a = i11;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.f15612a) {
            case 0:
                return ((dq.d) obj).getCreationTimestamp();
            case 1:
                return ((j1) obj).n();
            case 2:
                return ((File) obj).lastModified();
            case 3:
                return ((l) obj).f18202e;
            case 4:
                return ((File) obj).length();
            case 5:
                return ((b0) obj).f1801c;
            default:
                return ((dx.c) obj).y();
        }
    }
}
