package w10;

import a9.l;
import io.opentelemetry.contrib.disk.buffering.internal.serialization.deserializers.DeserializationException;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import na.ch;
import t2.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f43763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f43764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f43765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f43766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f43767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f43768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f43769h;

    /* JADX WARN: Code duplicated, block: B:78:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public c b(r10.a aVar, int i11) {
        byte[] bArrU;
        if (((AtomicBoolean) this.f43766e).get()) {
            ((Logger) this.f43764c).fine("Refusing to read from storage after being closed.");
            return null;
        }
        if (i11 > 3) {
            ((Logger) this.f43764c).log(Level.WARNING, "Maximum number of attempts to read buffered data exceeded.");
            return null;
        }
        x10.a aVar2 = (x10.a) ((AtomicReference) this.f43769h).get();
        if (aVar2 == null) {
            ((Logger) this.f43764c).finer("Obtaining a new readableFile from the folderManager.");
            b bVar = (b) this.f43765d;
            synchronized (bVar) {
                bVar.f43756d = null;
                File fileS = bVar.s();
                if (fileS != null) {
                    x10.a aVar3 = new x10.a(fileS, Long.parseLong(fileS.getName()), bVar.f43755c);
                    bVar.f43756d = aVar3;
                    aVar2 = aVar3;
                } else {
                    aVar2 = null;
                }
            }
            ((AtomicReference) this.f43769h).set(aVar2);
            if (aVar2 == null) {
                ((Logger) this.f43764c).fine("Unable to get or create readable file.");
                return null;
            }
        }
        ((Logger) this.f43764c).finer("Attempting to read data from " + aVar2);
        synchronized (aVar2) {
            if (!aVar2.f44831g.get()) {
                synchronized (aVar2) {
                    boolean z5 = TimeUnit.NANOSECONDS.toMillis(aVar2.f44829e.a(true)) >= aVar2.f44830f;
                    if (z5) {
                        aVar2.close();
                    } else {
                        bArrU = aVar2.f44828d.u();
                        if (bArrU == null) {
                            aVar2.s();
                        }
                    }
                }
                if (bArrU != null) {
                    try {
                        aVar.getClass();
                        try {
                            ArrayList arrayListA = ch.a((c20.b) c20.b.f3891e.d(bArrU));
                            ((AtomicBoolean) this.f43767f).set(true);
                            return new c(this, arrayListA, aVar2);
                        } catch (IOException e10) {
                            e = e10;
                            throw new DeserializationException(e);
                        } catch (IllegalStateException e11) {
                            e = e11;
                            throw new DeserializationException(e);
                        }
                    } catch (DeserializationException unused) {
                        aVar2.s();
                    }
                }
                ((AtomicReference) this.f43769h).set(null);
                return b(aVar, i11 + 1);
            }
        }
        bArrU = null;
        if (bArrU != null) {
            aVar.getClass();
            ArrayList arrayListA2 = ch.a((c20.b) c20.b.f3891e.d(bArrU));
            ((AtomicBoolean) this.f43767f).set(true);
            return new c(this, arrayListA2, aVar2);
        }
        ((AtomicReference) this.f43769h).set(null);
        return b(aVar, i11 + 1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f43763b) {
            case 0:
                ((Logger) this.f43764c).fine("Closing disk buffering storage.");
                if (((AtomicBoolean) this.f43766e).compareAndSet(false, true)) {
                    ((b) this.f43765d).close();
                    ((AtomicReference) this.f43768g).set(null);
                    ((AtomicReference) this.f43769h).set(null);
                }
                break;
            default:
                ((l) ((a9.d) ((n40.a) this.f43768g).get())).close();
                break;
        }
    }

    public boolean i(s sVar, int i11) {
        x10.b bVar;
        if (((AtomicBoolean) this.f43766e).get()) {
            ((Logger) this.f43764c).fine("Refusing to write to storage after being closed.");
            return false;
        }
        if (i11 > 3) {
            ((Logger) this.f43764c).log(Level.WARNING, "Max number of attempts to write buffered data exceeded.");
            return false;
        }
        x10.b bVar2 = (x10.b) ((AtomicReference) this.f43768g).get();
        if (bVar2 == null) {
            b bVar3 = (b) this.f43765d;
            synchronized (bVar3) {
                try {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    Instant instant = Clock.systemUTC().instant();
                    long millis = timeUnit.toMillis(TimeUnit.SECONDS.toNanos(instant.getEpochSecond()) + ((long) instant.getNano()));
                    File[] fileArrListFiles = bVar3.f43754b.listFiles();
                    if (fileArrListFiles != null) {
                        int i12 = 0;
                        for (File file : fileArrListFiles) {
                            if (millis > Long.parseLong(file.getName()) + bVar3.f43755c.f55c) {
                                x10.a aVar = bVar3.f43756d;
                                if (aVar != null && file.equals(aVar.f44826b)) {
                                    bVar3.f43756d.close();
                                }
                                if (file.delete()) {
                                    i12++;
                                }
                            }
                        }
                        if (i12 == 0) {
                            bVar3.t(fileArrListFiles);
                        }
                    }
                    bVar = new x10.b(new File(bVar3.f43754b, String.valueOf(millis)), millis, bVar3.f43755c);
                    bVar3.f43757e = bVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            ((AtomicReference) this.f43768g).set(bVar);
            ((Logger) this.f43764c).finer("Created new writableFile: " + bVar);
            bVar2 = bVar;
        }
        synchronized (bVar2) {
            if (!bVar2.f44837g.get()) {
                synchronized (bVar2) {
                    boolean z5 = TimeUnit.NANOSECONDS.toMillis(bVar2.f44834d.a(true)) >= bVar2.f44835e;
                    if (z5) {
                        bVar2.close();
                    } else {
                        int i13 = bVar2.f44838h + ((m20.c) sVar.f39673c).f28347c;
                        bVar2.f44833c.getClass();
                        if (i13 <= 1048576) {
                            sVar.t(bVar2.f44836f);
                            bVar2.f44838h = i13;
                            return true;
                        }
                        bVar2.close();
                    }
                }
            }
        }
        ((AtomicReference) this.f43768g).set(null);
        return i(sVar, i11 + 1);
    }

    public d(b bVar) {
        this.f43763b = 0;
        this.f43764c = Logger.getLogger(d.class.getName());
        this.f43766e = new AtomicBoolean(false);
        this.f43767f = new AtomicBoolean(false);
        this.f43768g = new AtomicReference();
        this.f43769h = new AtomicReference();
        this.f43765d = bVar;
    }
}
