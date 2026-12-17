package sp;

import android.content.Context;
import androidx.lifecycle.g1;
import androidx.lifecycle.i0;
import at.f0;
import com.google.android.gms.internal.mlkit_vision_digital_ink.tu;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.j0;
import cy.g0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import pf.q;
import uc.b0;
import uc.f1;
import uc.w3;
import yn.t2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f39384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f39385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0 f39386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vo.i f39387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t2 f39388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mz.g f39389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f39390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final tu f39391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f39392j;
    public final i0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ListenableFuture f39393l;

    public l(Context context, j0 j0Var, j0 j0Var2, vo.i iVar, t2 t2Var, mz.g gVar, q qVar, tu tuVar) {
        tp.a aVarD = tp.d.D();
        aVarD.o(g0.EXPORT_FORMAT_PDF);
        aVarD.s(tp.c.STATE_LOADING);
        this.f39392j = new i0((tp.d) aVarD.m19build());
        int i11 = f1.f41183c;
        this.k = new i0(w3.f41348e);
        this.f39384b = context;
        this.f39385c = j0Var;
        this.f39386d = j0Var2;
        this.f39387e = iVar;
        this.f39388f = t2Var;
        this.f39389g = gVar;
        this.f39390h = qVar;
        this.f39391i = tuVar;
    }

    public static ArrayList H(File file) {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    arrayList.addAll(H(file2));
                } else {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    public final tp.d I() {
        tp.d dVar = (tp.d) this.f39392j.d();
        if (dVar == null) {
            tp.a aVarD = tp.d.D();
            aVarD.o(g0.EXPORT_FORMAT_PDF);
            aVarD.s(tp.c.STATE_LOADING);
            dVar = (tp.d) aVarD.m19build();
        }
        return dVar;
    }

    public final void J(String str, Double d11) {
        i0 i0Var = this.k;
        Collection collection = (f1) i0Var.d();
        if (collection == null) {
            int i11 = f1.f41183c;
            collection = w3.f41348e;
        }
        Stream map = collection.stream().map(new f0(21, str, d11));
        int i12 = f1.f41183c;
        i0Var.l((f1) map.collect(b0.f41128a));
    }

    public final void K(tp.c cVar) {
        tp.c cVarB = I().B();
        if (cVar != tp.c.STATE_EXPORT_SUCCESS || (cVarB != tp.c.STATE_ERROR && cVarB != tp.c.STATE_IDLE)) {
            tp.a aVar = (tp.a) I().m27toBuilder();
            aVar.s(cVar);
            this.f39392j.l((tp.d) aVar.m19build());
        }
    }

    public final void L(ArrayList arrayList, File file, ZipOutputStream zipOutputStream, long j11) throws InterruptedException, IOException {
        byte[] bArr = new byte[8192];
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        long j12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            File file2 = (File) obj;
            ListenableFuture listenableFuture = this.f39393l;
            if (listenableFuture != null && listenableFuture.isCancelled()) {
                throw new InterruptedException("Export cancelled during zipping");
            }
            if (!file2.isHidden()) {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    zipOutputStream.putNextEntry(new ZipEntry(file2.getPath().substring(file.getPath().length() + 1)));
                    while (true) {
                        int i13 = fileInputStream.read(bArr);
                        if (i13 <= 0) {
                            break;
                        }
                        zipOutputStream.write(bArr, i11, i13);
                        long j13 = j12 + ((long) i13);
                        if (j11 > 0) {
                            this.f39386d.execute(new g(this, j13 / j11));
                        }
                        j12 = j13;
                        i11 = 0;
                    }
                    zipOutputStream.closeEntry();
                    fileInputStream.close();
                    i11 = 0;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
        }
    }
}
