package g1;

import java.io.File;
import kotlin.jvm.internal.IntCompanionObject;
import la.p8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f19728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f19729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19730d;

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f19729c = obj;
        this.f19730d |= IntCompanionObject.MIN_VALUE;
        return p8.a(null, null, this);
    }
}
