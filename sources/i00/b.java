package i00;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.ZipException;
import kotlin.jvm.internal.Intrinsics;
import lo.h0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f22747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f22748d;

    public /* synthetic */ b(Closeable closeable, Object obj, int i11) {
        this.f22746b = i11;
        this.f22748d = closeable;
        this.f22747c = obj;
    }

    public static b t(n70.b bVar) {
        List list;
        h0 h0Var = new h0(bVar);
        ArrayList arrayList = new ArrayList();
        n70.b bVar2 = (n70.b) h0Var.f27938d;
        if (bVar2.f29925b.limit() < 22) {
            throw new ZipException("The archive is not a ZIP archive.");
        }
        bVar2.j(((long) bVar2.f29925b.limit()) - 22);
        ByteBuffer byteBuffer = (ByteBuffer) h0Var.f27937c;
        byteBuffer.rewind();
        bVar2.read(byteBuffer);
        byteBuffer.flip();
        if (byteBuffer.getLong() != 101010256) {
            throw new ZipException("The archive is not a ZIP archive.");
        }
        h0Var.B(8);
        bVar2.j(h0Var.r());
        while (h0Var.r() == 33639248) {
            h0Var.B(16);
            long jR = h0Var.r();
            h0Var.B(4);
            int iT = h0Var.t();
            int iT2 = h0Var.t();
            int iT3 = h0Var.t();
            h0Var.B(8);
            long jR2 = h0Var.r();
            byte[] bArr = new byte[iT];
            bVar2.read(ByteBuffer.wrap(bArr));
            String str = new String(bArr, Charset.forName("UTF-8"));
            h0Var.B(iT2 + iT3);
            n70.c cVar = new n70.c();
            cVar.f29927b = -1L;
            cVar.f29928c = jR;
            cVar.f29929d = jR2;
            cVar.f29926a = str;
            arrayList.add(cVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            n70.c cVar2 = (n70.c) obj;
            long j11 = cVar2.f29929d;
            bVar2.j(26 + j11);
            cVar2.f29927b = j11 + 30 + ((long) h0Var.t()) + ((long) h0Var.t());
            String str2 = cVar2.f29926a;
            if (linkedHashMap.containsKey(str2)) {
                list = (List) linkedHashMap.get(str2);
            } else {
                ArrayList arrayList2 = new ArrayList();
                linkedHashMap.put(str2, arrayList2);
                list = arrayList2;
            }
            list.add(cVar2);
        }
        return new b(bVar, linkedHashMap, 2);
    }

    public void A(k00.a aVar, byte[] bArr) {
        k00.i iVar = (k00.i) this.f22747c;
        synchronized (iVar) {
            try {
                if (iVar.f25421f) {
                    throw new IOException("closed");
                }
                if (aVar.f25380b == -1) {
                    Locale locale = Locale.US;
                    throw new IllegalArgumentException("errorCode.httpCode == -1");
                }
                iVar.b(0, bArr.length + 8, (byte) 7, (byte) 0);
                iVar.f25417b.writeInt(0);
                iVar.f25417b.writeInt(aVar.f25380b);
                if (bArr.length > 0) {
                    iVar.f25417b.write(bArr);
                }
                iVar.f25417b.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void B(int i11, int i12, boolean z5) {
        if (z5) {
            ((c) this.f22748d).f22759m++;
        }
        k00.i iVar = (k00.i) this.f22747c;
        synchronized (iVar) {
            if (iVar.f25421f) {
                throw new IOException("closed");
            }
            iVar.b(0, 8, (byte) 6, z5 ? (byte) 1 : (byte) 0);
            iVar.f25417b.writeInt(i11);
            iVar.f25417b.writeInt(i12);
            iVar.f25417b.flush();
        }
    }

    public void D(int i11, k00.a aVar) {
        ((c) this.f22748d).f22759m++;
        k00.i iVar = (k00.i) this.f22747c;
        synchronized (iVar) {
            if (iVar.f25421f) {
                throw new IOException("closed");
            }
            if (aVar.f25380b == -1) {
                throw new IllegalArgumentException();
            }
            iVar.b(i11, 4, (byte) 3, (byte) 0);
            iVar.f25417b.writeInt(aVar.f25380b);
            iVar.f25417b.flush();
        }
    }

    public void I(k00.l lVar) {
        int i11;
        k00.i iVar = (k00.i) this.f22747c;
        synchronized (iVar) {
            try {
                if (iVar.f25421f) {
                    throw new IOException("closed");
                }
                int i12 = 0;
                iVar.b(0, Integer.bitCount(lVar.f25430c) * 6, (byte) 4, (byte) 0);
                while (i12 < 10) {
                    if (lVar.g(i12)) {
                        if (i12 == 4) {
                            i11 = 3;
                        } else {
                            i11 = i12 == 7 ? 4 : i12;
                        }
                        iVar.f25417b.writeShort(i11);
                        iVar.f25417b.writeInt(lVar.f25429b[i12]);
                    }
                    i12++;
                }
                iVar.f25417b.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(k00.l lVar) {
        ((c) this.f22748d).f22759m++;
        k00.i iVar = (k00.i) this.f22747c;
        synchronized (iVar) {
            if (iVar.f25421f) {
                throw new IOException("closed");
            }
            int i11 = iVar.f25420e;
            if ((lVar.f25430c & 32) != 0) {
                i11 = lVar.f25429b[5];
            }
            iVar.f25420e = i11;
            iVar.b(0, 0, (byte) 4, (byte) 1);
            iVar.f25417b.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f22746b) {
            case 0:
                ((k00.i) this.f22747c).close();
                return;
            case 1:
                synchronized (this.f22748d) {
                    ((jm.f) this.f22747c).close();
                }
                return;
            default:
                ((n70.b) this.f22748d).getClass();
                return;
        }
    }

    public void flush() {
        k00.i iVar = (k00.i) this.f22747c;
        synchronized (iVar) {
            if (iVar.f25421f) {
                throw new IOException("closed");
            }
            iVar.f25417b.flush();
        }
    }

    public void s() {
        k00.i iVar = (k00.i) this.f22747c;
        synchronized (iVar) {
            try {
                if (iVar.f25421f) {
                    throw new IOException("closed");
                }
                Logger logger = k00.j.f25422a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(">> CONNECTION " + k00.j.f25423b.e());
                }
                iVar.f25417b.write(k00.j.f25423b.s());
                iVar.f25417b.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public jm.e u(String file) {
        jm.e eVarJ;
        Intrinsics.checkNotNullParameter(file, "file");
        synchronized (this.f22748d) {
            eVarJ = ((jm.f) this.f22747c).j(file);
        }
        return eVarJ;
    }

    public void v0(jm.e downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        synchronized (this.f22748d) {
            ((jm.f) this.f22747c).z(downloadInfo);
        }
    }

    public List w(int i11) {
        List listK;
        synchronized (this.f22748d) {
            listK = ((jm.f) this.f22747c).k(i11);
        }
        return listK;
    }

    public void w0(int i11, long j11) {
        k00.i iVar = (k00.i) this.f22747c;
        synchronized (iVar) {
            if (iVar.f25421f) {
                throw new IOException("closed");
            }
            if (j11 == 0 || j11 > 2147483647L) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j11);
            }
            iVar.b(i11, 4, (byte) 8, (byte) 0);
            iVar.f25417b.writeInt((int) j11);
            iVar.f25417b.flush();
        }
    }

    public List z(im.i prioritySort) {
        List listS;
        Intrinsics.checkNotNullParameter(prioritySort, "prioritySort");
        synchronized (this.f22748d) {
            listS = ((jm.f) this.f22747c).s(prioritySort);
        }
        return listS;
    }

    public b(jm.f fetchDatabaseManager) {
        this.f22746b = 1;
        Intrinsics.checkNotNullParameter(fetchDatabaseManager, "fetchDatabaseManager");
        this.f22747c = fetchDatabaseManager;
        g60.u uVar = fetchDatabaseManager.f25161b;
        this.f22748d = new Object();
    }
}
