package k8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f25930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25931c;

    public d0(int i11, float f10) {
        this.f25930b = f10;
        this.f25931c = i11;
    }

    public final float a(y1 y1Var) {
        float fSqrt;
        if (this.f25931c != 9) {
            return e(y1Var);
        }
        w1 w1Var = (w1) y1Var.f26148e;
        ev.m mVar = w1Var.f26123g;
        if (mVar == null) {
            mVar = w1Var.f26122f;
        }
        float f10 = this.f25930b;
        if (mVar == null) {
            return f10;
        }
        float f11 = mVar.f18561d;
        float f12 = mVar.f18562e;
        if (f11 == f12) {
            fSqrt = f10 * f11;
        } else {
            fSqrt = f10 * ((float) (Math.sqrt((f12 * f12) + (f11 * f11)) / 1.414213562373095d));
        }
        return fSqrt / 100.0f;
    }

    public final float c(y1 y1Var, float f10) {
        return this.f25931c == 9 ? (this.f25930b * f10) / 100.0f : e(y1Var);
    }

    public final float d() {
        float f10;
        float f11;
        int iE = z.d.e(this.f25931c);
        float f12 = this.f25930b;
        if (iE != 0) {
            if (iE != 3) {
                if (iE == 4) {
                    f10 = f12 * 96.0f;
                    f11 = 2.54f;
                } else if (iE == 5) {
                    f10 = f12 * 96.0f;
                    f11 = 25.4f;
                } else if (iE == 6) {
                    f10 = f12 * 96.0f;
                    f11 = 72.0f;
                } else if (iE == 7) {
                    f10 = f12 * 96.0f;
                    f11 = 6.0f;
                }
                return f10 / f11;
            }
            f12 *= 96.0f;
        }
        return f12;
    }

    public final float e(y1 y1Var) {
        float textSize;
        int iE = z.d.e(this.f25931c);
        float f10 = this.f25930b;
        switch (iE) {
            case 1:
                textSize = ((w1) y1Var.f26148e).f26120d.getTextSize();
                break;
            case 2:
                textSize = ((w1) y1Var.f26148e).f26120d.getTextSize() / 2.0f;
                break;
            case 3:
                y1Var.getClass();
                return f10 * 96.0f;
            case 4:
                y1Var.getClass();
                return (f10 * 96.0f) / 2.54f;
            case 5:
                y1Var.getClass();
                return (f10 * 96.0f) / 25.4f;
            case 6:
                y1Var.getClass();
                return (f10 * 96.0f) / 72.0f;
            case 7:
                y1Var.getClass();
                return (f10 * 96.0f) / 6.0f;
            case 8:
                w1 w1Var = (w1) y1Var.f26148e;
                ev.m mVar = w1Var.f26123g;
                if (mVar == null) {
                    mVar = w1Var.f26122f;
                }
                return mVar == null ? f10 : (f10 * mVar.f18561d) / 100.0f;
            default:
        }
        return textSize * f10;
    }

    public final float f(y1 y1Var) {
        if (this.f25931c != 9) {
            return e(y1Var);
        }
        w1 w1Var = (w1) y1Var.f26148e;
        ev.m mVar = w1Var.f26123g;
        if (mVar == null) {
            mVar = w1Var.f26122f;
        }
        float f10 = this.f25930b;
        return mVar == null ? f10 : (f10 * mVar.f18562e) / 100.0f;
    }

    public final boolean g() {
        return this.f25930b < 0.0f;
    }

    public final boolean h() {
        return this.f25930b == 0.0f;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.valueOf(this.f25930b));
        switch (this.f25931c) {
            case 1:
                str = "px";
                break;
            case 2:
                str = "em";
                break;
            case 3:
                str = "ex";
                break;
            case 4:
                str = "in";
                break;
            case 5:
                str = "cm";
                break;
            case 6:
                str = "mm";
                break;
            case 7:
                str = "pt";
                break;
            case 8:
                str = "pc";
                break;
            case 9:
                str = "percent";
                break;
            default:
                str = "null";
                break;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public d0(float f10) {
        this.f25930b = f10;
        this.f25931c = 1;
    }
}
