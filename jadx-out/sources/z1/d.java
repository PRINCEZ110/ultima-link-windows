package z1;

import a0.u;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.j;
import com.airbnb.lottie.w;
import com.airbnb.lottie.x;
import com.airbnb.lottie.z;
import java.io.IOException;
import u1.r;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {
    public final /* synthetic */ int C;
    public final s1.a D;
    public r E;
    public final Parcelable F;
    public final Object G;
    public final Object H;
    public Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(w wVar, e eVar, int i3) {
        super(wVar, eVar);
        this.C = i3;
        switch (i3) {
            case 1:
                super(wVar, eVar);
                this.F = new RectF();
                s1.a aVar = new s1.a();
                this.D = aVar;
                this.G = new float[8];
                this.H = new Path();
                this.I = eVar;
                aVar.setAlpha(0);
                aVar.setStyle(Paint.Style.FILL);
                aVar.setColor(eVar.f11118l);
                break;
            default:
                this.D = new s1.a(3, 0);
                this.F = new Rect();
                this.G = new Rect();
                String str = eVar.f11113g;
                j jVar = wVar.f3086a;
                this.H = jVar == null ? null : (x) jVar.f2988d.get(str);
                break;
        }
    }

    @Override // z1.b, t1.f
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        switch (this.C) {
            case 0:
                super.a(rectF, matrix, z4);
                x xVar = (x) this.H;
                if (xVar != null) {
                    float fC = d2.g.c();
                    rectF.set(0.0f, 0.0f, xVar.f3110a * fC, xVar.f3111b * fC);
                    this.f11095n.mapRect(rectF);
                }
                break;
            default:
                super.a(rectF, matrix, z4);
                RectF rectF2 = (RectF) this.F;
                e eVar = (e) this.I;
                rectF2.set(0.0f, 0.0f, eVar.f11116j, eVar.f11117k);
                this.f11095n.mapRect(rectF2);
                rectF.set(rectF2);
                break;
        }
    }

    @Override // z1.b, w1.f
    public final void g(u uVar, Object obj) {
        switch (this.C) {
            case 0:
                super.g(uVar, obj);
                if (obj == z.F) {
                    this.E = new r(uVar, null);
                } else if (obj == z.I) {
                    this.I = new r(uVar, null);
                }
                break;
            default:
                super.g(uVar, obj);
                if (obj == z.F) {
                    this.E = new r(uVar, null);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:99:0x0210  */
    @Override // z1.b
    public final void k(Canvas canvas, Matrix matrix, int i3) {
        Bitmap bitmap;
        Bitmap bitmap2;
        switch (this.C) {
            case 0:
                Rect rect = (Rect) this.F;
                w wVar = this.f11096o;
                Rect rect2 = (Rect) this.G;
                s1.a aVar = this.D;
                x xVar = (x) this.H;
                r rVar = (r) this.I;
                if (rVar == null || (bitmap2 = (Bitmap) rVar.f()) == null) {
                    String str = this.f11097p.f11113g;
                    v1.a aVar2 = wVar.f3092h;
                    if (aVar2 != null) {
                        Drawable.Callback callback = wVar.getCallback();
                        Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                        Context context2 = aVar2.f10634a;
                        if ((context != null || context2 != null) && !context2.equals(context)) {
                            wVar.f3092h = null;
                        }
                    }
                    if (wVar.f3092h == null) {
                        wVar.f3092h = new v1.a(wVar.getCallback(), wVar.f3093i, wVar.f3086a.f2988d);
                    }
                    v1.a aVar3 = wVar.f3092h;
                    if (aVar3 != null) {
                        String str2 = aVar3.f10635b;
                        x xVar2 = (x) aVar3.f10636c.get(str);
                        if (xVar2 != null) {
                            Bitmap bitmap3 = xVar2.f3113d;
                            if (bitmap3 != null) {
                                bitmap2 = bitmap3;
                            } else {
                                Context context3 = aVar3.f10634a;
                                if (context3 == null) {
                                    bitmap = null;
                                    bitmap2 = bitmap;
                                } else {
                                    String str3 = xVar2.f3112c;
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inScaled = true;
                                    options.inDensity = 160;
                                    if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                                        try {
                                            if (TextUtils.isEmpty(str2)) {
                                                bitmap = null;
                                                try {
                                                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                                } catch (IOException e7) {
                                                    e = e7;
                                                }
                                            } else {
                                                bitmap = null;
                                                try {
                                                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context3.getAssets().open(str2 + str3), null, options);
                                                    if (bitmapDecodeStream == null) {
                                                        d2.c.b("Decoded image `" + str + "` is null.");
                                                        bitmap2 = bitmap;
                                                    } else {
                                                        int i6 = xVar2.f3110a;
                                                        int i7 = xVar2.f3111b;
                                                        com.blankj.utilcode.util.r rVar2 = d2.g.f8337a;
                                                        if (bitmapDecodeStream.getWidth() != i6 || bitmapDecodeStream.getHeight() != i7) {
                                                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i6, i7, true);
                                                            bitmapDecodeStream.recycle();
                                                            bitmapDecodeStream = bitmapCreateScaledBitmap;
                                                        }
                                                        synchronized (v1.a.f10633d) {
                                                            ((x) aVar3.f10636c.get(str)).f3113d = bitmapDecodeStream;
                                                            break;
                                                        }
                                                        bitmap2 = bitmapDecodeStream;
                                                    }
                                                } catch (IllegalArgumentException e8) {
                                                    d2.c.c("Unable to decode image `" + str + "`.", e8);
                                                }
                                            }
                                        } catch (IOException e9) {
                                            e = e9;
                                            bitmap = null;
                                        }
                                        d2.c.c("Unable to open asset.", e);
                                        bitmap2 = bitmap;
                                    } else {
                                        try {
                                            byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                            synchronized (v1.a.f10633d) {
                                                ((x) aVar3.f10636c.get(str)).f3113d = bitmapDecodeByteArray;
                                                break;
                                            }
                                            bitmap2 = bitmapDecodeByteArray;
                                        } catch (IllegalArgumentException e10) {
                                            d2.c.c("data URL did not have correct base64 format.", e10);
                                            bitmap = null;
                                            bitmap2 = bitmap;
                                        }
                                    }
                                }
                            }
                            bitmap = null;
                        } else {
                            bitmap = null;
                            bitmap2 = bitmap;
                        }
                    } else {
                        bitmap = null;
                        bitmap2 = bitmap;
                    }
                    if (bitmap2 == null) {
                        bitmap2 = xVar != null ? xVar.f3113d : bitmap;
                    }
                }
                if (bitmap2 == null || bitmap2.isRecycled() || xVar == null) {
                    return;
                }
                float fC = d2.g.c();
                aVar.setAlpha(i3);
                r rVar3 = this.E;
                if (rVar3 != null) {
                    aVar.setColorFilter((ColorFilter) rVar3.f());
                }
                canvas.save();
                canvas.concat(matrix);
                rect.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
                if (wVar.f3097n) {
                    rect2.set(0, 0, (int) (xVar.f3110a * fC), (int) (xVar.f3111b * fC));
                } else {
                    rect2.set(0, 0, (int) (bitmap2.getWidth() * fC), (int) (bitmap2.getHeight() * fC));
                }
                canvas.drawBitmap(bitmap2, rect, rect2, aVar);
                canvas.restore();
                return;
            default:
                s1.a aVar4 = this.D;
                float[] fArr = (float[]) this.G;
                Path path = (Path) this.H;
                e eVar = (e) this.I;
                int iAlpha = Color.alpha(eVar.f11118l);
                if (iAlpha == 0) {
                    return;
                }
                u1.e eVar2 = this.f11104w.f10516j;
                int iIntValue = (int) ((((iAlpha / 255.0f) * (eVar2 == null ? 100 : ((Integer) eVar2.f()).intValue())) / 100.0f) * (i3 / 255.0f) * 255.0f);
                aVar4.setAlpha(iIntValue);
                r rVar4 = this.E;
                if (rVar4 != null) {
                    aVar4.setColorFilter((ColorFilter) rVar4.f());
                }
                if (iIntValue > 0) {
                    fArr[0] = 0.0f;
                    fArr[1] = 0.0f;
                    float f = eVar.f11116j;
                    fArr[2] = f;
                    fArr[3] = 0.0f;
                    fArr[4] = f;
                    float f3 = eVar.f11117k;
                    fArr[5] = f3;
                    fArr[6] = 0.0f;
                    fArr[7] = f3;
                    matrix.mapPoints(fArr);
                    path.reset();
                    path.moveTo(fArr[0], fArr[1]);
                    path.lineTo(fArr[2], fArr[3]);
                    path.lineTo(fArr[4], fArr[5]);
                    path.lineTo(fArr[6], fArr[7]);
                    path.lineTo(fArr[0], fArr[1]);
                    path.close();
                    canvas.drawPath(path, aVar4);
                    return;
                }
                return;
        }
    }
}
