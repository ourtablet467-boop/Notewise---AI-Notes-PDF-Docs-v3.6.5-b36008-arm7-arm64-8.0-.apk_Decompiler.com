package g5;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19932e;

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    public final boolean a() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21 = this.f19928a;
        int i22 = 2;
        if ((i21 & 7) != 0) {
            int i23 = this.f19931d;
            int i24 = this.f19929b;
            if (i23 > i24) {
                i19 = 1;
            } else {
                i19 = i23 == i24 ? 2 : 4;
            }
            if ((i19 & i21) != 0) {
                if ((i21 & 112) == 0) {
                    i16 = this.f19931d;
                    i17 = this.f19930c;
                    if (i16 > i17) {
                        i18 = 1;
                    } else if (i16 == i17) {
                        i18 = 2;
                    } else {
                        i18 = 4;
                    }
                    if (((i18 << 4) & i21) == 0) {
                        if ((i21 & 1792) == 0) {
                            if ((i21 & 28672) != 0) {
                                i11 = this.f19932e;
                                i12 = this.f19930c;
                                if (i11 > i12) {
                                    i22 = 1;
                                } else if (i11 == i12) {
                                    i22 = 4;
                                }
                                if ((i21 & (i22 << 12)) == 0) {
                                }
                            }
                            return true;
                        }
                        i13 = this.f19932e;
                        i14 = this.f19929b;
                        if (i13 > i14) {
                            i15 = 1;
                        } else if (i13 == i14) {
                            i15 = 2;
                        } else {
                            i15 = 4;
                        }
                        if (((i15 << 8) & i21) == 0) {
                            if ((i21 & 28672) != 0) {
                                i11 = this.f19932e;
                                i12 = this.f19930c;
                                if (i11 > i12) {
                                    i22 = 1;
                                } else if (i11 == i12) {
                                    i22 = 4;
                                }
                                if ((i21 & (i22 << 12)) == 0) {
                                }
                            }
                            return true;
                        }
                    }
                } else {
                    if ((i21 & 1792) == 0) {
                        if ((i21 & 28672) != 0) {
                            i11 = this.f19932e;
                            i12 = this.f19930c;
                            if (i11 > i12) {
                                i22 = 1;
                            } else if (i11 == i12) {
                                i22 = 4;
                            }
                            if ((i21 & (i22 << 12)) == 0) {
                            }
                        }
                        return true;
                    }
                    i13 = this.f19932e;
                    i14 = this.f19929b;
                    if (i13 > i14) {
                        i15 = 1;
                    } else if (i13 == i14) {
                        i15 = 2;
                    } else {
                        i15 = 4;
                    }
                    if (((i15 << 8) & i21) == 0) {
                        if ((i21 & 28672) != 0) {
                            i11 = this.f19932e;
                            i12 = this.f19930c;
                            if (i11 > i12) {
                                i22 = 1;
                            } else if (i11 == i12) {
                                i22 = 4;
                            }
                            if ((i21 & (i22 << 12)) == 0) {
                            }
                        }
                        return true;
                    }
                }
            }
        } else if ((i21 & 112) == 0) {
            i16 = this.f19931d;
            i17 = this.f19930c;
            if (i16 > i17) {
                i18 = 1;
            } else if (i16 == i17) {
                i18 = 2;
            } else {
                i18 = 4;
            }
            if (((i18 << 4) & i21) == 0) {
                if ((i21 & 1792) == 0) {
                    if ((i21 & 28672) != 0) {
                        i11 = this.f19932e;
                        i12 = this.f19930c;
                        if (i11 > i12) {
                            i22 = 1;
                        } else if (i11 == i12) {
                            i22 = 4;
                        }
                        if ((i21 & (i22 << 12)) == 0) {
                        }
                    }
                    return true;
                }
                i13 = this.f19932e;
                i14 = this.f19929b;
                if (i13 > i14) {
                    i15 = 1;
                } else if (i13 == i14) {
                    i15 = 2;
                } else {
                    i15 = 4;
                }
                if (((i15 << 8) & i21) == 0) {
                    if ((i21 & 28672) != 0) {
                        i11 = this.f19932e;
                        i12 = this.f19930c;
                        if (i11 > i12) {
                            i22 = 1;
                        } else if (i11 == i12) {
                            i22 = 4;
                        }
                        if ((i21 & (i22 << 12)) == 0) {
                        }
                    }
                    return true;
                }
            }
        } else {
            if ((i21 & 1792) == 0) {
                if ((i21 & 28672) != 0) {
                    i11 = this.f19932e;
                    i12 = this.f19930c;
                    if (i11 > i12) {
                        i22 = 1;
                    } else if (i11 == i12) {
                        i22 = 4;
                    }
                    if ((i21 & (i22 << 12)) == 0) {
                    }
                }
                return true;
            }
            i13 = this.f19932e;
            i14 = this.f19929b;
            if (i13 > i14) {
                i15 = 1;
            } else if (i13 == i14) {
                i15 = 2;
            } else {
                i15 = 4;
            }
            if (((i15 << 8) & i21) == 0) {
                if ((i21 & 28672) != 0) {
                    i11 = this.f19932e;
                    i12 = this.f19930c;
                    if (i11 > i12) {
                        i22 = 1;
                    } else if (i11 == i12) {
                        i22 = 4;
                    }
                    if ((i21 & (i22 << 12)) == 0) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
