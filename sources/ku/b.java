package ku;

import android.graphics.RectF;
import uc.c1;
import uc.e5;
import uc.f1;
import uc.w3;
import ym.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f26735i = new b(r.TEXT_SELECTION_SOURCE_UNKNOWN, "", -1, -1, iu.a.f24121d, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f26736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final iu.a f26738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f26741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1 f26742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f26743h;

    /* JADX WARN: Code duplicated, block: B:51:0x0201  */
    public b(r rVar, String str, int i11, int i12, iu.a aVar, String str2) {
        f1 f1VarG;
        this.f26736a = rVar;
        this.f26737b = str;
        this.f26743h = str2;
        this.f26738c = aVar;
        if (i11 < i12 && i11 >= 0) {
            f1 f1Var = aVar.f24122a;
            if (i11 < f1Var.size() && i12 <= f1Var.size()) {
                this.f26739d = i11;
                this.f26740e = i12;
                c1 c1VarK = f1.k();
                RectF rectF = new RectF();
                for (int i13 = i11; i13 < i12; i13++) {
                    nt.a aVar2 = (nt.a) f1Var.get(i13);
                    c1VarK.d(aVar2);
                    RectF rectF2 = aVar2.f30998b;
                    if (i13 == i11) {
                        rectF.set(rectF2);
                    } else {
                        rectF.union(rectF2);
                    }
                }
                f1 f1VarG2 = c1VarK.g();
                if (f1VarG2.isEmpty()) {
                    this.f26741f = new RectF();
                    this.f26742g = w3.f41348e;
                    return;
                }
                c1 c1VarK2 = f1.k();
                e5 it = f1VarG2.iterator();
                while (it.hasNext()) {
                    c1VarK2.d(((nt.a) it.next()).f30998b);
                }
                f1 f1VarG3 = c1VarK2.g();
                if (f1VarG3.isEmpty()) {
                    int i14 = f1.f41183c;
                    f1VarG = w3.f41348e;
                } else {
                    c1 c1VarK3 = f1.k();
                    e5 it2 = f1VarG3.iterator();
                    loop2: while (true) {
                        while (true) {
                            if (!it2.hasNext()) {
                                break loop2;
                            }
                            RectF rectF3 = (RectF) it2.next();
                            RectF rectF4 = new RectF(Math.min(rectF3.left, rectF3.right), Math.min(rectF3.top, rectF3.bottom), Math.max(rectF3.left, rectF3.right), Math.max(rectF3.top, rectF3.bottom));
                            if (!rectF4.isEmpty()) {
                                c1VarK3.d(rectF4);
                            }
                        }
                    }
                    f1 f1VarG4 = c1VarK3.g();
                    if (f1VarG4.isEmpty()) {
                        f1VarG = w3.f41348e;
                    } else {
                        RectF rectF5 = new RectF((RectF) f1VarG4.get(0));
                        c1 c1VarK4 = f1.k();
                        for (int i15 = 1; i15 < f1VarG4.size(); i15++) {
                            RectF rectF6 = (RectF) f1VarG4.get(i15);
                            float fMin = Math.min(rectF5.height(), rectF6.height());
                            if (Math.min(rectF5.bottom, rectF6.bottom) - Math.max(rectF5.top, rectF6.top) < 0.35f * fMin && Math.abs(rectF5.centerY() - rectF6.centerY()) > fMin * 0.6f) {
                                c1VarK4.d(new RectF(rectF5));
                                rectF5 = new RectF(rectF6);
                            } else if (Math.max(0.0f, Math.max(rectF6.left - rectF5.right, rectF5.left - rectF6.right)) <= Math.min(Math.max(Math.min(rectF5.height(), rectF6.height()) * 0.75f, Math.max(rectF5.width(), rectF6.width()) * 1.5f), 24.0f)) {
                                rectF5.union(rectF6);
                            } else {
                                c1VarK4.d(new RectF(rectF5));
                                rectF5 = new RectF(rectF6);
                            }
                        }
                        c1VarK4.d(new RectF(rectF5));
                        f1VarG = c1VarK4.g();
                    }
                }
                if (f1VarG.isEmpty()) {
                    this.f26741f = new RectF();
                    this.f26742g = w3.f41348e;
                    return;
                } else {
                    this.f26741f = rectF;
                    this.f26742g = f1VarG;
                    return;
                }
            }
        }
        this.f26739d = -1;
        this.f26740e = -1;
        this.f26741f = new RectF();
        int i16 = f1.f41183c;
        this.f26742g = w3.f41348e;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = this.f26739d; i11 < this.f26740e; i11++) {
            sb2.append(((nt.a) this.f26738c.f24122a.get(i11)).f30999c);
        }
        return sb2.toString();
    }

    public final boolean b() {
        String str = this.f26737b;
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                int i11 = this.f26740e;
                int i12 = this.f26739d;
                if (i12 >= i11 || i12 < 0) {
                    break;
                }
                iu.a aVar = this.f26738c;
                if (i12 < aVar.f24122a.size() && i11 <= aVar.f24122a.size() && !this.f26741f.isEmpty()) {
                    return false;
                }
                return true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return true;
    }
}
