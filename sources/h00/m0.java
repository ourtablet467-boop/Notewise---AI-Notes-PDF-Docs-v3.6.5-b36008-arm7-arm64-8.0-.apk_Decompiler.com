package h00;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f21190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f21192d;

    public m0(nm.a downloadInfoUpdater, mm.l fetchListener) {
        Intrinsics.checkNotNullParameter(downloadInfoUpdater, "downloadInfoUpdater");
        Intrinsics.checkNotNullParameter(fetchListener, "fetchListener");
        this.f21191c = downloadInfoUpdater;
        this.f21192d = fetchListener;
    }

    public void a(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f21190b) {
                    runnable.run();
                } else {
                    ((List) this.f21192d).add(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(jm.e download) {
        Intrinsics.checkNotNullParameter(download, "download");
        if (this.f21190b) {
            return;
        }
        im.l lVar = im.l.COMPLETED;
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        download.k = lVar;
        ((nm.a) this.f21191c).b(download);
        ((im.e) this.f21192d).a(download);
    }

    public void c(jm.e download, rm.b downloadBlock, int i11) {
        Intrinsics.checkNotNullParameter(download, "download");
        Intrinsics.checkNotNullParameter(downloadBlock, "downloadBlock");
        if (this.f21190b) {
            return;
        }
        ((im.e) this.f21192d).g(download, downloadBlock, i11);
    }

    @Override // h00.u
    public void d(f00.y0 y0Var) {
        a(new c0(12, this, y0Var));
    }

    public void e(jm.e download, im.b error, Exception exc) {
        Intrinsics.checkNotNullParameter(download, "download");
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.f21190b) {
            return;
        }
        int i11 = download.f25157t;
        if (download.f25149l == im.b.NO_NETWORK_CONNECTION) {
            im.l lVar = im.l.QUEUED;
            Intrinsics.checkNotNullParameter(lVar, "<set-?>");
            download.k = lVar;
            download.e(qm.a.f36788d);
            ((nm.a) this.f21191c).b(download);
            ((im.e) this.f21192d).b(download, true);
            return;
        }
        int i12 = download.f25158u;
        if (i12 >= i11) {
            im.l lVar2 = im.l.FAILED;
            Intrinsics.checkNotNullParameter(lVar2, "<set-?>");
            download.k = lVar2;
            ((nm.a) this.f21191c).b(download);
            ((im.e) this.f21192d).e(download, error, exc);
            return;
        }
        download.f25158u = i12 + 1;
        im.l lVar3 = im.l.QUEUED;
        Intrinsics.checkNotNullParameter(lVar3, "<set-?>");
        download.k = lVar3;
        download.e(qm.a.f36788d);
        ((nm.a) this.f21191c).b(download);
        ((im.e) this.f21192d).b(download, true);
    }

    public void f(jm.e download, long j11, long j12) {
        Intrinsics.checkNotNullParameter(download, "download");
        if (this.f21190b) {
            return;
        }
        ((im.e) this.f21192d).h(download, j11, j12);
    }

    public void g(jm.e download, List downloadBlocks, int i11) {
        Intrinsics.checkNotNullParameter(download, "download");
        Intrinsics.checkNotNullParameter(downloadBlocks, "downloadBlocks");
        if (this.f21190b) {
            return;
        }
        im.l lVar = im.l.DOWNLOADING;
        download.getClass();
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        download.k = lVar;
        ((nm.a) this.f21191c).b(download);
        ((im.e) this.f21192d).d(download, downloadBlocks, i11);
    }

    public void h(jm.e downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "download");
        if (this.f21190b) {
            return;
        }
        im.l lVar = im.l.DOWNLOADING;
        downloadInfo.getClass();
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        downloadInfo.k = lVar;
        nm.a aVar = (nm.a) this.f21191c;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        i00.b bVar = aVar.f30784a;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        synchronized (bVar.f22748d) {
            ((jm.f) bVar.f22747c).A(downloadInfo);
        }
    }

    @Override // h00.u
    public void j() {
        if (this.f21190b) {
            ((u) this.f21191c).j();
        } else {
            a(new bf.c(this, 16));
        }
    }

    @Override // h00.u
    public void k(f00.k1 k1Var, t tVar, f00.y0 y0Var) {
        a(new com.google.firebase.storage.h(2, this, k1Var, tVar, y0Var));
    }

    @Override // h00.u
    public void l(eg.c cVar) {
        if (this.f21190b) {
            ((u) this.f21191c).l(cVar);
        } else {
            a(new c0(11, this, cVar));
        }
    }

    public m0(u uVar) {
        this.f21192d = new ArrayList();
        this.f21191c = uVar;
    }
}
