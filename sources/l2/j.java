package l2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f26960a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean a();

    ByteBuffer b();

    h c(h hVar);

    void d(ByteBuffer byteBuffer);

    void e();

    void f(i iVar);

    default long g(long j11) {
        return j11;
    }

    boolean isActive();

    void reset();
}
