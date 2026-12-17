package n1;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import com.google.android.gms.common.api.internal.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import oa.n0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f29585j = new Object();
    public static volatile j k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f29586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w.f f29587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f29588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f29589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f29590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f29591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p30.c f29592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f29593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f29594i;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public j(q qVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f29586a = reentrantReadWriteLock;
        this.f29588c = 3;
        i iVar = (i) qVar.f20151b;
        this.f29591f = iVar;
        int i11 = qVar.f20150a;
        this.f29593h = i11;
        this.f29594i = (d) qVar.f20152c;
        this.f29589d = new Handler(Looper.getMainLooper());
        this.f29587b = new w.f(0);
        this.f29592g = new p30.c(21);
        f fVar = new f(this);
        this.f29590e = fVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i11 == 0) {
            try {
                this.f29588c = 0;
            } catch (Throwable th2) {
                this.f29586a.writeLock().unlock();
                throw th2;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                iVar.b(new e(fVar));
            } catch (Throwable th3) {
                d(th3);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static j a() {
        j jVar;
        synchronized (f29585j) {
            try {
                jVar = k;
                if (!(jVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int b() {
        this.f29586a.readLock().lock();
        try {
            int i11 = this.f29588c;
            this.f29586a.readLock().unlock();
            return i11;
        } catch (Throwable th2) {
            this.f29586a.readLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void c() {
        if (!(this.f29593h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f29586a.writeLock().lock();
        try {
            if (this.f29588c == 0) {
                this.f29586a.writeLock().unlock();
                return;
            }
            this.f29588c = 0;
            this.f29586a.writeLock().unlock();
            f fVar = this.f29590e;
            j jVar = (j) fVar.f29584c;
            try {
                jVar.f29591f.b(new e(fVar));
            } catch (Throwable th2) {
                jVar.d(th2);
            }
        } catch (Throwable th3) {
            this.f29586a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f29586a.writeLock().lock();
        try {
            this.f29588c = 2;
            arrayList.addAll(this.f29587b);
            this.f29587b.clear();
            this.f29586a.writeLock().unlock();
            this.f29589d.post(new g0(arrayList, this.f29588c, th2));
        } catch (Throwable th3) {
            this.f29586a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0174  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8 A[Catch: all -> 0x00bd, TryCatch #3 {all -> 0x00bd, blocks: (B:39:0x0085, B:56:0x00d0, B:58:0x00de, B:60:0x00e3, B:62:0x00e8, B:64:0x00fe, B:65:0x0103, B:42:0x008d, B:44:0x0093, B:46:0x00a5), top: B:121:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe A[Catch: all -> 0x00bd, TryCatch #3 {all -> 0x00bd, blocks: (B:39:0x0085, B:56:0x00d0, B:58:0x00de, B:60:0x00e3, B:62:0x00e8, B:64:0x00fe, B:65:0x0103, B:42:0x008d, B:44:0x0093, B:46:0x00a5), top: B:121:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0146 A[Catch: all -> 0x0156, TRY_LEAVE, TryCatch #0 {all -> 0x0156, blocks: (B:79:0x013b, B:81:0x0146), top: B:115:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:83:0x014b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0159  */
    /* JADX WARN: Code duplicated, block: B:90:0x015c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0170  */
    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public final CharSequence e(CharSequence charSequence, int i11, int i12) throws Throwable {
        Throwable th2;
        CharSequence charSequence2;
        int i13;
        int i14;
        x xVar;
        v[] vVarArr;
        int spanStart;
        boolean z5 = true;
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        n0.a("start should be <= than end", i11 <= i12);
        x xVar2 = null;
        if (charSequence == null) {
            return null;
        }
        n0.a("start should be < than charSequence length", i11 <= charSequence.length());
        if (i12 > charSequence.length()) {
            z5 = false;
        }
        n0.a("end should be < than charSequence length", z5);
        if (charSequence.length() != 0 && i11 != i12) {
            ko.t tVar = (ko.t) this.f29590e.f29582a;
            tVar.getClass();
            boolean z11 = charSequence instanceof t;
            if (z11) {
                ((t) charSequence).a();
            }
            try {
                if (!z11) {
                    try {
                        if (!(charSequence instanceof Spannable)) {
                            if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i11 - 1, i12 + 1, v.class) <= i12) {
                                xVar2 = new x();
                                xVar2.f29624b = false;
                                xVar2.f29625c = new SpannableString(charSequence);
                            }
                        }
                        if (xVar2 != null && (vVarArr = (v[]) xVar2.f29625c.getSpans(i11, i12, v.class)) != null && vVarArr.length > 0) {
                            for (v vVar : vVarArr) {
                                spanStart = xVar2.f29625c.getSpanStart(vVar);
                                int spanEnd = xVar2.f29625c.getSpanEnd(vVar);
                                if (spanStart != i12) {
                                    xVar2.removeSpan(vVar);
                                }
                                i11 = Math.min(spanStart, i11);
                                i12 = Math.max(spanEnd, i12);
                            }
                        }
                        i13 = i11;
                        i14 = i12;
                        if (i13 != i14 && i13 < charSequence.length()) {
                            try {
                                charSequence2 = charSequence;
                                try {
                                    xVar = (x) tVar.q(charSequence2, i13, i14, Integer.MAX_VALUE, false, new gf.h(28, xVar2, (p30.c) tVar.f26627c));
                                    if (xVar != null) {
                                        Spannable spannable = xVar.f29625c;
                                        if (z11) {
                                            ((t) charSequence2).b();
                                        }
                                        return spannable;
                                    }
                                    if (z11) {
                                        ((t) charSequence2).b();
                                        return charSequence2;
                                    }
                                    return charSequence2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    th2 = th;
                                    if (z11) {
                                        ((t) charSequence2).b();
                                    }
                                    throw th2;
                                }
                            } catch (Throwable th4) {
                                charSequence2 = charSequence;
                                th2 = th4;
                                if (z11) {
                                    ((t) charSequence2).b();
                                }
                                throw th2;
                            }
                        }
                        charSequence2 = charSequence;
                        if (z11) {
                            ((t) charSequence2).b();
                            return charSequence2;
                        }
                        return charSequence2;
                    } catch (Throwable th5) {
                        th2 = th5;
                        charSequence2 = charSequence;
                        if (z11) {
                            ((t) charSequence2).b();
                        }
                        throw th2;
                    }
                }
                xVar2 = new x((Spannable) charSequence);
                if (xVar2 != null) {
                    while (i < r5) {
                        spanStart = xVar2.f29625c.getSpanStart(vVar);
                        int spanEnd2 = xVar2.f29625c.getSpanEnd(vVar);
                        if (spanStart != i12) {
                            xVar2.removeSpan(vVar);
                        }
                        i11 = Math.min(spanStart, i11);
                        i12 = Math.max(spanEnd2, i12);
                    }
                }
                i13 = i11;
                i14 = i12;
                if (i13 != i14) {
                    charSequence2 = charSequence;
                    xVar = (x) tVar.q(charSequence2, i13, i14, Integer.MAX_VALUE, false, new gf.h(28, xVar2, (p30.c) tVar.f26627c));
                    if (xVar != null) {
                        Spannable spannable2 = xVar.f29625c;
                        if (z11) {
                            ((t) charSequence2).b();
                        }
                        return spannable2;
                    }
                    if (z11) {
                        ((t) charSequence2).b();
                        return charSequence2;
                    }
                    return charSequence2;
                }
                charSequence2 = charSequence;
                if (z11) {
                    ((t) charSequence2).b();
                    return charSequence2;
                }
                return charSequence2;
            } catch (Throwable th6) {
                th = th6;
                charSequence2 = charSequence;
                th2 = th;
                if (z11) {
                    ((t) charSequence2).b();
                }
                throw th2;
            }
        }
        return charSequence;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void f(h hVar) {
        n0.c(hVar, "initCallback cannot be null");
        this.f29586a.writeLock().lock();
        try {
            if (this.f29588c == 1 || this.f29588c == 2) {
                this.f29589d.post(new g0(Arrays.asList(hVar), this.f29588c, (Throwable) null));
            } else {
                this.f29587b.add(hVar);
            }
            this.f29586a.writeLock().unlock();
        } catch (Throwable th2) {
            this.f29586a.writeLock().unlock();
            throw th2;
        }
    }
}
