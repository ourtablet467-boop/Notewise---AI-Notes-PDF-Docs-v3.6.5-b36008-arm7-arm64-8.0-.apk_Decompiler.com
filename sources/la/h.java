package la;

import com.google.firebase.encoders.EncodingException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements me.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27361b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27362c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public me.b f27363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final me.d f27364e;

    public /* synthetic */ h(me.d dVar, int i11) {
        this.f27360a = i11;
        this.f27364e = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 5 */
    @Override // me.f
    public final me.f c(String str) {
        switch (this.f27360a) {
            case 0:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((g) this.f27364e).d(this.f27363d, str, this.f27362c);
                return this;
            case 1:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((na.k) this.f27364e).c(this.f27363d, str, this.f27362c);
                return this;
            case 2:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((oa.x) this.f27364e).d(this.f27363d, str, this.f27362c);
                return this;
            case 3:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((pa.h0) this.f27364e).d(this.f27363d, str, this.f27362c);
                return this;
            default:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((pe.e) this.f27364e).h(this.f27363d, str, this.f27362c);
                return this;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 5 */
    @Override // me.f
    public final me.f d(boolean z5) {
        switch (this.f27360a) {
            case 0:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((g) this.f27364e).h(this.f27363d, z5 ? 1 : 0, this.f27362c);
                return this;
            case 1:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((na.k) this.f27364e).h(this.f27363d, z5 ? 1 : 0, this.f27362c);
                return this;
            case 2:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((oa.x) this.f27364e).h(this.f27363d, z5 ? 1 : 0, this.f27362c);
                return this;
            case 3:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((pa.h0) this.f27364e).h(this.f27363d, z5 ? 1 : 0, this.f27362c);
                return this;
            default:
                if (this.f27361b) {
                    throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f27361b = true;
                ((pe.e) this.f27364e).d(this.f27363d, z5 ? 1 : 0, this.f27362c);
                return this;
        }
    }
}
