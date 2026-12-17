package gp;

import android.content.Context;
import com.google.common.util.concurrent.j0;
import cp.h;
import h8.d;
import java.io.FileNotFoundException;
import m7.i;
import s7.q;
import s7.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f20696b;

    public b(Context context, j0 j0Var) {
        this.f20695a = context;
        this.f20696b = j0Var;
    }

    @Override // s7.r
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s7.r
    public final q b(Object obj, int i11, int i12, i iVar) {
        h hVar = (h) obj;
        if (i11 <= 0 || i12 <= 0) {
            return null;
        }
        try {
            return new q(new d("pdf_page:" + hVar.f15609b.toString() + "/0"), new a(this.f20695a, this.f20696b, hVar));
        } catch (FileNotFoundException e10) {
            throw new RuntimeException(e10);
        }
    }
}
