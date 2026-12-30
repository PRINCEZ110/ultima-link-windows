package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1295e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1296g;

    public d(ConstraintLayout constraintLayout) {
        this.f1291a = constraintLayout;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0172  */
    /* JADX WARN: Code duplicated, block: B:103:0x0175 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x017b  */
    /* JADX WARN: Code duplicated, block: B:109:0x017f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0187  */
    /* JADX WARN: Code duplicated, block: B:114:0x018b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0195  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:134:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:137:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:145:0x0201  */
    /* JADX WARN: Code duplicated, block: B:148:0x0206  */
    /* JADX WARN: Code duplicated, block: B:151:0x020e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0213  */
    /* JADX WARN: Code duplicated, block: B:155:0x0218  */
    /* JADX WARN: Code duplicated, block: B:158:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x0229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x022b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0235 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x0237  */
    /* JADX WARN: Code duplicated, block: B:167:0x023b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0241  */
    /* JADX WARN: Code duplicated, block: B:172:0x0258  */
    /* JADX WARN: Code duplicated, block: B:173:0x025b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0261  */
    /* JADX WARN: Code duplicated, block: B:180:0x0269  */
    /* JADX WARN: Code duplicated, block: B:183:0x0271  */
    /* JADX WARN: Code duplicated, block: B:185:0x0275  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    /* JADX WARN: Code duplicated, block: B:60:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:73:0x0114  */
    /* JADX WARN: Code duplicated, block: B:77:0x0122  */
    /* JADX WARN: Code duplicated, block: B:82:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x014d  */
    /* JADX WARN: Code duplicated, block: B:91:0x015c  */
    /* JADX WARN: Code duplicated, block: B:92:0x015e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x0164  */
    /* JADX WARN: Code duplicated, block: B:98:0x016c A[ADDED_TO_REGION] */
    public final void a(u.d dVar, v.b bVar) {
        int iMakeMeasureSpec;
        boolean z4;
        int iOrdinal;
        int iMakeMeasureSpec2;
        boolean z6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z7;
        boolean z8;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        c cVar;
        int measuredWidth;
        int measuredHeight;
        int baseline;
        int i3;
        int measuredWidth2;
        int i6;
        int i7;
        int measuredHeight2;
        int i8;
        boolean z13;
        boolean z14;
        boolean z15;
        int i9;
        if (dVar == null) {
            return;
        }
        u.c cVar2 = dVar.A;
        u.c cVar3 = dVar.f10414y;
        int[] iArr = dVar.f10397g;
        if (dVar.X == 8 && !dVar.f10413x) {
            bVar.f10609e = 0;
            bVar.f = 0;
            bVar.f10610g = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = bVar.f10605a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = bVar.f10606b;
        int i10 = bVar.f10607c;
        int i11 = bVar.f10608d;
        int i12 = this.f1292b + this.f1293c;
        int i13 = this.f1294d;
        View view = dVar.W;
        int iOrdinal2 = constraintWidget$DimensionBehaviour3.ordinal();
        int i14 = 2;
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                i14 = 2;
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i13, -2);
                iArr[2] = -2;
            } else {
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 3) {
                        i14 = 2;
                        iMakeMeasureSpec = 0;
                        z4 = false;
                    } else {
                        int i15 = this.f;
                        int i16 = cVar3 != null ? cVar3.f10384e : 0;
                        if (cVar2 != null) {
                            i16 += cVar2.f10384e;
                        }
                        iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i15, i13 + i16, -1);
                        iArr[i14] = -1;
                    }
                    iOrdinal = constraintWidget$DimensionBehaviour4.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1296g, i12, -2);
                            iArr[3] = -2;
                        } else {
                            if (iOrdinal != i14) {
                                if (iOrdinal != 3) {
                                    iMakeMeasureSpec2 = 0;
                                    z6 = false;
                                } else {
                                    int i17 = this.f1296g;
                                    if (cVar3 != null) {
                                        i9 = dVar.f10415z.f10384e;
                                    } else {
                                        i9 = 0;
                                    }
                                    if (cVar2 != null) {
                                        i9 += dVar.B.f10384e;
                                    }
                                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i17, i12 + i9, -1);
                                    iArr[3] = -1;
                                }
                                constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
                                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.f1156a;
                                constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1159d;
                                if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour5) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z7 || dVar.N <= 0.0f) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                if (z8 || dVar.N <= 0.0f) {
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                                cVar = (c) view.getLayoutParams();
                                if (bVar.f10613j && z7 && dVar.f10400j == 0 && z8 && dVar.f10401k == 0) {
                                    measuredWidth2 = 0;
                                    measuredHeight2 = 0;
                                    baseline = 0;
                                } else {
                                    if ((view instanceof VirtualLayout) || !(dVar instanceof u.g)) {
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    } else {
                                        ((VirtualLayout) view).m((u.g) dVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                                    }
                                    measuredWidth = view.getMeasuredWidth();
                                    measuredHeight = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                    if (z4) {
                                        iArr[0] = measuredWidth;
                                        iArr[2] = measuredHeight;
                                    } else {
                                        iArr[0] = 0;
                                        iArr[2] = 0;
                                    }
                                    if (z6) {
                                        iArr[1] = measuredHeight;
                                        iArr[3] = measuredWidth;
                                    } else {
                                        iArr[1] = 0;
                                        iArr[3] = 0;
                                    }
                                    i3 = dVar.m;
                                    if (i3 > 0) {
                                        measuredWidth2 = Math.max(i3, measuredWidth);
                                    } else {
                                        measuredWidth2 = measuredWidth;
                                    }
                                    i6 = dVar.f10403n;
                                    if (i6 > 0) {
                                        measuredWidth2 = Math.min(i6, measuredWidth2);
                                    }
                                    i7 = dVar.f10405p;
                                    if (i7 > 0) {
                                        measuredHeight2 = Math.max(i7, measuredHeight);
                                    } else {
                                        measuredHeight2 = measuredHeight;
                                    }
                                    i8 = dVar.f10406q;
                                    if (i8 > 0) {
                                        measuredHeight2 = Math.min(i8, measuredHeight2);
                                    }
                                    if (!z11 && z9) {
                                        measuredWidth2 = (int) ((measuredHeight2 * dVar.N) + 0.5f);
                                    } else if (z12 && z10) {
                                        measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                                    }
                                    if (measuredWidth == measuredWidth2 || measuredHeight != measuredHeight2) {
                                        if (measuredWidth != measuredWidth2) {
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                        }
                                        if (measuredHeight != measuredHeight2) {
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                        }
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        measuredWidth2 = view.getMeasuredWidth();
                                        measuredHeight2 = view.getMeasuredHeight();
                                        baseline = view.getBaseline();
                                    }
                                }
                                if (baseline != -1) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (measuredWidth2 == bVar.f10607c || measuredHeight2 != bVar.f10608d) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                bVar.f10612i = z14;
                                if (cVar.X) {
                                    z13 = true;
                                }
                                if (z13 && baseline != -1 && dVar.R != baseline) {
                                    bVar.f10612i = true;
                                }
                                bVar.f10609e = measuredWidth2;
                                bVar.f = measuredHeight2;
                                bVar.f10611h = z13;
                                bVar.f10610g = baseline;
                            }
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1296g, i12, -2);
                            if (dVar.f10401k == 1) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            iArr[3] = 0;
                            if (bVar.f10613j) {
                                boolean z16 = !(z15 || iArr[2] == 0 || iArr[1] == dVar.j()) || (view instanceof Placeholder);
                                if (z15 || z16) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(dVar.j(), 1073741824);
                                }
                            }
                        }
                        z6 = true;
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.f1156a;
                        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1159d;
                        if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (z7) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (z8) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        cVar = (c) view.getLayoutParams();
                        if (bVar.f10613j) {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z4) {
                                iArr[0] = measuredWidth;
                                iArr[2] = measuredHeight;
                            } else {
                                iArr[0] = 0;
                                iArr[2] = 0;
                            }
                            if (z6) {
                                iArr[1] = measuredHeight;
                                iArr[3] = measuredWidth;
                            } else {
                                iArr[1] = 0;
                                iArr[3] = 0;
                            }
                            i3 = dVar.m;
                            if (i3 > 0) {
                                measuredWidth2 = Math.max(i3, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i6 = dVar.f10403n;
                            if (i6 > 0) {
                                measuredWidth2 = Math.min(i6, measuredWidth2);
                            }
                            i7 = dVar.f10405p;
                            if (i7 > 0) {
                                measuredHeight2 = Math.max(i7, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i8 = dVar.f10406q;
                            if (i8 > 0) {
                                measuredHeight2 = Math.min(i8, measuredHeight2);
                            }
                            if (!z11) {
                                if (z12) {
                                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                                }
                            } else if (z12) {
                                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        } else {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z4) {
                                iArr[0] = measuredWidth;
                                iArr[2] = measuredHeight;
                            } else {
                                iArr[0] = 0;
                                iArr[2] = 0;
                            }
                            if (z6) {
                                iArr[1] = measuredHeight;
                                iArr[3] = measuredWidth;
                            } else {
                                iArr[1] = 0;
                                iArr[3] = 0;
                            }
                            i3 = dVar.m;
                            if (i3 > 0) {
                                measuredWidth2 = Math.max(i3, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i6 = dVar.f10403n;
                            if (i6 > 0) {
                                measuredWidth2 = Math.min(i6, measuredWidth2);
                            }
                            i7 = dVar.f10405p;
                            if (i7 > 0) {
                                measuredHeight2 = Math.max(i7, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i8 = dVar.f10406q;
                            if (i8 > 0) {
                                measuredHeight2 = Math.min(i8, measuredHeight2);
                            }
                            if (!z11) {
                                if (z12) {
                                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                                }
                            } else if (z12) {
                                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        }
                        if (baseline != -1) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (measuredWidth2 == bVar.f10607c) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        bVar.f10612i = z14;
                        if (cVar.X) {
                            z13 = true;
                        }
                        if (z13) {
                            bVar.f10612i = true;
                        }
                        bVar.f10609e = measuredWidth2;
                        bVar.f = measuredHeight2;
                        bVar.f10611h = z13;
                        bVar.f10610g = baseline;
                    }
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                    iArr[3] = i11;
                    z6 = false;
                    constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.f1156a;
                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1159d;
                    if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (z7) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z8) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    cVar = (c) view.getLayoutParams();
                    if (bVar.f10613j) {
                        if (view instanceof VirtualLayout) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z4) {
                            iArr[0] = measuredWidth;
                            iArr[2] = measuredHeight;
                        } else {
                            iArr[0] = 0;
                            iArr[2] = 0;
                        }
                        if (z6) {
                            iArr[1] = measuredHeight;
                            iArr[3] = measuredWidth;
                        } else {
                            iArr[1] = 0;
                            iArr[3] = 0;
                        }
                        i3 = dVar.m;
                        if (i3 > 0) {
                            measuredWidth2 = Math.max(i3, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i6 = dVar.f10403n;
                        if (i6 > 0) {
                            measuredWidth2 = Math.min(i6, measuredWidth2);
                        }
                        i7 = dVar.f10405p;
                        if (i7 > 0) {
                            measuredHeight2 = Math.max(i7, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i8 = dVar.f10406q;
                        if (i8 > 0) {
                            measuredHeight2 = Math.min(i8, measuredHeight2);
                        }
                        if (!z11) {
                            if (z12) {
                                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                            }
                        } else if (z12) {
                            measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    } else {
                        if (view instanceof VirtualLayout) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z4) {
                            iArr[0] = measuredWidth;
                            iArr[2] = measuredHeight;
                        } else {
                            iArr[0] = 0;
                            iArr[2] = 0;
                        }
                        if (z6) {
                            iArr[1] = measuredHeight;
                            iArr[3] = measuredWidth;
                        } else {
                            iArr[1] = 0;
                            iArr[3] = 0;
                        }
                        i3 = dVar.m;
                        if (i3 > 0) {
                            measuredWidth2 = Math.max(i3, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i6 = dVar.f10403n;
                        if (i6 > 0) {
                            measuredWidth2 = Math.min(i6, measuredWidth2);
                        }
                        i7 = dVar.f10405p;
                        if (i7 > 0) {
                            measuredHeight2 = Math.max(i7, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i8 = dVar.f10406q;
                        if (i8 > 0) {
                            measuredHeight2 = Math.min(i8, measuredHeight2);
                        }
                        if (!z11) {
                            if (z12) {
                                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                            }
                        } else if (z12) {
                            measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    }
                    if (baseline != -1) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (measuredWidth2 == bVar.f10607c) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    bVar.f10612i = z14;
                    if (cVar.X) {
                        z13 = true;
                    }
                    if (z13) {
                        bVar.f10612i = true;
                    }
                    bVar.f10609e = measuredWidth2;
                    bVar.f = measuredHeight2;
                    bVar.f10611h = z13;
                    bVar.f10610g = baseline;
                }
                i14 = 2;
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i13, -2);
                boolean z17 = dVar.f10400j == 1;
                iArr[2] = 0;
                if (bVar.f10613j) {
                    boolean z18 = !(!z17 || iArr[3] == 0 || iArr[0] == dVar.m()) || (view instanceof Placeholder);
                    if (!z17 || z18) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(dVar.m(), 1073741824);
                    }
                }
            }
            z4 = true;
            iOrdinal = constraintWidget$DimensionBehaviour4.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1296g, i12, -2);
                    iArr[3] = -2;
                } else {
                    if (iOrdinal != i14) {
                        if (iOrdinal != 3) {
                            iMakeMeasureSpec2 = 0;
                            z6 = false;
                        } else {
                            int i18 = this.f1296g;
                            if (cVar3 != null) {
                                i9 = dVar.f10415z.f10384e;
                            } else {
                                i9 = 0;
                            }
                            if (cVar2 != null) {
                                i9 += dVar.B.f10384e;
                            }
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i18, i12 + i9, -1);
                            iArr[3] = -1;
                        }
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.f1156a;
                        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1159d;
                        if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (z7) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (z8) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        cVar = (c) view.getLayoutParams();
                        if (bVar.f10613j) {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z4) {
                                iArr[0] = measuredWidth;
                                iArr[2] = measuredHeight;
                            } else {
                                iArr[0] = 0;
                                iArr[2] = 0;
                            }
                            if (z6) {
                                iArr[1] = measuredHeight;
                                iArr[3] = measuredWidth;
                            } else {
                                iArr[1] = 0;
                                iArr[3] = 0;
                            }
                            i3 = dVar.m;
                            if (i3 > 0) {
                                measuredWidth2 = Math.max(i3, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i6 = dVar.f10403n;
                            if (i6 > 0) {
                                measuredWidth2 = Math.min(i6, measuredWidth2);
                            }
                            i7 = dVar.f10405p;
                            if (i7 > 0) {
                                measuredHeight2 = Math.max(i7, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i8 = dVar.f10406q;
                            if (i8 > 0) {
                                measuredHeight2 = Math.min(i8, measuredHeight2);
                            }
                            if (!z11) {
                                if (z12) {
                                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                                }
                            } else if (z12) {
                                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        } else {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z4) {
                                iArr[0] = measuredWidth;
                                iArr[2] = measuredHeight;
                            } else {
                                iArr[0] = 0;
                                iArr[2] = 0;
                            }
                            if (z6) {
                                iArr[1] = measuredHeight;
                                iArr[3] = measuredWidth;
                            } else {
                                iArr[1] = 0;
                                iArr[3] = 0;
                            }
                            i3 = dVar.m;
                            if (i3 > 0) {
                                measuredWidth2 = Math.max(i3, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i6 = dVar.f10403n;
                            if (i6 > 0) {
                                measuredWidth2 = Math.min(i6, measuredWidth2);
                            }
                            i7 = dVar.f10405p;
                            if (i7 > 0) {
                                measuredHeight2 = Math.max(i7, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i8 = dVar.f10406q;
                            if (i8 > 0) {
                                measuredHeight2 = Math.min(i8, measuredHeight2);
                            }
                            if (!z11) {
                                if (z12) {
                                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                                }
                            } else if (z12) {
                                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        }
                        if (baseline != -1) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (measuredWidth2 == bVar.f10607c) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        bVar.f10612i = z14;
                        if (cVar.X) {
                            z13 = true;
                        }
                        if (z13) {
                            bVar.f10612i = true;
                        }
                        bVar.f10609e = measuredWidth2;
                        bVar.f = measuredHeight2;
                        bVar.f10611h = z13;
                        bVar.f10610g = baseline;
                    }
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1296g, i12, -2);
                    if (dVar.f10401k == 1) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    iArr[3] = 0;
                    if (bVar.f10613j) {
                        if (z15) {
                        }
                        if (z15) {
                        }
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(dVar.j(), 1073741824);
                    }
                }
                z6 = true;
                constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.f1156a;
                constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1159d;
                if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (z7) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (z8) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                cVar = (c) view.getLayoutParams();
                if (bVar.f10613j) {
                    if (view instanceof VirtualLayout) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z4) {
                        iArr[0] = measuredWidth;
                        iArr[2] = measuredHeight;
                    } else {
                        iArr[0] = 0;
                        iArr[2] = 0;
                    }
                    if (z6) {
                        iArr[1] = measuredHeight;
                        iArr[3] = measuredWidth;
                    } else {
                        iArr[1] = 0;
                        iArr[3] = 0;
                    }
                    i3 = dVar.m;
                    if (i3 > 0) {
                        measuredWidth2 = Math.max(i3, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i6 = dVar.f10403n;
                    if (i6 > 0) {
                        measuredWidth2 = Math.min(i6, measuredWidth2);
                    }
                    i7 = dVar.f10405p;
                    if (i7 > 0) {
                        measuredHeight2 = Math.max(i7, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i8 = dVar.f10406q;
                    if (i8 > 0) {
                        measuredHeight2 = Math.min(i8, measuredHeight2);
                    }
                    if (!z11) {
                        if (z12) {
                            measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                        }
                    } else if (z12) {
                        measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                } else {
                    if (view instanceof VirtualLayout) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z4) {
                        iArr[0] = measuredWidth;
                        iArr[2] = measuredHeight;
                    } else {
                        iArr[0] = 0;
                        iArr[2] = 0;
                    }
                    if (z6) {
                        iArr[1] = measuredHeight;
                        iArr[3] = measuredWidth;
                    } else {
                        iArr[1] = 0;
                        iArr[3] = 0;
                    }
                    i3 = dVar.m;
                    if (i3 > 0) {
                        measuredWidth2 = Math.max(i3, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i6 = dVar.f10403n;
                    if (i6 > 0) {
                        measuredWidth2 = Math.min(i6, measuredWidth2);
                    }
                    i7 = dVar.f10405p;
                    if (i7 > 0) {
                        measuredHeight2 = Math.max(i7, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i8 = dVar.f10406q;
                    if (i8 > 0) {
                        measuredHeight2 = Math.min(i8, measuredHeight2);
                    }
                    if (!z11) {
                        if (z12) {
                            measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                        }
                    } else if (z12) {
                        measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                }
                if (baseline != -1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (measuredWidth2 == bVar.f10607c) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                bVar.f10612i = z14;
                if (cVar.X) {
                    z13 = true;
                }
                if (z13) {
                    bVar.f10612i = true;
                }
                bVar.f10609e = measuredWidth2;
                bVar.f = measuredHeight2;
                bVar.f10611h = z13;
                bVar.f10610g = baseline;
            }
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            iArr[3] = i11;
            z6 = false;
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                z8 = true;
            } else {
                z8 = false;
            }
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.f1156a;
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1159d;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (z7) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z8) {
                z12 = false;
            } else {
                z12 = false;
            }
            cVar = (c) view.getLayoutParams();
            if (bVar.f10613j) {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z4) {
                    iArr[0] = measuredWidth;
                    iArr[2] = measuredHeight;
                } else {
                    iArr[0] = 0;
                    iArr[2] = 0;
                }
                if (z6) {
                    iArr[1] = measuredHeight;
                    iArr[3] = measuredWidth;
                } else {
                    iArr[1] = 0;
                    iArr[3] = 0;
                }
                i3 = dVar.m;
                if (i3 > 0) {
                    measuredWidth2 = Math.max(i3, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i6 = dVar.f10403n;
                if (i6 > 0) {
                    measuredWidth2 = Math.min(i6, measuredWidth2);
                }
                i7 = dVar.f10405p;
                if (i7 > 0) {
                    measuredHeight2 = Math.max(i7, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i8 = dVar.f10406q;
                if (i8 > 0) {
                    measuredHeight2 = Math.min(i8, measuredHeight2);
                }
                if (!z11) {
                    if (z12) {
                        measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                    }
                } else if (z12) {
                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            } else {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z4) {
                    iArr[0] = measuredWidth;
                    iArr[2] = measuredHeight;
                } else {
                    iArr[0] = 0;
                    iArr[2] = 0;
                }
                if (z6) {
                    iArr[1] = measuredHeight;
                    iArr[3] = measuredWidth;
                } else {
                    iArr[1] = 0;
                    iArr[3] = 0;
                }
                i3 = dVar.m;
                if (i3 > 0) {
                    measuredWidth2 = Math.max(i3, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i6 = dVar.f10403n;
                if (i6 > 0) {
                    measuredWidth2 = Math.min(i6, measuredWidth2);
                }
                i7 = dVar.f10405p;
                if (i7 > 0) {
                    measuredHeight2 = Math.max(i7, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i8 = dVar.f10406q;
                if (i8 > 0) {
                    measuredHeight2 = Math.min(i8, measuredHeight2);
                }
                if (!z11) {
                    if (z12) {
                        measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                    }
                } else if (z12) {
                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            }
            if (baseline != -1) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (measuredWidth2 == bVar.f10607c) {
                z14 = true;
            } else {
                z14 = true;
            }
            bVar.f10612i = z14;
            if (cVar.X) {
                z13 = true;
            }
            if (z13) {
                bVar.f10612i = true;
            }
            bVar.f10609e = measuredWidth2;
            bVar.f = measuredHeight2;
            bVar.f10611h = z13;
            bVar.f10610g = baseline;
        }
        i14 = 2;
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        iArr[2] = i10;
        iMakeMeasureSpec = iMakeMeasureSpec3;
        z4 = false;
        iOrdinal = constraintWidget$DimensionBehaviour4.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1296g, i12, -2);
                iArr[3] = -2;
            } else {
                if (iOrdinal != i14) {
                    if (iOrdinal != 3) {
                        iMakeMeasureSpec2 = 0;
                        z6 = false;
                    } else {
                        int i19 = this.f1296g;
                        if (cVar3 != null) {
                            i9 = dVar.f10415z.f10384e;
                        } else {
                            i9 = 0;
                        }
                        if (cVar2 != null) {
                            i9 += dVar.B.f10384e;
                        }
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i19, i12 + i9, -1);
                        iArr[3] = -1;
                    }
                    constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = ConstraintWidget$DimensionBehaviour.f1156a;
                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1159d;
                    if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (z7) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z8) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    cVar = (c) view.getLayoutParams();
                    if (bVar.f10613j) {
                        if (view instanceof VirtualLayout) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z4) {
                            iArr[0] = measuredWidth;
                            iArr[2] = measuredHeight;
                        } else {
                            iArr[0] = 0;
                            iArr[2] = 0;
                        }
                        if (z6) {
                            iArr[1] = measuredHeight;
                            iArr[3] = measuredWidth;
                        } else {
                            iArr[1] = 0;
                            iArr[3] = 0;
                        }
                        i3 = dVar.m;
                        if (i3 > 0) {
                            measuredWidth2 = Math.max(i3, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i6 = dVar.f10403n;
                        if (i6 > 0) {
                            measuredWidth2 = Math.min(i6, measuredWidth2);
                        }
                        i7 = dVar.f10405p;
                        if (i7 > 0) {
                            measuredHeight2 = Math.max(i7, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i8 = dVar.f10406q;
                        if (i8 > 0) {
                            measuredHeight2 = Math.min(i8, measuredHeight2);
                        }
                        if (!z11) {
                            if (z12) {
                                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                            }
                        } else if (z12) {
                            measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    } else {
                        if (view instanceof VirtualLayout) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z4) {
                            iArr[0] = measuredWidth;
                            iArr[2] = measuredHeight;
                        } else {
                            iArr[0] = 0;
                            iArr[2] = 0;
                        }
                        if (z6) {
                            iArr[1] = measuredHeight;
                            iArr[3] = measuredWidth;
                        } else {
                            iArr[1] = 0;
                            iArr[3] = 0;
                        }
                        i3 = dVar.m;
                        if (i3 > 0) {
                            measuredWidth2 = Math.max(i3, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i6 = dVar.f10403n;
                        if (i6 > 0) {
                            measuredWidth2 = Math.min(i6, measuredWidth2);
                        }
                        i7 = dVar.f10405p;
                        if (i7 > 0) {
                            measuredHeight2 = Math.max(i7, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i8 = dVar.f10406q;
                        if (i8 > 0) {
                            measuredHeight2 = Math.min(i8, measuredHeight2);
                        }
                        if (!z11) {
                            if (z12) {
                                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                            }
                        } else if (z12) {
                            measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    }
                    if (baseline != -1) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (measuredWidth2 == bVar.f10607c) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    bVar.f10612i = z14;
                    if (cVar.X) {
                        z13 = true;
                    }
                    if (z13) {
                        bVar.f10612i = true;
                    }
                    bVar.f10609e = measuredWidth2;
                    bVar.f = measuredHeight2;
                    bVar.f10611h = z13;
                    bVar.f10610g = baseline;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1296g, i12, -2);
                if (dVar.f10401k == 1) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                iArr[3] = 0;
                if (bVar.f10613j) {
                    if (z15) {
                    }
                    if (z15) {
                    }
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(dVar.j(), 1073741824);
                }
            }
            z6 = true;
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                z8 = true;
            } else {
                z8 = false;
            }
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = ConstraintWidget$DimensionBehaviour.f1156a;
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1159d;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (z7) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z8) {
                z12 = false;
            } else {
                z12 = false;
            }
            cVar = (c) view.getLayoutParams();
            if (bVar.f10613j) {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z4) {
                    iArr[0] = measuredWidth;
                    iArr[2] = measuredHeight;
                } else {
                    iArr[0] = 0;
                    iArr[2] = 0;
                }
                if (z6) {
                    iArr[1] = measuredHeight;
                    iArr[3] = measuredWidth;
                } else {
                    iArr[1] = 0;
                    iArr[3] = 0;
                }
                i3 = dVar.m;
                if (i3 > 0) {
                    measuredWidth2 = Math.max(i3, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i6 = dVar.f10403n;
                if (i6 > 0) {
                    measuredWidth2 = Math.min(i6, measuredWidth2);
                }
                i7 = dVar.f10405p;
                if (i7 > 0) {
                    measuredHeight2 = Math.max(i7, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i8 = dVar.f10406q;
                if (i8 > 0) {
                    measuredHeight2 = Math.min(i8, measuredHeight2);
                }
                if (!z11) {
                    if (z12) {
                        measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                    }
                } else if (z12) {
                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            } else {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z4) {
                    iArr[0] = measuredWidth;
                    iArr[2] = measuredHeight;
                } else {
                    iArr[0] = 0;
                    iArr[2] = 0;
                }
                if (z6) {
                    iArr[1] = measuredHeight;
                    iArr[3] = measuredWidth;
                } else {
                    iArr[1] = 0;
                    iArr[3] = 0;
                }
                i3 = dVar.m;
                if (i3 > 0) {
                    measuredWidth2 = Math.max(i3, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i6 = dVar.f10403n;
                if (i6 > 0) {
                    measuredWidth2 = Math.min(i6, measuredWidth2);
                }
                i7 = dVar.f10405p;
                if (i7 > 0) {
                    measuredHeight2 = Math.max(i7, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i8 = dVar.f10406q;
                if (i8 > 0) {
                    measuredHeight2 = Math.min(i8, measuredHeight2);
                }
                if (!z11) {
                    if (z12) {
                        measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                    }
                } else if (z12) {
                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            }
            if (baseline != -1) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (measuredWidth2 == bVar.f10607c) {
                z14 = true;
            } else {
                z14 = true;
            }
            bVar.f10612i = z14;
            if (cVar.X) {
                z13 = true;
            }
            if (z13) {
                bVar.f10612i = true;
            }
            bVar.f10609e = measuredWidth2;
            bVar.f = measuredHeight2;
            bVar.f10611h = z13;
            bVar.f10610g = baseline;
        }
        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        iArr[3] = i11;
        z6 = false;
        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
            z8 = true;
        } else {
            z8 = false;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = ConstraintWidget$DimensionBehaviour.f1156a;
        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1159d;
        if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
            z9 = true;
        } else {
            z9 = true;
        }
        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
            z10 = true;
        } else {
            z10 = true;
        }
        if (z7) {
            z11 = false;
        } else {
            z11 = false;
        }
        if (z8) {
            z12 = false;
        } else {
            z12 = false;
        }
        cVar = (c) view.getLayoutParams();
        if (bVar.f10613j) {
            if (view instanceof VirtualLayout) {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            if (z4) {
                iArr[0] = measuredWidth;
                iArr[2] = measuredHeight;
            } else {
                iArr[0] = 0;
                iArr[2] = 0;
            }
            if (z6) {
                iArr[1] = measuredHeight;
                iArr[3] = measuredWidth;
            } else {
                iArr[1] = 0;
                iArr[3] = 0;
            }
            i3 = dVar.m;
            if (i3 > 0) {
                measuredWidth2 = Math.max(i3, measuredWidth);
            } else {
                measuredWidth2 = measuredWidth;
            }
            i6 = dVar.f10403n;
            if (i6 > 0) {
                measuredWidth2 = Math.min(i6, measuredWidth2);
            }
            i7 = dVar.f10405p;
            if (i7 > 0) {
                measuredHeight2 = Math.max(i7, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i8 = dVar.f10406q;
            if (i8 > 0) {
                measuredHeight2 = Math.min(i8, measuredHeight2);
            }
            if (!z11) {
                if (z12) {
                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                }
            } else if (z12) {
                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
            }
            if (measuredWidth == measuredWidth2) {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            } else {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            }
        } else {
            if (view instanceof VirtualLayout) {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            if (z4) {
                iArr[0] = measuredWidth;
                iArr[2] = measuredHeight;
            } else {
                iArr[0] = 0;
                iArr[2] = 0;
            }
            if (z6) {
                iArr[1] = measuredHeight;
                iArr[3] = measuredWidth;
            } else {
                iArr[1] = 0;
                iArr[3] = 0;
            }
            i3 = dVar.m;
            if (i3 > 0) {
                measuredWidth2 = Math.max(i3, measuredWidth);
            } else {
                measuredWidth2 = measuredWidth;
            }
            i6 = dVar.f10403n;
            if (i6 > 0) {
                measuredWidth2 = Math.min(i6, measuredWidth2);
            }
            i7 = dVar.f10405p;
            if (i7 > 0) {
                measuredHeight2 = Math.max(i7, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i8 = dVar.f10406q;
            if (i8 > 0) {
                measuredHeight2 = Math.min(i8, measuredHeight2);
            }
            if (!z11) {
                if (z12) {
                    measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
                }
            } else if (z12) {
                measuredHeight2 = (int) ((measuredWidth2 / dVar.N) + 0.5f);
            }
            if (measuredWidth == measuredWidth2) {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            } else {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            }
        }
        if (baseline != -1) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (measuredWidth2 == bVar.f10607c) {
            z14 = true;
        } else {
            z14 = true;
        }
        bVar.f10612i = z14;
        if (cVar.X) {
            z13 = true;
        }
        if (z13) {
            bVar.f10612i = true;
        }
        bVar.f10609e = measuredWidth2;
        bVar.f = measuredHeight2;
        bVar.f10611h = z13;
        bVar.f10610g = baseline;
    }
}
