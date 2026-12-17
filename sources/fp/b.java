package fp;

import android.graphics.Bitmap;
import android.util.Log;
import bo.f;
import com.bumptech.glide.l;
import com.bumptech.glide.load.data.d;
import com.google.android.gms.internal.mlkit_vision_digital_ink.qa;
import com.google.common.util.concurrent.c0;
import com.google.common.util.concurrent.t;
import com.google.common.util.concurrent.y;
import cp.g;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import na.hd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19341c;

    public /* synthetic */ b(Object obj, int i11) {
        this.f19340b = i11;
        this.f19341c = obj;
    }

    private final void c() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        switch (this.f19340b) {
            case 0:
                return Bitmap.class;
            case 1:
                return ByteBuffer.class;
            default:
                return this.f19341c.getClass();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        int i11 = this.f19340b;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        int i11 = this.f19340b;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bumptech.glide.load.data.d
    public final int d() {
        switch (this.f19340b) {
            case 0:
                break;
            case 1:
                break;
        }
        return 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bumptech.glide.load.data.d
    public final void e(l lVar, com.bumptech.glide.load.data.c cVar) {
        int i11 = this.f19340b;
        Object obj = this.f19341c;
        switch (i11) {
            case 0:
                g gVar = (g) obj;
                String str = gVar.f15607b;
                String str2 = gVar.f15608c;
                f fVar = go.a.f20683a;
                y yVarC = y.C(hd.c(com.google.firebase.storage.f.a().c().a("thumbnail/" + str + AgentHeaderCreator.AGENT_DIVIDER + str2).b(1000000L)));
                aq.a aVar = new aq.a(22);
                t tVar = t.f9482b;
                com.google.common.util.concurrent.g gVarJ = c0.j(yVarC, aVar, tVar);
                gVarJ.d(new qa(9, gVarJ, new a(cVar, 0)), tVar);
                break;
            case 1:
                try {
                    cVar.f(i8.b.a((File) obj));
                } catch (IOException e10) {
                    Log.isLoggable("ByteBufferFileLoader", 3);
                    cVar.c(e10);
                    return;
                }
                break;
            default:
                cVar.f(obj);
                break;
        }
    }
}
