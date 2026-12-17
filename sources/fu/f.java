package fu;

import android.graphics.PointF;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f19470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Float f19471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f19472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f19473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f19474e;

    public f(f1 f1Var, Float f10, Float f11, PointF pointF, PointF pointF2) {
        this.f19470a = f1Var;
        this.f19471b = f10;
        this.f19472c = f11;
        this.f19473d = pointF;
        this.f19474e = pointF2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    public final boolean equals(Object obj) {
        Float f10;
        PointF pointF;
        PointF pointF2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            PointF pointF3 = fVar.f19474e;
            PointF pointF4 = fVar.f19473d;
            Float f11 = fVar.f19472c;
            Float f12 = fVar.f19471b;
            if (this.f19470a.equals(fVar.f19470a)) {
                Float f13 = this.f19471b;
                if (f13 == null) {
                    if (f12 == null) {
                        f10 = this.f19472c;
                        if (f10 == null) {
                            if (f11 == null) {
                                pointF = this.f19473d;
                                if (pointF == null) {
                                    if (pointF4 == null) {
                                        pointF2 = this.f19474e;
                                        if (pointF2 == null) {
                                            if (pointF3 == null) {
                                                return true;
                                            }
                                        } else if (pointF2.equals(pointF3)) {
                                            return true;
                                        }
                                    }
                                } else if (pointF.equals(pointF4)) {
                                    pointF2 = this.f19474e;
                                    if (pointF2 == null) {
                                        if (pointF3 == null) {
                                            return true;
                                        }
                                    } else if (pointF2.equals(pointF3)) {
                                        return true;
                                    }
                                }
                            }
                        } else if (f10.equals(f11)) {
                            pointF = this.f19473d;
                            if (pointF == null) {
                                if (pointF4 == null) {
                                    pointF2 = this.f19474e;
                                    if (pointF2 == null) {
                                        if (pointF3 == null) {
                                            return true;
                                        }
                                    } else if (pointF2.equals(pointF3)) {
                                        return true;
                                    }
                                }
                            } else if (pointF.equals(pointF4)) {
                                pointF2 = this.f19474e;
                                if (pointF2 == null) {
                                    if (pointF3 == null) {
                                        return true;
                                    }
                                } else if (pointF2.equals(pointF3)) {
                                    return true;
                                }
                            }
                        }
                    }
                } else if (f13.equals(f12)) {
                    f10 = this.f19472c;
                    if (f10 == null) {
                        if (f11 == null) {
                            pointF = this.f19473d;
                            if (pointF == null) {
                                if (pointF4 == null) {
                                    pointF2 = this.f19474e;
                                    if (pointF2 == null) {
                                        if (pointF3 == null) {
                                            return true;
                                        }
                                    } else if (pointF2.equals(pointF3)) {
                                        return true;
                                    }
                                }
                            } else if (pointF.equals(pointF4)) {
                                pointF2 = this.f19474e;
                                if (pointF2 == null) {
                                    if (pointF3 == null) {
                                        return true;
                                    }
                                } else if (pointF2.equals(pointF3)) {
                                    return true;
                                }
                            }
                        }
                    } else if (f10.equals(f11)) {
                        pointF = this.f19473d;
                        if (pointF == null) {
                            if (pointF4 == null) {
                                pointF2 = this.f19474e;
                                if (pointF2 == null) {
                                    if (pointF3 == null) {
                                        return true;
                                    }
                                } else if (pointF2.equals(pointF3)) {
                                    return true;
                                }
                            }
                        } else if (pointF.equals(pointF4)) {
                            pointF2 = this.f19474e;
                            if (pointF2 == null) {
                                if (pointF3 == null) {
                                    return true;
                                }
                            } else if (pointF2.equals(pointF3)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f19470a.hashCode() ^ 1000003) * 1000003;
        int iHashCode2 = 0;
        Float f10 = this.f19471b;
        int iHashCode3 = (iHashCode ^ (f10 == null ? 0 : f10.hashCode())) * 1000003;
        Float f11 = this.f19472c;
        int iHashCode4 = (iHashCode3 ^ (f11 == null ? 0 : f11.hashCode())) * 1000003;
        PointF pointF = this.f19473d;
        int iHashCode5 = (iHashCode4 ^ (pointF == null ? 0 : pointF.hashCode())) * 1000003;
        PointF pointF2 = this.f19474e;
        if (pointF2 != null) {
            iHashCode2 = pointF2.hashCode();
        }
        return iHashCode5 ^ iHashCode2;
    }

    public final String toString() {
        return "SketchSnapReasonForTranslating{snappables=" + this.f19470a + ", moveDirectionX=" + this.f19471b + ", moveDirectionY=" + this.f19472c + ", forwardMoveBound=" + this.f19473d + ", backwardMoveBound=" + this.f19474e + "}";
    }
}
