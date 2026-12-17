package y1;

import android.hardware.HardwareBuffer;
import android.hardware.SyncFence;
import android.os.Build;
import android.view.SurfaceControl;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import v0.h1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SurfaceControl.Transaction f45825b = h1.b();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y1.c
    public final c E(d surfaceControl, boolean z5) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        SurfaceControl.Transaction transaction = this.f45825b;
        Intrinsics.checkNotNullParameter(surfaceControl, "<this>");
        if (!(surfaceControl instanceof k)) {
            throw new IllegalArgumentException("Parent implementation is not for Android T");
        }
        transaction.setVisibility(((k) surfaceControl).f45826a, z5);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // y1.c
    public final c G0(d surfaceControl, HardwareBuffer hardwareBuffer, a2.i iVar, final d50.a aVar) {
        SyncFence syncFence;
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        SurfaceControl.Transaction transaction = this.f45825b;
        Intrinsics.checkNotNullParameter(surfaceControl, "<this>");
        if (!(surfaceControl instanceof k)) {
            throw new IllegalArgumentException("Parent implementation is not for Android T");
        }
        SurfaceControl surfaceControl2 = ((k) surfaceControl).f45826a;
        if (iVar == null) {
            syncFence = null;
        } else {
            if (!(iVar instanceof a2.j)) {
                throw new IllegalArgumentException("Expected SyncFenceCompat implementation for API level 33");
            }
            syncFence = ((a2.j) iVar).f52b;
        }
        transaction.setBuffer(surfaceControl2, hardwareBuffer, syncFence, new Consumer() { // from class: y1.i
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SyncFence syncFence2 = (SyncFence) obj;
                d50.a aVar2 = aVar;
                if (aVar2 != null) {
                    Intrinsics.checkNotNullExpressionValue(syncFence2, "syncFence");
                    aVar2.invoke(new a2.e(syncFence2));
                }
            }
        });
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f45825b.close();
    }

    @Override // y1.c
    public final void commit() {
        this.f45825b.apply();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y1.c
    public final c q(d surfaceControl) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        SurfaceControl.Transaction transaction = this.f45825b;
        Intrinsics.checkNotNullParameter(surfaceControl, "<this>");
        if (!(surfaceControl instanceof k)) {
            throw new IllegalArgumentException("Parent implementation is not for Android T");
        }
        transaction.setLayer(((k) surfaceControl).f45826a, Integer.MAX_VALUE);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // y1.c
    public final c s0(d scImpl) {
        Intrinsics.checkNotNullParameter(scImpl, "scImpl");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            SurfaceControl.Transaction transaction = this.f45825b;
            Intrinsics.checkNotNullParameter(scImpl, "<this>");
            if (!(scImpl instanceof k)) {
                throw new IllegalArgumentException("Parent implementation is not for Android T");
            }
            o.f45829a.a(transaction, ((k) scImpl).f45826a, 1000.0f, 0, 0);
            return this;
        }
        if (i11 < 30) {
            return this;
        }
        SurfaceControl.Transaction transaction2 = this.f45825b;
        Intrinsics.checkNotNullParameter(scImpl, "<this>");
        if (!(scImpl instanceof k)) {
            throw new IllegalArgumentException("Parent implementation is not for Android T");
        }
        n.f45828a.a(transaction2, ((k) scImpl).f45826a, 1000.0f, 0);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // y1.c
    public final c u0(d surfaceControl, d dVar) {
        SurfaceControl surfaceControl2;
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        SurfaceControl.Transaction transaction = this.f45825b;
        Intrinsics.checkNotNullParameter(surfaceControl, "<this>");
        if (!(surfaceControl instanceof k)) {
            throw new IllegalArgumentException("Parent implementation is not for Android T");
        }
        SurfaceControl surfaceControl3 = ((k) surfaceControl).f45826a;
        if (dVar != null) {
            Intrinsics.checkNotNullParameter(dVar, "<this>");
            if (!(dVar instanceof k)) {
                throw new IllegalArgumentException("Parent implementation is not for Android T");
            }
            surfaceControl2 = ((k) dVar).f45826a;
        } else {
            surfaceControl2 = null;
        }
        transaction.reparent(surfaceControl3, surfaceControl2);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y1.c
    public final c y(d surfaceControl, int i11) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        SurfaceControl.Transaction transaction = this.f45825b;
        Intrinsics.checkNotNullParameter(surfaceControl, "<this>");
        if (!(surfaceControl instanceof k)) {
            throw new IllegalArgumentException("Parent implementation is not for Android T");
        }
        transaction.setBufferTransform(((k) surfaceControl).f45826a, i11);
        return this;
    }
}
