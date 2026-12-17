package uc;

import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d5 extends j4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s3 f41165f;

    /* JADX WARN: Illegal instructions before constructor call */
    public d5() {
        s3 s3Var = s3.f41312c;
        super(new TreeMap(s3Var), new b5());
        this.f41165f = s3Var;
    }

    @Override // uc.j4, uc.x
    public final SortedMap a() {
        return super.a();
    }

    @Override // uc.j4
    public final Map c(Object obj) {
        return new c5(this, obj, null, null);
    }
}
